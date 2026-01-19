package View;

import Model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ManageHotelInformationGUI {

    public static JFrame frame;
    private JButton changeNameButton;
    private JButton updateBasePriceButton;
    private JButton addRoomsButton;
    private JButton removeRoomsButton;
    private JButton updateDatePriceModifierButton;
    private JButton removeReservationButton;
    private JButton removeHotelButton;
    private JButton exitButton;

    private Hotel hotel;
    private HotelManager system;

    public ManageHotelInformationGUI (Hotel hotel, HotelManager system){
        this.hotel = hotel;
        this.system = system;

        initialize(hotel, system);
    }

    private void initialize(Hotel hotel, HotelManager system){
        frame = new JFrame(hotel.getName() + "'s Information");
        changeNameButton = new JButton("Change Name");
        updateBasePriceButton = new JButton("Update Base Price");
        addRoomsButton = new JButton("Add Rooms");
        removeRoomsButton = new JButton("Remove Rooms");
        updateDatePriceModifierButton = new JButton("Update Date Price Modifier");
        removeReservationButton = new JButton("Remove Reservation");
        removeHotelButton = new JButton("Remove Hotel");
        exitButton = new JButton("Back");

        JLabel titleLabel = new JLabel(hotel.getName());
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel();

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
        menuPanel.add(changeNameButton);
        menuPanel.add(updateBasePriceButton);
        menuPanel.add(addRoomsButton);
        menuPanel.add(removeRoomsButton);
        menuPanel.add(updateDatePriceModifierButton);
        menuPanel.add(removeReservationButton);
        menuPanel.add(removeHotelButton);
        menuPanel.add(exitButton);

        //Change Name Button
        changeNameButton.setHorizontalTextPosition(JLabel.CENTER);
        changeNameButton.setVerticalTextPosition(JLabel.CENTER);
        changeNameButton.setBounds(20, 50, 170, 60);

        //Update Base Price Button
        updateBasePriceButton.setHorizontalTextPosition(JLabel.CENTER);
        updateBasePriceButton.setVerticalTextPosition(JLabel.CENTER);
        updateBasePriceButton.setBounds(210, 50, 170, 60);

        //Add Rooms Button
        addRoomsButton.setHorizontalTextPosition(JLabel.CENTER);
        addRoomsButton.setVerticalTextPosition(JLabel.CENTER);
        addRoomsButton.setBounds(20, 130, 170, 60);

        //Remove Rooms Button
        removeRoomsButton.setHorizontalTextPosition(JLabel.CENTER);
        removeRoomsButton.setVerticalTextPosition(JLabel.CENTER);
        removeRoomsButton.setBounds(210, 130, 170, 60);

        //Update Date Price Modifier Button
        updateDatePriceModifierButton.setHorizontalTextPosition(JLabel.CENTER);
        updateDatePriceModifierButton.setVerticalTextPosition(JLabel.CENTER);
        updateDatePriceModifierButton.setBounds(100, 290, 200, 60);

        //Remove Reservation Button
        removeReservationButton.setHorizontalTextPosition(JLabel.CENTER);
        removeReservationButton.setVerticalTextPosition(JLabel.CENTER);
        removeReservationButton.setBounds(210, 210, 170, 60);

        //Remove Hotel Button
        removeHotelButton.setHorizontalTextPosition(JLabel.CENTER);
        removeHotelButton.setVerticalTextPosition(JLabel.CENTER);
        removeHotelButton.setBounds(20, 210, 170, 60);

        //Exit Button
        exitButton.setHorizontalTextPosition(JLabel.CENTER);
        exitButton.setVerticalTextPosition(JLabel.CENTER);
        exitButton.setBounds(250, 380, 100, 30);

        //frame components
        frame.add(titlePanel);
        frame.add(menuPanel);

        frame.setVisible(true);

        //Action Listeners

        //Change Name Button
        changeNameButton.addActionListener(e ->{
            String newName = JOptionPane.showInputDialog(frame,
                    "Enter new hotel name:",
                    "Change Hotel Name",
                    JOptionPane.PLAIN_MESSAGE);
            if (newName != null && !newName.trim().isEmpty()) {
                hotel.setName(newName); // Assuming there is a setName method in Hotel class
                titleLabel.setText(newName);
                frame.setTitle(newName + "'s Information");
            }
        });

        // Update Base Price Button
        updateBasePriceButton.addActionListener(e -> {
            if (!hotel.getReservations().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Cannot update base price while there are ongoing reservations.", "Ongoing Reservations", JOptionPane.WARNING_MESSAGE);
            } else {
                while (true) {
                    String input = JOptionPane.showInputDialog(frame, "Enter new base price (>= 100):", "Update Base Price", JOptionPane.PLAIN_MESSAGE);
                    if (input != null) {
                        try {
                            float newBasePrice = Float.parseFloat(input);
                            if (newBasePrice >= 100) {
                                hotel.updateBasePrice(newBasePrice);
                                JOptionPane.showMessageDialog(frame, "Base price updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                                break;
                            } else {
                                JOptionPane.showMessageDialog(frame, "Base price must be at least 100.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                            }
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(frame, "Please enter a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        break; // User canceled the input dialog
                    }
                }
            }
        });

        // Add Rooms Button
        addRoomsButton.addActionListener(e -> {
            // Create panel for the dialog
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(2, 2));

            // Create drop-down for room types
            String[] roomTypes = { "Standard", "Deluxe", "Executive" };
            JComboBox<String> roomTypeComboBox = new JComboBox<>(roomTypes);
            panel.add(new JLabel("Select Room Type:"));
            panel.add(roomTypeComboBox);

            // Create spinner for the number of rooms
            int maxRoomsToAdd = 50 - hotel.getNumRooms();
            SpinnerNumberModel numberModel = new SpinnerNumberModel(1, 1, maxRoomsToAdd, 1);
            JSpinner roomCountSpinner = new JSpinner(numberModel);
            panel.add(new JLabel("Number of Rooms to Add:"));
            panel.add(roomCountSpinner);

            // Show dialog
            int result = JOptionPane.showConfirmDialog(frame, panel, "Add Rooms", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                String selectedRoomType = (String) roomTypeComboBox.getSelectedItem();
                int numberOfRoomsToAdd = (Integer) roomCountSpinner.getValue();

                // Ensure that the number of rooms to add does not exceed the maximum allowed
                if (numberOfRoomsToAdd > 0 && numberOfRoomsToAdd <= maxRoomsToAdd) {
                    for (int i = 0; i < numberOfRoomsToAdd; i++) {
                        // Create and add new room
                        Room newRoom = null;

                        if(Objects.equals(selectedRoomType, "Standard")){
                            newRoom = new StandardRoom(hotel.getNextAvailableRoomNumber(), hotel.getBasePrice());
                        }
                        else if (Objects.equals(selectedRoomType, "Deluxe")){
                            newRoom = new DeluxeRoom(hotel.getNextAvailableRoomNumber(), hotel.getBasePrice());
                        } else{
                            newRoom = new ExecutiveRoom(hotel.getNextAvailableRoomNumber(), hotel.getBasePrice());
                        }
                        hotel.addRoom(newRoom);
                    }
                    JOptionPane.showMessageDialog(frame, numberOfRoomsToAdd + " " + selectedRoomType + " rooms added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid number of rooms to add.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Remove Rooms Button
        removeRoomsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                List<Room> rooms = new ArrayList<>();

                for (int i = 0; i < hotel.getNumRooms(); i++) {
                    rooms.add(hotel.getRooms()[i]);
                }

                int roomsPerFloor = 10; // Number of rooms per floor
                int totalFloors = (int) Math.ceil(rooms.size() / (double) roomsPerFloor);

                JPanel checkboxPanel = new JPanel(new GridLayout(totalFloors, roomsPerFloor)); // Rows = totalFloors, Columns = roomsPerFloor
                JCheckBox[] checkBoxes = new JCheckBox[rooms.size()];

                for (int i = 0; i < rooms.size(); i++) {
                    checkBoxes[i] = new JCheckBox("Room " + rooms.get(i).getRoomNo());
                    checkboxPanel.add(checkBoxes[i]);
                }

                // If there are fewer rooms than the total columns for the last row, fill with empty labels
                for (int i = rooms.size(); i < totalFloors * roomsPerFloor; i++) {
                    checkboxPanel.add(new JLabel("")); // Add empty labels if there are fewer rooms
                }

                JScrollPane scrollPane = new JScrollPane(checkboxPanel);
                int result = JOptionPane.showConfirmDialog(frame, scrollPane, "Select Rooms to Remove", JOptionPane.OK_CANCEL_OPTION);
                if (result == JOptionPane.OK_OPTION) {
                    for (int i = 0; i < checkBoxes.length; i++) {
                        if (checkBoxes[i].isSelected()) {
                            hotel.removeRoom(rooms.get(i));
                        }
                    }
                    JOptionPane.showMessageDialog(frame, "Selected rooms removed.");
                }
            }
        });

        // Remove Reservation Button
        removeReservationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ViewReservationInformationGUI.showViewReservationInformationGUI(hotel, system);
                ViewReservationInformationGUI.menuPanel.add(ViewReservationInformationGUI.selectButton);
                ViewReservationInformationGUI.menuPanel.add(ViewReservationInformationGUI.altExitButton);
                ViewReservationInformationGUI.selectButton.setBounds(65, 360,130,50);
                ViewReservationInformationGUI.altExitButton.setBounds(205, 360, 130, 50);
                ViewReservationInformationGUI.exitButton.setVisible(false);

                ViewReservationInformationGUI.altExitButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        ViewReservationInformationGUI.frame.setVisible(false);
                        frame.setVisible(true);
                        };

                });
            }
        });

        //Remove Hotel Button
        removeHotelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int result = JOptionPane.showConfirmDialog(frame,
                        "Are you sure you want to delete Hotel" + hotel.getName(),
                        "Confirm Deletion",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);

                if (result == JOptionPane.YES_OPTION) {
                    system.removeHotel(hotel);
                    JOptionPane.showMessageDialog(frame,
                            "Hotel removal is Successful!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    frame.setVisible(false);
                    ManageHotelGUI.frame.setVisible(true);
                }
            }
        });

        // Update Date Price Modifier Button
        updateDatePriceModifierButton.addActionListener(e -> {
            // Create panel for the dialog
            JPanel panel = new JPanel();
            panel.setLayout(new GridLayout(2, 2));

            // Create drop-down for days of the month
            Integer[] days = new Integer[31];
            for (int i = 1; i <= 31; i++) {
                days[i - 1] = i;
            }
            JComboBox<Integer> dayComboBox = new JComboBox<>(days);
            panel.add(new JLabel("Enter the day of the month to update (1-31):"));
            panel.add(dayComboBox);

            // Create text field for price modifier
            JTextField priceModifierField = new JTextField();
            panel.add(new JLabel("Enter the new price modifier (0.5 to 1.5):"));
            panel.add(priceModifierField);

            // Show dialog
            int result = JOptionPane.showConfirmDialog(frame, panel, "Update Date Price Modifier", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                int selectedDay = (Integer) dayComboBox.getSelectedItem();
                String priceModifierText = priceModifierField.getText();

                try {
                    float priceModifier = Float.parseFloat(priceModifierText);
                    if (priceModifier >= 0.5 && priceModifier <= 1.5) {
                        // Assuming hotel has a method to update date price modifier
                        hotel.updateDatePriceModifier(selectedDay, priceModifier);
                        JOptionPane.showMessageDialog(frame, "Date price modifier updated for day " + selectedDay + ".", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Price modifier must be between 0.5 and 1.5.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number for price modifier.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //Exit Button
        exitButton.addActionListener(e -> {
            frame.setVisible(false);
            MenuGUI.frame.setVisible(true)
            ;});
    }

    public static void showManageHotelInformationGUI(Hotel hotel, HotelManager system){
        new ManageHotelInformationGUI(hotel, system);
    }
}
