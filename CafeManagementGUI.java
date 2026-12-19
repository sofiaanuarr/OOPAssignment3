import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Locale;

public class CafeManagementGUI extends JFrame {
    private final Color DARK_BLUE = new Color(20, 43, 74);
    private final Color BEIGE = new Color(233, 223, 201);
    private final Color GOLD = new Color(198, 161, 91);
    private final Color WHITE = Color.WHITE;

    private JComboBox<String> cafeChoice;
    private JComboBox<String> paymentChoice;
    private JTextField customerNameField;
    private JTextField contactField;
    private JTextField amountField;
    private JTextField paidField;
    private JLabel selectedCafeLabel;
    private JTextArea outputArea;

    private Cafe[] cafes;
    private Order currentOrder;
    private Payment currentPayment;
    private int orderCounter = 1;
    private int customerCounter = 1;
    private int paymentCounter = 1;

    public CafeManagementGUI() {
        cafes = new Cafe[] {
            new DineInCafe("Daily Brew", "Shah Alam",
                8, 22, 10, 3, 150.00, 0.05),
            new TakeawayCafe("Coffee Corner", "Kuala Lumpur",
                9, 23, 15, 5, 250.00, 1.00)
        };

        setTitle("Cafe Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 720);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(DARK_BLUE);
        main.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel("CAFE MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(BEIGE);

        JLabel subtitle = new JLabel(
            "ORDER • CUSTOMER • PAYMENT", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(GOLD);

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 4));
        header.setBackground(DARK_BLUE);
        header.add(title);
        header.add(subtitle);
        main.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BEIGE);
        form.setBorder(new EmptyBorder(18, 22, 18, 22));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(7, 7, 7, 7);
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;

        customerNameField = new JTextField(18);
        contactField = new JTextField(18);
        amountField = new JTextField(18);
        paidField = new JTextField(18);
        cafeChoice = new JComboBox<>(new String[] {"Dine-In", "Takeaway"});
        paymentChoice = new JComboBox<>(new String[] {"Cash", "Debit/Credit Card", "E-Wallet"});
        selectedCafeLabel = new JLabel();

        styleField(customerNameField);
        styleField(contactField);
        styleField(amountField);
        styleField(paidField);
        styleCombo(cafeChoice);
        styleCombo(paymentChoice);

        int row = 0;
        addRow(form, g, row++, "Customer Name:", customerNameField);
        addRow(form, g, row++, "Contact Number:", contactField);
        addRow(form, g, row++, "Cafe Type:", cafeChoice);
        addRow(form, g, row++, "Order Amount (RM):", amountField);
        addRow(form, g, row++, "Payment Method:", paymentChoice);
        addRow(form, g, row++, "Amount Paid (RM):", paidField);

        selectedCafeLabel.setForeground(DARK_BLUE);
        selectedCafeLabel.setFont(new Font("Arial", Font.BOLD, 13));
        g.gridx = 0; g.gridy = row; g.gridwidth = 2;
        form.add(selectedCafeLabel, g);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setBackground(BEIGE);
        JButton createButton = makeButton("CREATE ORDER");
        JButton paymentButton = makeButton("PROCESS PAYMENT");
        JButton infoButton = makeButton("CAFE INFORMATION");
        JButton clearButton = makeButton("CLEAR FORM");
        buttonPanel.add(createButton);
        buttonPanel.add(paymentButton);
        buttonPanel.add(infoButton);
        buttonPanel.add(clearButton);

        g.gridy = row + 1;
        form.add(buttonPanel, g);

        outputArea = new JTextArea(12, 35);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setForeground(DARK_BLUE);
        outputArea.setBackground(WHITE);
        outputArea.setBorder(new EmptyBorder(12, 12, 12, 12));
        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBorder(BorderFactory.createLineBorder(GOLD, 2));

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(DARK_BLUE);
        center.add(form, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);
        main.add(center, BorderLayout.CENTER);

        cafeChoice.addActionListener(e -> updateCafeLabel());
        createButton.addActionListener(e -> createOrder());
        paymentButton.addActionListener(e -> processPayment());
        infoButton.addActionListener(e -> showCafeInformation());
        clearButton.addActionListener(e -> clearForm());

        add(main);
        updateCafeLabel();
    }

    private void addRow(JPanel panel, GridBagConstraints g,
                        int row, String labelText, JComponent component) {
        JLabel label = new JLabel(labelText);
        label.setForeground(DARK_BLUE);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        g.gridwidth = 1;
        g.gridx = 0; g.gridy = row; g.weightx = 0.35;
        panel.add(label, g);
        g.gridx = 1; g.weightx = 0.65;
        panel.add(component, g);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBackground(WHITE);
        field.setForeground(DARK_BLUE);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD, 1),
            new EmptyBorder(6, 8, 6, 8)));
    }

    private void styleCombo(JComboBox<String> combo) {
        combo.setFont(new Font("Arial", Font.PLAIN, 14));
        combo.setBackground(WHITE);
        combo.setForeground(DARK_BLUE);
    }

    private JButton makeButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(GOLD);
        button.setForeground(DARK_BLUE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        return button;
    }

    private void updateCafeLabel() {
        int index = cafeChoice.getSelectedIndex();
        selectedCafeLabel.setText("Selected Cafe: " + cafes[index].getName()
            + " (" + cafes[index].getLocation() + ")");
    }

    private void createOrder() {
        try {
            String customerName = customerNameField.getText().trim();
            String contact = contactField.getText().trim();
            double amount = Double.parseDouble(amountField.getText().trim());

            if (customerName.isEmpty() || contact.isEmpty()) {
                throw new IllegalArgumentException(
                    "Please enter the customer's name and contact number.");
            }
            if (!Double.isFinite(amount) || amount <= 0) {
                throw new IllegalArgumentException(
                    "Order amount must be a number greater than RM0.");
            }

            int index = cafeChoice.getSelectedIndex();
            Cafe selectedCafe = cafes[index];

            Customer customer = new Customer(
                String.format("C%03d", customerCounter++),
                customerName, contact);

            currentOrder = new Order(
                String.format("O%03d", orderCounter++),
                customer, selectedCafe, amount);

            currentPayment = null;

            // Polymorphic call made in the GUI button event flow.
            double extraCharge = selectedCafe.calculateExtraCharge(amount);
            double total = currentOrder.calculateTotalAmount();

            outputArea.setText(
                "             ORDER SUMMARY\n"
                + "====================================\n"
                + "Order ID: " + currentOrder.getOrderID() + "\n"
                + customer.getCustomerInformation() + "\n"
                + "Cafe: " + selectedCafe.getName() + "\n"
                + "Order Amount: RM" + money(amount) + "\n"
                + "Extra Charge: RM" + money(extraCharge) + "\n"
                + "Total Amount: RM" + money(total) + "\n"
                + "====================================\n"
                + "Order created. Please proceed to payment."
            );

        } catch (NumberFormatException ex) {
            showError("Please enter a valid numeric order amount.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private void processPayment() {
        if (currentOrder == null) {
            showError("Please create an order before processing payment.");
            return;
        }

        try {
            double paid = Double.parseDouble(paidField.getText().trim());
            if (!Double.isFinite(paid) || paid < 0) {
                throw new NumberFormatException();
            }

            currentPayment = new Payment(
                String.format("P%03d", paymentCounter++),
                currentOrder,
                (String) paymentChoice.getSelectedItem(),
                paid
            );

            if (currentPayment.processPayment()) {
                currentOrder.getCafe().recordSales(
                    currentOrder.calculateTotalAmount());

                outputArea.append(
                    "\n\n             PAYMENT RECEIPT\n"
                    + "====================================\n"
                    + "Payment ID: " + currentPayment.getPaymentID() + "\n"
                    + "Method: " + currentPayment.getPaymentMethod() + "\n"
                    + "Amount Due: RM" + money(currentPayment.getAmountDue()) + "\n"
                    + "Amount Paid: RM" + money(paid) + "\n"
                    + "Change: RM" + money(currentPayment.getChange()) + "\n"
                    + "Status: SUCCESSFUL\n"
                    + "====================================\n"
                    + "Thank you for your order!"
                );
            } else {
                outputArea.append(
                    "\n\nPayment unsuccessful. Amount paid is insufficient.\n"
                    + "Balance due: RM"
                    + money(currentPayment.getAmountDue() - paid)
                );
            }

        } catch (NumberFormatException ex) {
            showError("Please enter a valid amount paid.");
        }
    }

    private void showCafeInformation() {
        int index = cafeChoice.getSelectedIndex();
        outputArea.setText(cafes[index].getCafeInformation());
    }

    private void clearForm() {
        customerNameField.setText("");
        contactField.setText("");
        amountField.setText("");
        paidField.setText("");
        outputArea.setText("");
        cafeChoice.setSelectedIndex(0);
        paymentChoice.setSelectedIndex(0);
        currentOrder = null;
        currentPayment = null;
        updateCafeLabel();
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
            this, message, "Input Error", JOptionPane.ERROR_MESSAGE);
    }

    private String money(double amount) {
        return String.format(Locale.US, "%.2f", amount);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CafeManagementGUI gui = new CafeManagementGUI();
            gui.setVisible(true);
        });
    }
}
