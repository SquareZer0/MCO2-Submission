package View;

import Model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

public class ViewRoomInformationGUI {

    public static JFrame frame;
    private JButton standardButton;
    private JButton deluxeButton;
    private JButton executiveButton;
    private JTextField roomNumberTextField;
    private JButton enterButton;
    private JButton exitButton;
    private JTextArea roomInfoTextArea;
    private JScrollPane scrollPane;

    private HotelManager system;
    private Hotel hotel;

    public ViewRoomInformationGUI(Hotel hotel, HotelManager system) {
        this.system = system;
        this.hotel = hotel;
        initialize(hotel);
    }

    private void initialize(Hotel hotel) {

        frame = new JFrame("Hotel " + hotel.getName() + " Room Information");

        standardButton = new JButton("Standard");
        deluxeButton = new JButton("Deluxe");
        executiveButton = new JButton("Executive");
        roomNumberTextField = new JTextField();
        enterButton = new JButton("Enter");
        exitButton = new JButton("Back");

        roomInfoTextArea = new JTextArea();
        roomInfoTextArea.setEditable(false);
        roomInfoTextArea.setFont(new Font("Century Gothic", Font.PLAIN, 18)); // Set font size to 18
        scrollPane = new JScrollPane(roomInfoTextArea);

        JLabel titleLabel = new JLabel(hotel.getName(), SwingConstants.CENTER);
        JLabel roomLabel = new JLabel("Room No.");
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel();
        JPanel upperButtonPanel = new JPanel();
        JPanel lowerButtonPanel = new JPanel();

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
        menuPanel.add(upperButtonPanel);
        menuPanel.add(lowerButtonPanel);
        menuPanel.add(scrollPane);


        // Upper Panel
        upperButtonPanel.setBackground(Color.lightGray);
        upperButtonPanel.setBounds(0, 0, 400, 100);
        upperButtonPanel.setLayout(null);
        upperButtonPanel.add(standardButton);
        upperButtonPanel.add(deluxeButton);
        upperButtonPanel.add(executiveButton);

        // Lower Panel
        lowerButtonPanel.setBackground(Color.lightGray);
        lowerButtonPanel.setBounds(0, 350, 400, 100);
        lowerButtonPanel.setLayout(null);
        lowerButtonPanel.add(roomLabel);
        lowerButtonPanel.add(roomNumberTextField);
        lowerButtonPanel.add(enterButton);

        // Scroll Pane
        scrollPane.setBounds(0, 110, 400, 230);

        // Room Label
        roomLabel.setBounds(80, 25, 100, 50);

        // Text Field
        roomNumberTextField.setBounds(170, 35, 80, 30);
        roomNumberTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) || roomNumberTextField.getText().length() >= 3) {
                    e.consume(); // Ignore the event if the character is not a digit or length is >= 3
                }
            }
        });

        // BUTTONS

        // Standard Rooms Button
        standardButton.setHorizontalTextPosition(JLabel.CENTER);
        standardButton.setVerticalTextPosition(JLabel.CENTER);
        standardButton.setBounds(25, 25, 100, 50);

        // Deluxe Rooms Button
        deluxeButton.setHorizontalTextPosition(JLabel.CENTER);
        deluxeButton.setVerticalTextPosition(JLabel.CENTER);
        deluxeButton.setBounds(150, 25, 100, 50);

        // Executive Rooms Button
        executiveButton.setHorizontalTextPosition(JLabel.CENTER);
        executiveButton.setVerticalTextPosition(JLabel.CENTER);
        executiveButton.setBounds(275, 25, 100, 50);

        // Enter Button
        enterButton.setHorizontalTextPosition(JLabel.CENTER);
        enterButton.setVerticalTextPosition(JLabel.CENTER);
        enterButton.setBounds(275, 25, 100, 50);


        exitButton.setText("Back");
        exitButton.setHorizontalTextPosition(JLabel.CENTER);
        exitButton.setVerticalTextPosition(JLabel.CENTER);
        exitButton.setBounds(250, 560, 80, 35);
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.setVisible(false);
                ViewLowLevelInformationGUI.frame.setVisible(true);
            }
        });

        // Frame Components
        frame.add(titlePanel);
        frame.add(menuPanel);
        frame.add(exitButton);

        //Action Listener

        //Standard Button
        standardButton.addActionListener(e -> displayRoomList(hotel.getRoomsByType("Standard", hotel.getRooms())));

        //Deluxe Button
        deluxeButton.addActionListener(e -> displayRoomList(hotel.getRoomsByType("Deluxe", hotel.getRooms())));

        //Executive Button
        executiveButton.addActionListener(e -> displayRoomList(hotel.getRoomsByType("Executive", hotel.getRooms())));

        //Enter Button
        enterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayRoomInformation();
            }
        });
    }

    private void displayRoomList(List<Room> rooms) {
        JDialog dialog = new JDialog(frame, "Room List", true);
        dialog.setSize(300, 400);
        dialog.setLocationRelativeTo(frame);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (Room room : rooms) {
            listModel.addElement("Room " + room.getRoomNo() + ": " + room.getPrice());
        }

        JList<String> roomList = new JList<>(listModel);
        roomList.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(roomList);

        dialog.add(scrollPane);
        dialog.setVisible(true);
    }

    private void displayRoomInformation() {
        String roomNumberStr = roomNumberTextField.getText();
        if (roomNumberStr.length() != 3) {
            JOptionPane.showMessageDialog(frame, "Please enter a 3-digit room number.");
            return;
        }

        int roomNumber = Integer.parseInt(roomNumberStr);
        Room room = hotel.findRoom(roomNumber);
        if (room == null) {
            JOptionPane.showMessageDialog(frame, "Room not found.");
            return;
        }

        StringBuilder info = new StringBuilder();
        info.append("Room Number: ").append(room.getRoomNo()).append("\n");
        info.append("Room Type: ").append(system.getRoomType(room)).append("\n");
        info.append("Price per Night: ").append(room.getPrice()).append("\n");
        info.append("\nAvailability:\n");

        // Assuming availability information for 31 days
        for (int day = 1; day <= 31; day++) {
            info.append("Day ").append(day).append(": ").append("Available").append("\n");
        }

        roomInfoTextArea.setText(info.toString());
    }

    public static void showRoomInfoGUI(Hotel hotel, HotelManager system) {
        new ViewRoomInformationGUI(hotel, system);
    }
}