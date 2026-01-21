/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import db.DBConnection;
import models.Soldier;
import java.sql.Connection;
import java.sql.PreparedStatement;
/**
 *
 * @author Morine
 */
public class SoldierDAO {
    
    // Method to add a Soldier to the database
    public void addSoldier(Soldier soldier) {
        String sql = "INSERT INTO soldiers(name, rank, unit_id, years_of_service) VALUES (?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, soldier.getName());
            ps.setString(2, soldier.getRank());
            ps.setInt(3, soldier.getUnitId());
            ps.setInt(4, soldier.getYearsOfService());

            ps.executeUpdate();
            System.out.println("Soldier added successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
