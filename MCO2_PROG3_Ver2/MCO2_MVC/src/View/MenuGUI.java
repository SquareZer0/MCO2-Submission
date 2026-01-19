package View;

import Model.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.awt.Color.*;

public class MenuGUI {
    public static JFrame frame;
    private JButton cHButton;
    private JButton vHButton;
    private JButton mHButton;
    private JButton sBButton;
    private JButton exitButton;

    public MenuGUI(HotelManager system){

        cHButton = new JButton();
        vHButton = new JButton();
        mHButton = new JButton();
        sBButton = new JButton();
        exitButton = new JButton();

        frame = new JFrame("Hotel Reservation System");

        JLabel titleLabel = new JLabel();
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel();

        //Overall Frame
        frame.setVisible(true);
        frame.setSize(550, 650);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(titlePanel);
        frame.add(menuPanel);

        //Title Label
        titleLabel.setText("Hotel Reservation System");
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
        titleLabel.setForeground(Color.white);
        titleLabel.setFont(new Font("Century Gothic", Font.BOLD, 30));

        //Title Panel
        titlePanel.setBackground(black);
        titlePanel.setBounds(75, 75, 400, 50);
        titlePanel.add(titleLabel);

        //Menu Panel
        menuPanel.setBackground(darkGray);
        menuPanel.setBounds(75, 100, 400, 450);
        menuPanel.setLayout(null);
        menuPanel.add(cHButton);
        menuPanel.add(vHButton);
        menuPanel.add(mHButton);
        menuPanel.add(sBButton);
        menuPanel.add(exitButton);

        //BUTTONS

        //Create Hotel Button
        cHButton.setText("Create Hotel");
        cHButton.setHorizontalTextPosition(JLabel.CENTER);
        cHButton.setVerticalTextPosition(JLabel.CENTER);
        cHButton.setBounds(15, 100, 160, 75);

        //View Hotel Button
        vHButton.setText("View Hotel");
        vHButton.setHorizontalTextPosition(JLabel.CENTER);
        vHButton.setVerticalTextPosition(JLabel.CENTER);
        vHButton.setBounds(225, 100, 160, 75);

        //Manage Hotel Button
        mHButton.setText("Manage Hotel");
        mHButton.setHorizontalTextPosition(JLabel.CENTER);
        mHButton.setVerticalTextPosition(JLabel.CENTER);
        mHButton.setBounds(15, 235, 160, 75);

        //Simulate Booking Button
        sBButton.setText("Simulate Booking");
        sBButton.setHorizontalTextPosition(JLabel.CENTER);
        sBButton.setVerticalTextPosition(JLabel.CENTER);
        sBButton.setBounds(225, 235, 160, 75);

        //Exit Button
        exitButton.setText("EXIT");
        exitButton.setHorizontalTextPosition(JLabel.CENTER);
        exitButton.setVerticalTextPosition(JLabel.CENTER);
        exitButton.setBounds(120, 340, 160, 75);

        //Action Listeners

        //Create Hotel Button
        cHButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CreateHotelGUI.showCreateHotelGUI(system);
                frame.setVisible(false);
            }
        });

        //View Hotel Button
        vHButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ViewHotelGUI.showViewHotelGUI(system);
                frame.setVisible(false);
            }
        });

        //Manage Hotel Button
        mHButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ManageHotelGUI.showManageHotelGUI(system);
                frame.setVisible(false);
            }
        });

        //Simulate Booking Button
        sBButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SimulateBookingGUI.showSimulateBookingGUI(system);
                frame.setVisible(false);
            }
        });

        //Exit Button
        exitButton.addActionListener(e -> System.exit(0));
    }

    public JFrame getFrame(){
        return frame;
    }

    public JButton getCreateHotelButton(){
        return cHButton;
    }

    public JButton getViewHotelButton(){
        return vHButton;
    }

    public JButton getManageHotelButton(){
        return mHButton;
    }

    public JButton getSimulateBookingButton(){
        return sBButton;
    }

    public JButton getExitButton(){
        return exitButton;
    }

    //DEBUGGING
    public static void main(String[] args) {

        HotelManager system = new HotelManager();

        Hotel hotel1 = new Hotel("bob", 0);
        for (int i = 0; i < 30; i++) {
            int roomNo = hotel1.getNextAvailableRoomNumber();
            hotel1.addRoom(new StandardRoom(roomNo, hotel1.getBasePrice()));
        }
        for (int i = 0; i < 15; i++) {
            int roomNo = hotel1.getNextAvailableRoomNumber();
            hotel1.addRoom(new DeluxeRoom(roomNo, hotel1.getBasePrice()));
        }
        for (int i = 0; i < 5; i++) {
            int roomNo = hotel1.getNextAvailableRoomNumber();
            hotel1.addRoom(new ExecutiveRoom(roomNo, hotel1.getBasePrice()));
        }

        system.hotels.add(hotel1);

        Hotel hotel2 = new Hotel("john", 0);
        for (int i = 0; i < 30; i++) {
            int roomNo = hotel2.getNextAvailableRoomNumber();
            hotel2.addRoom(new StandardRoom(roomNo, hotel2.getBasePrice()));
        }
        for (int i = 0; i < 15; i++) {
            int roomNo = hotel2.getNextAvailableRoomNumber();
            hotel2.addRoom(new DeluxeRoom(roomNo, hotel2.getBasePrice()));
        }
        for (int i = 0; i < 5; i++) {
            int roomNo = hotel2.getNextAvailableRoomNumber();
            hotel2.addRoom(new ExecutiveRoom(roomNo, hotel2.getBasePrice()));
        }

        system.hotels.add(hotel2);

        Hotel hotel3 = new Hotel("tarzan", 0);

        system.hotels.add(hotel3);

        Reservation reservation = new Reservation("irish", 28, 31, hotel1.findRoom(401), "PAYDAY");
        hotel1.addReservation(reservation);
        hotel1.findRoom(401).bookRoom(28, 31);

        Reservation reservation2 = new Reservation("prince", 3, 10, hotel1.findRoom(403), "I_WORK_HERE");
        hotel1.addReservation(reservation2);
        hotel1.findRoom(403).bookRoom(3, 10);

        new MenuGUI(system);
    }
}
