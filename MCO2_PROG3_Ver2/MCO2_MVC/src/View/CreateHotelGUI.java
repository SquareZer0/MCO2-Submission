package View;

import Model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class CreateHotelGUI {

    private JFrame frame;
    private JTextField hotelNameTextField;
    private JTextField numStandardRoomsTextField;
    private JTextField numDeluxeRoomsTextField;
    private JTextField numExecutiveRoomsTextField;
    private JButton createHotelButton;
    private JButton exitButton;
    private HotelManager system;

    private String hotelName;
    private int standardRooms;
    private int deluxeRooms;
    private int executiveRooms;
    private int totalRooms;

    public CreateHotelGUI (HotelManager system) {
        this.system = system;
        frame = new JFrame("Create New Hotel");

        JLabel titleLabel = new JLabel("Create a New Hotel", SwingConstants.CENTER);
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        JPanel buttonPanel = new JPanel(new FlowLayout());

        // Overall Frame
        frame.setVisible(true);
        frame.setSize(550, 650);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Title Label
        titleLabel.setForeground(Color.white);
        titleLabel.setFont(new Font("Century Gothic", Font.BOLD, 30));

        // Title Panel
        titlePanel.setBackground(Color.black);
        titlePanel.setBounds(75, 25, 400, 50);
        titlePanel.add(titleLabel);

        // Menu Panel
        menuPanel.setBackground(Color.darkGray);
        menuPanel.setBounds(75, 100, 400, 200);

        // Text Fields and Labels
        JLabel hotelNameLabel = new JLabel("Enter hotel name:");
        hotelNameLabel.setForeground(Color.white);
        hotelNameTextField = new JTextField();

        JLabel standardRoomsLabel = new JLabel("Enter number of standard rooms (1-50):");
        standardRoomsLabel.setForeground(Color.white);
        numStandardRoomsTextField = new JTextField();
        numStandardRoomsTextField.addKeyListener(new KeyAdapter() { // allows only backspace and numbers
            public void keyPressed(KeyEvent ke) {
                numStandardRoomsTextField.setEditable(ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9'
                        || ke.getKeyChar() == '\b');
            }
        });

        JLabel deluxeRoomsLabel = new JLabel("Enter number of deluxe rooms (0-50):");
        deluxeRoomsLabel.setForeground(Color.white);
        numDeluxeRoomsTextField = new JTextField();
        numDeluxeRoomsTextField.addKeyListener(new KeyAdapter() { // allows only backspace and numbers
            public void keyPressed(KeyEvent ke) {
                numDeluxeRoomsTextField.setEditable(ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9'
                        || ke.getKeyChar() == '\b');
            }
        });


        JLabel executiveRoomsLabel = new JLabel("Enter number of executive rooms (0-50):");
        executiveRoomsLabel.setForeground(Color.white);
        numExecutiveRoomsTextField = new JTextField();
        numExecutiveRoomsTextField.addKeyListener(new KeyAdapter() { // allows only backspace and numbers
            public void keyPressed(KeyEvent ke) {
                numExecutiveRoomsTextField.setEditable(ke.getKeyChar() >= '0' && ke.getKeyChar() <= '9'
                        || ke.getKeyChar() == '\b');
            }
        });

        // Add Labels and Text Fields to Menu Panel
        menuPanel.add(hotelNameLabel);
        menuPanel.add(hotelNameTextField);

        menuPanel.add(standardRoomsLabel);
        menuPanel.add(numStandardRoomsTextField);

        menuPanel.add(deluxeRoomsLabel);
        menuPanel.add(numDeluxeRoomsTextField);

        menuPanel.add(executiveRoomsLabel);
        menuPanel.add(numExecutiveRoomsTextField);

        // Button Panel
        createHotelButton = new JButton("Create Hotel");
        exitButton = new JButton("Back");
        buttonPanel.setBounds(75, 350, 400, 50);
        buttonPanel.add(createHotelButton);
        buttonPanel.add(exitButton);

        frame.add(titlePanel);
        frame.add(menuPanel);
        frame.add(buttonPanel);

        // Action Listeners for Buttons
        //TO BE MOVED TO CONTROLLER
        createHotelButton.addActionListener(e -> {
            // Implement the logic to create the hotel using the controller
            hotelName = hotelNameTextField.getText().trim();
            standardRooms = Integer.parseInt(numStandardRoomsTextField.getText().trim());
            deluxeRooms = Integer.parseInt(numDeluxeRoomsTextField.getText().trim());
            executiveRooms = Integer.parseInt(numExecutiveRoomsTextField.getText().trim());

            // Validate inputs and call the controller's method to create the hotel
            // For now, we just print a confirmation message
            totalRooms = standardRooms + deluxeRooms + executiveRooms;

            if(totalRooms > 50){
                JOptionPane.showMessageDialog(frame, "Rooms cannot exceed 50!");
            }
            else{
                JOptionPane.showMessageDialog(frame, "Hotel created successfully with " + totalRooms + " rooms.");
                //add to array
            }
            Hotel newHotel = new Hotel(hotelName, 0);
            for (int i = 0; i < standardRooms; i++) {
                int roomNo = newHotel.getNextAvailableRoomNumber();
                newHotel.addRoom(new StandardRoom(roomNo, newHotel.getBasePrice()));
            }
            for (int i = 0; i < deluxeRooms; i++) {
                int roomNo = newHotel.getNextAvailableRoomNumber();
                newHotel.addRoom(new DeluxeRoom(roomNo, newHotel.getBasePrice()));
            }
            for (int i = 0; i < executiveRooms; i++) {
                int roomNo = newHotel.getNextAvailableRoomNumber();
                newHotel.addRoom(new ExecutiveRoom(roomNo, newHotel.getBasePrice()));
            }
            system.hotels.add(newHotel);
        });

        exitButton.addActionListener(e -> {frame.setVisible(false); MenuGUI.frame.setVisible(true);});
    }

    public String getHotelName(){
        return hotelName;
    }

    public int getStandardRooms(){
        return standardRooms;
    }

    public int getDeluxeRooms(){
        return deluxeRooms;
    }

    public int getExecutiveRooms() {
        return executiveRooms;
    }

    public static void showCreateHotelGUI(HotelManager system){
        new CreateHotelGUI(system);
    }
}
