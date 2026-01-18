package dao;

import db.DatabaseConnection;
import model.Guest;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class GuestDAO {

    public void addGuest(Guest guest) {
        String sql = "INSERT INTO guest (first_name, last_name, phone, email) VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, guest.getFirstName());
            ps.setString(2, guest.getLastName());
            ps.setString(3, guest.getPhone());
            ps.setString(4, guest.getEmail());
            ps.executeUpdate();

            System.out.println("Guest added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
