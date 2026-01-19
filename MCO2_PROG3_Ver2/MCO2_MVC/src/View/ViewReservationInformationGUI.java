package View;

import Model.*;
import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ViewReservationInformationGUI {

    public static JFrame frame;
    private Hotel hotel;
    private HotelManager system;
    private Reservation selectedReservation;
    private ArrayList<String> reserveList;
    public static JButton selectButton;
    public static JButton altExitButton;
    public static JButton exitButton;
    public static JPanel menuPanel;


    public ViewReservationInformationGUI(Hotel hotel, HotelManager system) {
        reserveList = new ArrayList<>();
        this.system = system;
        this.hotel = hotel;
        // Populate reserveList with reservation names
        for (Reservation reservation : hotel.getReservations()) {
            reserveList.add(reservation.getName());
        }
        initialize(hotel.getReservations());
    }

    private void initialize(List<Reservation> reservations) {
        frame = new JFrame("View Reservation Information");
        selectButton = new JButton("Remove");
        altExitButton = new JButton("Back");
        exitButton = new JButton("Back");

        JLabel titleLabel = new JLabel("View Reservations");
        JPanel titlePanel = new JPanel();
        menuPanel = new JPanel();
        JLabel reservationsLabel = new JLabel("Reservation");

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
        menuPanel.add(reservationsLabel);
        menuPanel.add(exitButton);

        // Exit Button
        exitButton.setVisible(true);
        exitButton.setBounds(130, 360, 130, 50);
        exitButton.addActionListener(e -> {
            frame.setVisible(false);
            ViewLowLevelInformationGUI.frame.setVisible(true)
            ;});

        // Reservations Label
        reservationsLabel.setHorizontalAlignment(JLabel.CENTER);
        reservationsLabel.setVerticalAlignment(JLabel.CENTER);
        reservationsLabel.setForeground(Color.BLACK);
        reservationsLabel.setFont(new Font("Century Gothic", Font.BOLD, 15));
        reservationsLabel.setBounds(0, 0, 400, 30);

        // JList for reservation names
        JList<String> reservationJList = new JList<>(reserveList.toArray(new String[0]));
        reservationJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScrollPane = new JScrollPane(reservationJList);
        listScrollPane.setBounds(100, 50, 200, 80);
        menuPanel.add(listScrollPane);

        // JTextArea for reservation details
        JTextArea reservationDetailsArea = new JTextArea();
        reservationDetailsArea.setEditable(false);
        reservationDetailsArea.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        JScrollPane detailsScrollPane = new JScrollPane(reservationDetailsArea);
        detailsScrollPane.setBounds(50, 150, 300, 200);
        menuPanel.add(detailsScrollPane);

        frame.add(menuPanel);

        // Add listener to the list
        reservationJList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    String reservationName = reservationJList.getSelectedValue();
                    if (reservationName != null) {
                        // Find the selected reservation from the hotel reservations
                        selectedReservation = reservations.stream()
                                .filter(reservation -> reservation.getName().equals(reservationName))
                                .findFirst()
                                .orElse(null);

                        if (selectedReservation != null) {
                            // Update the reservation details area with the selected reservation's details
                            String hotelDetails = "Guest name: " + selectedReservation.getName() +
                                    "\nRoom Number: " + selectedReservation.getRoom().getRoomNo() +
                                    "\nCheck-in: " + selectedReservation.getCheckIn() +
                                    "\nCheck-out: " + selectedReservation.getCheckOut() +
                                    "\nTotal Price: " + selectedReservation.getTotalPrice() +
                                    "\nBreakdown of Price: \n" + (selectedReservation.getCheckOut() - selectedReservation.getCheckIn()) +
                                    " nights * Php" + selectedReservation.getRoom().getPrice() + "(" + system.getRoomType(selectedReservation.getRoom()) +
                                    " Price per Night) \nfra= Php" + selectedReservation.getTotalPrice();
                            reservationDetailsArea.setText(hotelDetails);
                        }
                    }
                }
            }
        });

        // Select Button
        selectButton.addActionListener(e -> {
            hotel.removeReservation(selectedReservation);
            // Confirmation dialog
            int result = JOptionPane.showConfirmDialog(frame,
                    "Are you sure you want to delete the reservation for " + selectedReservation.getName() + "?",
                    "Confirm Deletion",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (result == JOptionPane.YES_OPTION) {
                hotel.removeReservation(selectedReservation);
                JOptionPane.showMessageDialog(frame, "Reservation for " + selectedReservation.getName() + " has been removed.", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Set frame visible
        frame.setVisible(true);
    }

    public static void showViewReservationInformationGUI(Hotel hotel, HotelManager system) {
        new ViewReservationInformationGUI(hotel, system);
    }
}
