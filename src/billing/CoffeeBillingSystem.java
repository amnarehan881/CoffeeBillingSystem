package billing;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class CoffeeBillingSystem extends JFrame {

    private JTextField customerNameField;
    private JTextField quantityField;

    private JComboBox<String> coffeeTypeBox;
    private JComboBox<String> sizeBox;

    private JCheckBox milkBox;
    private JCheckBox sugarBox;
    private JCheckBox creamBox;

    private JRadioButton cashBtn;
    private JRadioButton cardBtn;
    private JRadioButton onlineBtn;
    private ButtonGroup paymentGroup;
    
    public static final int PRICE_MILK = 30;
    public static final int PRICE_SUGAR = 10;
    public static final int PRICE_CREAM = 40;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                CoffeeBillingSystem frame = new CoffeeBillingSystem();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public CoffeeBillingSystem() {

        setTitle("Coffee Billing System");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        Color bg = new Color(245, 222, 179);
        Color accent = new Color(101, 67, 33);

        getContentPane().setBackground(bg);

        JLabel title = new JLabel("COFFEE BILLING SYSTEM");
        title.setFont(new Font("Tahoma", Font.BOLD, 22));
        title.setForeground(accent);
        title.setBounds(350, 20, 400, 30);
        getContentPane().add(title);

        JLabel nameLabel = new JLabel("Customer Name:");
        nameLabel.setBounds(50, 80, 150, 20);
        nameLabel.setForeground(Color.DARK_GRAY);
        getContentPane().add(nameLabel);

        customerNameField = new JTextField();
        customerNameField.setBounds(200, 80, 200, 25);
        getContentPane().add(customerNameField);

        JLabel coffeeLabel = new JLabel("Coffee Type:");
        coffeeLabel.setBounds(50, 130, 150, 20);
        coffeeLabel.setForeground(Color.DARK_GRAY);
        getContentPane().add(coffeeLabel);

        coffeeTypeBox = new JComboBox<>(new String[]{
                "ESPRESSO", "LATTE", "CAPPUCCINO", "AMERICANO"
        });
        coffeeTypeBox.setBounds(200, 130, 200, 25);
        getContentPane().add(coffeeTypeBox);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(50, 180, 150, 20);
        qtyLabel.setForeground(Color.DARK_GRAY);
        getContentPane().add(qtyLabel);

        quantityField = new JTextField();
        quantityField.setBounds(200, 180, 200, 25);
        getContentPane().add(quantityField);

        JLabel sizeLabel = new JLabel("Size:");
        sizeLabel.setBounds(50, 230, 150, 20);
        sizeLabel.setForeground(Color.DARK_GRAY);
        getContentPane().add(sizeLabel);

        sizeBox = new JComboBox<>(new String[]{
                "SMALL", "MEDIUM", "LARGE"
        });
        sizeBox.setBounds(200, 230, 200, 25);
        getContentPane().add(sizeBox);

        milkBox = new JCheckBox("Milk");
        sugarBox = new JCheckBox("Sugar");
        creamBox = new JCheckBox("Cream");

        milkBox.setBounds(50, 280, 80, 20);
        sugarBox.setBounds(150, 280, 80, 20);
        creamBox.setBounds(250, 280, 80, 20);

        milkBox.setBackground(bg);
        sugarBox.setBackground(bg);
        creamBox.setBackground(bg);

        getContentPane().add(milkBox);
        getContentPane().add(sugarBox);
        getContentPane().add(creamBox);

        JLabel paymentLabel = new JLabel("Payment Method:");
        paymentLabel.setBounds(50, 320, 150, 20);
        paymentLabel.setForeground(Color.DARK_GRAY);
        getContentPane().add(paymentLabel);

        cashBtn = new JRadioButton("Cash");
        cardBtn = new JRadioButton("Card");
        onlineBtn = new JRadioButton("Online");

        cashBtn.setBounds(200, 320, 80, 20);
        cardBtn.setBounds(280, 320, 80, 20);
        onlineBtn.setBounds(360, 320, 100, 20);

        cashBtn.setBackground(bg);
        cardBtn.setBackground(bg);
        onlineBtn.setBackground(bg);

        getContentPane().add(cashBtn);
        getContentPane().add(cardBtn);
        getContentPane().add(onlineBtn);

        paymentGroup = new ButtonGroup();
        paymentGroup.add(cashBtn);
        paymentGroup.add(cardBtn);
        paymentGroup.add(onlineBtn);

        JButton btn = new JButton("Generate Bill");
        btn.setBounds(200, 380, 200, 40);
        btn.setBackground(accent);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Tahoma", Font.BOLD, 14));
        getContentPane().add(btn);

        btn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateBill();
            }
        });
    }

    private void generateBill() {

        try {

            String customer = customerNameField.getText().trim();
            String qtyText = quantityField.getText().trim();

            if (customer.isEmpty()) {
                throw new IllegalArgumentException("Customer name cannot be empty!");
            }

            if (qtyText.isEmpty()) {
                throw new IllegalArgumentException("Quantity cannot be empty!");
            }

            int quantity = Integer.parseInt(qtyText);

            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than 0!");
            }

            String coffee = coffeeTypeBox.getSelectedItem().toString();
            String size = sizeBox.getSelectedItem().toString();

            int price = calculatePrice(coffee, size);

            if (milkBox.isSelected()) price += PRICE_MILK;
            if (sugarBox.isSelected()) price += PRICE_SUGAR;
            if (creamBox.isSelected()) price += PRICE_CREAM;

            int total = calculateTotal(price, quantity);

            String payment = "";
            if (cashBtn.isSelected()) payment = "Cash";
            else if (cardBtn.isSelected()) payment = "Card";
            else if (onlineBtn.isSelected()) payment = "Online";

            showBill(customer, coffee, size, quantity, total, payment);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid number!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Something went wrong!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public int calculatePrice(String coffee, String size) {

        int price = 0;

        switch (coffee) {
            case "ESPRESSO": price = 200; break;
            case "LATTE": price = 300; break;
            case "CAPPUCCINO": price = 350; break;
            case "AMERICANO": price = 250; break;
        }

        if (size.equals("MEDIUM")) price += 50;
        else if (size.equals("LARGE")) price += 100;

        return price;
    }

    public int calculateTotal(int price, int qty) {
        return price * qty;
    }

    private void showBill(String customer, String coffee, String size, int qty, int total, String payment) {

        JOptionPane.showMessageDialog(this,
                "----- BILL DETAILS -----\n" +
                        "Customer: " + customer + "\n" +
                        "Coffee: " + coffee + "\n" +
                        "Size: " + size + "\n" +
                        "Quantity: " + qty + "\n" +
                        "Payment: " + payment + "\n" +
                        "Total: " + total,
                "Bill",
                JOptionPane.INFORMATION_MESSAGE);
    }
}