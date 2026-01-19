package View;

import Model.Hotel;
import Model.HotelManager;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ManageHotelGUI {

    private ArrayList<String> hotelList;
    public static JFrame frame;
    private JButton selectButton;
    private JButton exitButton;
    private Hotel selected;
    private HotelManager system;

    public ManageHotelGUI(HotelManager system){
        hotelList = new ArrayList<>(); // Initialize the hotelList
        this.system = system;
        for (Hotel hotel : system.hotels) {
            hotelList.add(hotel.getName());
        }
        initialize(system.hotels); // Pass the hotels to initialize
    }

    private void initialize(ArrayList<Hotel> hotels) {
        frame = new JFrame("Manage Hotels");
        selectButton = new JButton("Select Hotel");
        exitButton = new JButton("Back");

        JLabel titleLabel = new JLabel("Manage Hotel");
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

        //Select Hotel Button
        menuPanel.add(selectButton);
        selectButton.setBounds(50, 360, 130, 50);

        // Exit Button
        menuPanel.add(exitButton);
        exitButton.setBounds(220, 360, 130, 50);
        exitButton.addActionListener(e -> {frame.setVisible(false); MenuGUI.frame.setVisible(true);});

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

        selectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ManageHotelInformationGUI.showManageHotelInformationGUI(selected, system);
                frame.setVisible(false);
            }
        });

        // Set frame visible
        frame.setVisible(true);
    }

    public static void showManageHotelGUI(HotelManager system){
        new ManageHotelGUI(system);
    }

}
