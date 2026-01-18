package dao;

import db.DatabaseConnection;
import model.Room;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RoomDAO {

    public void addRoom(Room room) {
        String sql = "INSERT INTO room (room_number, room_type, price_per_night, is_available) VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, room.getRoomNumber());
            ps.setString(2, room.getRoomType());
            ps.setDouble(3, room.getPrice());
            ps.setBoolean(4, room.isAvailable());
            ps.executeUpdate();

            System.out.println("Room added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showAvailableRooms() {
        String sql = "SELECT * FROM room WHERE is_available = true";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | Room " +
                                rs.getString("room_number") +
                                " | " + rs.getString("room_type")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
