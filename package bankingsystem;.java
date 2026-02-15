package bankingsystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankGUI extends JFrame {
    private Bank bank = new Bank();
    private JTextArea displayArea;
    private JTextField accNumField, holderField, amountField, extraField;

    public BankGUI() {
        bank.loadFromFile(); // load existing data

        setTitle("Bank Account Management System - Ashik Acharya");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Top panel - inputs
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Account Number:"));
        accNumField = new JTextField();
        inputPanel.add(accNumField);

        inputPanel.add(new JLabel("Holder Name:"));
        holderField = new JTextField();
        inputPanel.add(holderField);

        inputPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        inputPanel.add(amountField);

        inputPanel.add(new JLabel("Extra (FD months):"));
        extraField = new JTextField();
        inputPanel.add(extraField);

        JButton createBtn = new JButton("Create Savings");
        createBtn.addActionListener(e -> createAccount("Savings"));
        inputPanel.add(createBtn);

        JButton createCurrent = new JButton("Create Current");
        createCurrent.addActionListener(e -> createAccount("Current"));
        inputPanel.add(createCurrent);

        JButton createFD = new JButton("Create Fixed Deposit");
        createFD.addActionListener(e -> createAccount("Fixed"));
        inputPanel.add(createFD);

        add(inputPanel, BorderLayout.NORTH);

        // Center - display
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton depositBtn = new JButton("Deposit");
        depositBtn.addActionListener(e -> performOperation("deposit"));
        buttonPanel.add(depositBtn);

        JButton withdrawBtn = new JButton("Withdraw");
        withdrawBtn.addActionListener(e -> performOperation("withdraw"));
        buttonPanel.add(withdrawBtn);

        JButton interestBtn = new JButton("Add Interest (Savings/FD)");
        interestBtn.addActionListener(e -> addInterest());
        buttonPanel.add(interestBtn);

        JButton showAll = new JButton("Show All Accounts");
        showAll.addActionListener(e -> showAllAccounts());
        buttonPanel.add(showAll);

        add(buttonPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void createAccount(String type) {
        try {
            String num = accNumField.getText().trim();
            String holder = holderField.getText().trim();
            double bal = Double.parseDouble(amountField.getText().trim());

            if (num.isEmpty() || holder.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill account number & holder!");
                return;
            }

            Account acc;
            if (type.equals("Savings")) {
                acc = new SavingsAccount(num, holder, bal);
            } else if (type.equals("Current")) {
                acc = new CurrentAccount(num, holder, bal);
            } else {
                int months = Integer.parseInt(extraField.getText().trim());
                acc = new FixedDepositAccount(num, holder, bal, months);
            }

            bank.addAccount(acc);
            JOptionPane.showMessageDialog(this, type + " Account created!");
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void performOperation(String op) {
        try {
            String num = accNumField.getText().trim();
            double amt = Double.parseDouble(amountField.getText().trim());

            Account acc = bank.findAccount(num);
            if (acc == null) {
                JOptionPane.showMessageDialog(this, "Account not found!");
                return;
            }

            if (op.equals("deposit")) {
                acc.deposit(amt);
            } else {
                acc.withdraw(amt);
            }

            bank.saveToFile();
            JOptionPane.showMessageDialog(this, op + " successful! New balance: " + acc.getBalance());
        } catch (InvalidTransactionException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void addInterest() {
        try {
            String num = accNumField.getText().trim();
            Account acc = bank.findAccount(num);
            if (acc == null) {
                JOptionPane.showMessageDialog(this, "Account not found!");
                return;
            }

            if (acc instanceof InterestBearing) {
                ((InterestBearing) acc).addInterest();
                bank.saveToFile();
                JOptionPane.showMessageDialog(this, "Interest added! New balance: " + acc.getBalance());
            } else {
                JOptionPane.showMessageDialog(this, "This account type has no interest.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void showAllAccounts() {
        displayArea.setText("");
        for (Account a : bank.getAllAccounts()) {
            displayArea.append(a.getAccountDetails() + "\n");
            displayArea.append("Interest possible: " + a.calculateInterest() + "\n\n");
        }
    }

    private void clearFields() {
        accNumField.setText("");
        holderField.setText("");
        amountField.setText("");
        extraField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankGUI::new);
    }
}