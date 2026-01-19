package View;

import Model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ViewLowLevelInformationGUI {

    private HotelManager system;
    public static int checkInDate;
    public static int checkOutDate;
    private Hotel hotel;
    public static JFrame frame;
    private JButton vABRoomsButton;
    private JButton vRoomInfoButton;
    private JButton vReserveInfoButton;
    private JButton exitButton;

    public ViewLowLevelInformationGUI(Hotel hotel, HotelManager system) {
        this.hotel = hotel;
        this.system = system;
        initialize(hotel);
    }

    private void initialize(Hotel hotel) {

        frame = new JFrame("Hotel " + hotel.getName() + " Low Level Information");

        vABRoomsButton = new JButton("View Available and Booked Rooms");
        vRoomInfoButton = new JButton("View Room Information");
        vReserveInfoButton = new JButton("View Reservation Information");
        exitButton = new JButton("Back");

        JLabel titleLabel = new JLabel(hotel.getName());
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel();

        // Overall Frame
        frame.setVisible(true);
        frame.setSize(550, 650);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title Label
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
        titleLabel.setForeground(Color.white);
        titleLabel.setFont(new Font("Century Gothic", Font.BOLD, 30));

        // Title Panel
        titlePanel.setBackground(Color.black);
        titlePanel.setBounds(75, 25, 400, 50);
        titlePanel.add(titleLabel);

        // Menu Panel
        menuPanel.setBackground(Color.darkGray);
        menuPanel.setBounds(75, 100, 400, 450);
        menuPanel.setLayout(null);
        menuPanel.add(vABRoomsButton);
        menuPanel.add(vRoomInfoButton);
        menuPanel.add(vReserveInfoButton);
        menuPanel.add(exitButton);

        // BUTTONS

        // View Available and Booked Rooms Button
        vABRoomsButton.setHorizontalTextPosition(JLabel.CENTER);
        vABRoomsButton.setVerticalTextPosition(JLabel.CENTER);
        vABRoomsButton.setBounds(50, 70, 300, 75);


        // View Room Information Button
        vRoomInfoButton.setHorizontalTextPosition(JLabel.CENTER);
        vRoomInfoButton.setVerticalTextPosition(JLabel.CENTER);
        vRoomInfoButton.setBounds(50, 155, 300, 75);

        // View Reservation Information Button
        vReserveInfoButton.setHorizontalTextPosition(JLabel.CENTER);
        vReserveInfoButton.setVerticalTextPosition(JLabel.CENTER);
        vReserveInfoButton.setBounds(50, 240, 300, 75);

        // Exit Button
        exitButton.setHorizontalTextPosition(JLabel.CENTER);
        exitButton.setVerticalTextPosition(JLabel.CENTER);
        exitButton.setBounds(150, 350, 100, 50);

        // Frame Components
        frame.add(titlePanel);
        frame.add(menuPanel);

        //Action Listeners

        //View Available and Booked Rooms Button
        vABRoomsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showDateSelectionDialog();

                // Ensure that checkInDate and checkOutDate are set before checking room availability
                if (checkInDate > 0 && checkOutDate > 0) {
                    int available = 0;
                    int booked = 0;

                    for (int i = 0; i < hotel.getNumRooms(); i++) {
                        if (system.isRoomAvailable(hotel.getRooms()[i], checkInDate, checkOutDate)) {
                            available++;
                        } else {
                            booked++;
                        }
                    }

                    JOptionPane.showMessageDialog(frame, "Available Rooms: " + available +
                            "\nBooked Rooms: " + booked);
                }
            }
        });

        //View Room Information Button
        vRoomInfoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ViewRoomInformationGUI.showRoomInfoGUI(hotel, system);
                frame.setVisible(false);
            }
        });

        //View Reservation Information
        vReserveInfoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ViewReservationInformationGUI.showViewReservationInformationGUI(hotel, system);
                frame.setVisible(false);
            }
        });

        //Exit Button
        exitButton.addActionListener(e -> {
            frame.setVisible(false);
            ViewHotelInformationGUI.frame.setVisible(true);
        });
    }


    private void showDateSelectionDialog() {
        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Check-in Date:"));
        JComboBox<Integer> checkInComboBox = new JComboBox<>();
        for (int i = 1; i <= 31; i++) {
            checkInComboBox.addItem(i);
        }
        panel.add(checkInComboBox);

        panel.add(new JLabel("Check-out Date:"));
        JComboBox<Integer> checkOutComboBox = new JComboBox<>();
        for (int i = 1; i <= 31; i++) {
            checkOutComboBox.addItem(i);
        }
        panel.add(checkOutComboBox);

        boolean validDates = false;
        while (!validDates) {
            int result = JOptionPane.showConfirmDialog(frame, panel, "Select Dates", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                checkInDate = (Integer) checkInComboBox.getSelectedItem();
                checkOutDate = (Integer) checkOutComboBox.getSelectedItem();

                if (checkInDate < checkOutDate) {
                    validDates = true;
                    // Handle the selected dates
                    System.out.println("Check-in Date: " + checkInDate);
                    System.out.println("Check-out Date: " + checkOutDate);
                } else {
                    JOptionPane.showMessageDialog(frame, "Check-in date must be before check-out date.", "Invalid Dates", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                break;
            }
        }
    }

    public static void showLowLevelInformationGUI(Hotel hotel, HotelManager system) {
        new ViewLowLevelInformationGUI(hotel, system);
    }

}