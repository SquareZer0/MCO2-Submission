package View;

import Model.Hotel;
import Model.HotelManager;
import Model.Reservation;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SimulateBookingGUI {

    private ArrayList<String> hotelList;
    public static JFrame frame;
    private JButton reserveButton;
    private JButton exitButton;
    private Hotel selected;
    private HotelManager system;

    private int checkInDate;
    private int checkOutDate;

    private String guestName;
    private int roomNumber;
    private String discountCode;

    public SimulateBookingGUI(HotelManager system) {
        hotelList = new ArrayList<>(); // Initialize the hotelList
        this.system = system;
        for (Hotel hotel : system.hotels) {
            hotelList.add(hotel.getName());
        }
        initialize(system.hotels); // Pass the hotels to initialize
    }

    private void initialize(ArrayList<Hotel> hotels) {
        frame = new JFrame("Simulate Booking");
        reserveButton = new JButton("Select Hotel");
        exitButton = new JButton("Back");

        JLabel titleLabel = new JLabel("Simulate Booking");
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel();
        JLabel availableHotelsLabel = new JLabel("Available Hotels");

        // Overall Frame
        frame.setSize(550, 650);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title Label
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setFont(new Font("Century Gothic", Font.BOLD, 30));

        // Title Panel
        titlePanel.setBackground(Color.WHITE);
        titlePanel.setBounds(75, 25, 400, 50);
        titlePanel.add(titleLabel);
        frame.add(titlePanel);

        // Menu Panel
        menuPanel.setBackground(Color.LIGHT_GRAY);
        menuPanel.setBounds(75, 100, 400, 450);
        menuPanel.setLayout(null);

        // Select Hotel Button
        menuPanel.add(reserveButton);
        reserveButton.setBounds(50, 360, 130, 50);

        // Exit Button
        menuPanel.add(exitButton);
        exitButton.setBounds(220, 360, 130, 50);
        exitButton.addActionListener(e -> {
            frame.setVisible(false);
            MenuGUI.frame.setVisible(true);
        });

        // Available Hotels Label
        availableHotelsLabel.setHorizontalAlignment(JLabel.CENTER);
        availableHotelsLabel.setVerticalAlignment(JLabel.CENTER);
        availableHotelsLabel.setForeground(Color.BLACK);
        availableHotelsLabel.setFont(new Font("Century Gothic", Font.BOLD, 15));
        availableHotelsLabel.setBounds(0, 0, 400, 30);
        menuPanel.add(availableHotelsLabel);

        // JList for hotel names
        JList<String> hotelJList = new JList<>(hotelList.toArray(new String[0]));
        hotelJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScrollPane = new JScrollPane(hotelJList);
        listScrollPane.setBounds(100, 50, 200, 80);
        menuPanel.add(listScrollPane);

        // JTextArea for hotel details
        JTextArea hotelDetailsArea = new JTextArea();
        hotelDetailsArea.setEditable(false);
        hotelDetailsArea.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        JScrollPane detailsScrollPane = new JScrollPane(hotelDetailsArea);
        detailsScrollPane.setBounds(50, 150, 300, 200);
        menuPanel.add(detailsScrollPane);

        frame.add(menuPanel);

        // Add listener to the list
        hotelJList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    String selectedHotel = hotelJList.getSelectedValue();
                    if (selectedHotel != null) {
                        // Find the selected hotel's details
                        selected = hotels.stream()
                                .filter(hotel -> hotel.getName().equals(selectedHotel))
                                .findFirst()
                                .orElse(null);

                        if (selected != null) {
                            String hotelDetails = "Hotel name: " + selected.getName() +
                                    "\nTotal Rooms: " + selected.getNumRooms() +
                                    "\nBase price: Php " + selected.getBasePrice();
                            hotelDetailsArea.setText(hotelDetails);
                        }
                    }
                }
            }
        });

        reserveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JPanel panel = new JPanel(new GridBagLayout());
                GridBagConstraints gbc = new GridBagConstraints();
                gbc.insets = new Insets(5, 5, 5, 5);
                gbc.gridx = 0;
                gbc.gridy = 0;

                panel.add(new JLabel("Check-in Date:"), gbc);
                JComboBox<Integer> checkInComboBox = new JComboBox<>();
                for (int i = 1; i <= 31; i++) {
                    checkInComboBox.addItem(i);
                }
                gbc.gridx = 1;
                panel.add(checkInComboBox, gbc);

                gbc.gridx = 0;
                gbc.gridy = 1;
                panel.add(new JLabel("Check-out Date:"), gbc);
                JComboBox<Integer> checkOutComboBox = new JComboBox<>();
                for (int i = 1; i <= 31; i++) {
                    checkOutComboBox.addItem(i);
                }
                gbc.gridx = 1;
                panel.add(checkOutComboBox, gbc);

                gbc.gridx = 0;
                gbc.gridy = 2;
                panel.add(new JLabel("Room Number:"), gbc);
                JTextField roomNumberField = new JTextField(10);
                ((AbstractDocument) roomNumberField.getDocument()).setDocumentFilter(new DocumentFilter() {
                    @Override
                    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException {
                        if (string.matches("\\d*") && roomNumberField.getText().length() + string.length() <= 3) {
                            super.insertString(fb, offset, string, attr);
                        }
                    }

                    @Override
                    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                        if (text.matches("\\d*") && roomNumberField.getText().length() - length + text.length() <= 3) {
                            super.replace(fb, offset, length, text, attrs);
                        }
                    }
                });
                gbc.gridx = 1;
                panel.add(roomNumberField, gbc);

                gbc.gridx = 0;
                gbc.gridy = 3;
                panel.add(new JLabel("Guest Name:"), gbc);
                JTextField guestNameField = new JTextField(10);
                gbc.gridx = 1;
                panel.add(guestNameField, gbc);

                gbc.gridx = 0;
                gbc.gridy = 4;
                JLabel discountCodeLabel = new JLabel("Discount Code:");
                panel.add(discountCodeLabel, gbc);
                JTextField discountCodeField = new JTextField(10);
                gbc.gridx = 1;
                panel.add(discountCodeField, gbc);

                discountCodeLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        JOptionPane.showMessageDialog(frame, "<html><b>Available Discount Codes:</b><br>" +
                                        "1. I_WORK_HERE - 10% discount<br>" +
                                        "2. STAY4_GET1 - Free first day for reservations of 5 days or more<br>" +
                                        "3. PAYDAY - 7% discount if the reservation includes day 15 or 30</html>",
                                "Discount Codes", JOptionPane.INFORMATION_MESSAGE);
                    }
                });

                int result = JOptionPane.showConfirmDialog(frame, panel, "Enter Booking Details", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

                if (result == JOptionPane.OK_OPTION) {
                    checkInDate = (Integer) checkInComboBox.getSelectedItem();
                    checkOutDate = (Integer) checkOutComboBox.getSelectedItem();
                    String roomNumber = roomNumberField.getText();
                    int roomNo = Integer.parseInt(roomNumber);
                    String guestName = guestNameField.getText();
                    String discountCode = discountCodeField.getText();

                    if (checkInDate >= checkOutDate) {
                        JOptionPane.showMessageDialog(frame, "Check-in date must be before check-out date.", "Invalid Dates", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (roomNumber.isEmpty() || guestName.isEmpty()) {
                        JOptionPane.showMessageDialog(frame, "Room number and guest name cannot be empty.", "Missing Information", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (!discountCode.isEmpty() && !isValidDiscountCode(discountCode)) {
                        JOptionPane.showMessageDialog(frame, "Invalid discount code.", "Invalid Code", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Handle booking logic here
                    System.out.println("Check-in Date: " + checkInDate);
                    System.out.println("Check-out Date: " + checkOutDate);
                    System.out.println("Room Number: " + roomNumber);
                    System.out.println("Guest Name: " + guestName);
                    System.out.println("Discount Code: " + discountCode);

                    // Confirmation of the reservation
                    JOptionPane.showMessageDialog(frame, "Reservation Confirmed\n" +
                            "Hotel: " + selected.getName() +
                            "\nCheck-in Date: " + checkInDate +
                            "\nCheck-out Date: " + checkOutDate +
                            "\nRoom Number: " + roomNumber +
                            "\nGuest Name: " + guestName +
                            "\nDiscount Code: " + (discountCode.isEmpty() ? "None" : discountCode));

                    Reservation reservation = new Reservation(guestName, checkInDate, checkOutDate, selected.findRoom(roomNo), discountCode);
                    if (reservation != null) {
                        selected.addReservation(reservation);
                        JOptionPane.showMessageDialog(frame, "Reservation successfully added.");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to add reservation. Please check the room number.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        // Set frame visible
        frame.setVisible(true);
    }

    private boolean isValidDiscountCode(String code) {
        return code.equals("I_WORK_HERE") || code.equals("STAY4_GET1") || code.equals("PAYDAY");
    }

    public static void showSimulateBookingGUI(HotelManager system) {
        new SimulateBookingGUI(system);
    }
}
