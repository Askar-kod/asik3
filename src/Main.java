
import dao.GuestDAO;
import dao.RoomDAO;
import model.Guest;
import model.Room;

public class Main {
    public static void main(String[] args) {

        RoomDAO roomDAO = new RoomDAO();
        GuestDAO guestDAO = new GuestDAO();

        Room room = new Room("101", "Standard", 15000);
        roomDAO.addRoom(room);

        Guest guest = new Guest("Askar", "Jaksylikov", "87001234567", "askar@mail.com");
        guestDAO.addGuest(guest);

        roomDAO.showAvailableRooms();
    }
}
