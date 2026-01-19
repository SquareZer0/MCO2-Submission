package Controller;

import Model.HotelManager;
import View.MenuGUI;

public class Controller {
    private HotelManager hotelManager;
    private MenuGUI menuGUI;

    public Controller(HotelManager hotelManager) {
        this.hotelManager = hotelManager;
        this.menuGUI = new MenuGUI(hotelManager);
    }

    public void run() {
        menuGUI.getFrame().setVisible(true);
    }
}