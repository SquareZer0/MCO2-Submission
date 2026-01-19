package View;

import javax.swing.*;
import Model.Hotel;
import Model.HotelManager;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import static java.awt.Color.darkGray;

public class ViewHotelInformationGUI {

    public static JFrame frame;
    private JButton highLButton;
    private JButton lowLButton;
    private JButton exitButton;

    private Hotel hotel;
    private HotelManager system;

    public ViewHotelInformationGUI(Hotel hotel, HotelManager system){
        this.hotel = hotel;
        this.system = system;
        initialize(hotel);
    }

    private void initialize(Hotel hotel){

        highLButton = new JButton("High Level");
        lowLButton = new JButton("Low Level");
        exitButton = new JButton("Back");

        frame = new JFrame("View Hotel" + hotel.getName() + "Information");

        JLabel titleLabel = new JLabel(hotel.getName());
        JPanel titlePanel = new JPanel();
        JPanel menuPanel = new JPanel();

        //Overall Frame
        frame.setVisible(true);
        frame.setSize(550, 650);
        frame.setLayout(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        //Title Label
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setVerticalAlignment(JLabel.CENTER);
        titleLabel.setForeground(Color.white);
        titleLabel.setFont(new Font("Century Gothic", Font.BOLD, 30));

        //Title Panel
        titlePanel.setBackground(Color.black);
        titlePanel.setBounds(75, 40, 400, 50);
        titlePanel.add(titleLabel);


        //Menu Panel
        menuPanel.setBackground(darkGray);
        menuPanel.setBounds(75, 100, 400, 450);
        menuPanel.setLayout(null);
        menuPanel.add(highLButton);
        menuPanel.add(lowLButton);
        menuPanel.add(exitButton);

        //BUTTONS

        //High Level Button
        highLButton.setHorizontalTextPosition(JLabel.CENTER);
        highLButton.setVerticalTextPosition(JLabel.CENTER);
        highLButton.setBounds(20, 100, 170, 100);

        //Low Level Button
        lowLButton.setHorizontalTextPosition(JLabel.CENTER);
        lowLButton.setVerticalTextPosition(JLabel.CENTER);
        lowLButton.setBounds(220, 100, 170, 100);

        //Exit Button
        exitButton.setHorizontalTextPosition(JLabel.CENTER);
        exitButton.setVerticalTextPosition(JLabel.CENTER);
        exitButton.setBounds(150, 250, 100, 50);

        //Frame Components
        frame.add(titlePanel);
        frame.add(menuPanel);

        //Action Listeners

        //High Level Button
        highLButton.addActionListener(e -> {
            //Display a pop-up message for the High Level Info
            JOptionPane.showMessageDialog(frame, "Hotel Name: " + hotel.getName()
                                        +"\nTotal Rooms: " + hotel.getNumRooms()
                                        + "\nTotal Earnings: Php " + hotel.getTotalEarnings());
        });

        //Low Level Button
        lowLButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ViewLowLevelInformationGUI.showLowLevelInformationGUI(hotel, system);
                frame.setVisible(false);
            }
        });
        //Exit Button
        exitButton.addActionListener(e -> {frame.setVisible(false); ViewHotelGUI.frame.setVisible(true);});

    }

    public static void showViewHotelInformationGUI(Hotel hotel, HotelManager system){
        new ViewHotelInformationGUI(hotel, system);
    }
}
