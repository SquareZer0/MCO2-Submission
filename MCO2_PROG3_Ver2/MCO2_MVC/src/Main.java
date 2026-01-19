import Model.HotelManager;
import Controller.Controller;

public class Main {
    public static void main(String[] args) {
        HotelManager system = new HotelManager();
        // Initialize hotels and rooms here...
        Controller controller = new Controller(system);
        controller.run();
    }
}
