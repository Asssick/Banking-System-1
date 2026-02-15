package bankingsystem;

import java.io.*;
import java.util.ArrayList;

/**
 * Manages all accounts and file persistence
 */
public class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account a) {
        accounts.add(a);
        saveToFile();
    }

    public Account findAccount(String number) {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(number)) {
                return a;
            }
        }
        return null;
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter("accounts.txt")) {
            for (Account a : accounts) {
                String type = a instanceof SavingsAccount ? "Savings" :
                              a instanceof CurrentAccount ? "Current" :
                              "Fixed";
                writer.println(type + "," + a.getAccountNumber() + "," +
                               ((Account)a).accountHolder + "," + a.getBalance());
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e);
        }
    }

    public void loadFromFile() {
        accounts.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader("accounts.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                String type = parts[0];
                String num = parts[1];
                String holder = parts[2];
                double bal = Double.parseDouble(parts[3]);

                if (type.equals("Savings")) {
                    accounts.add(new SavingsAccount(num, holder, bal));
                } else if (type.equals("Current")) {
                    accounts.add(new CurrentAccount(num, holder, bal));
                } else if (type.equals("Fixed")) {
                    accounts.add(new FixedDepositAccount(num, holder, bal, 12)); // default term
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading file: " + e);
        }
    }

    public ArrayList<Account> getAllAccounts() {
        return accounts;
    }
}