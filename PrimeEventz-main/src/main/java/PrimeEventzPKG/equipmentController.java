package PrimeEventzPKG;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class equipmentController {
    private static boolean isSuccess;

    public static boolean insertEquipment(String name, String category, double pricePerDay, String description, String image) {
        isSuccess = false;
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            String sql = "INSERT INTO equipment (name, category, price_per_day, description, image) " +
                         "VALUES ('" + name + "', '" + category + "', " + pricePerDay + ", '" + description + "', '" + image + "')";

            int rs = stmt.executeUpdate(sql);
            isSuccess = rs > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }
    public static List<equipmentModel> getAllEquipments() {
        List<equipmentModel> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM equipment");

            while (rs.next()) {
                equipmentModel eq = new equipmentModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getDouble("price_per_day"),
                    rs.getString("description"),
                    rs.getString("image")
                );
                list.add(eq);
            }

            System.out.println("Equipment retrieved: " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public static boolean updateEquipment(int id, String name, String category, double pricePerDay, String description, String image) {
        isSuccess = false;
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            String sql = "UPDATE equipment SET name = '" + name + "', category = '" + category + "', " +
                         "price_per_day = " + pricePerDay + ", description = '" + description + "', image = '" + image + "' " +
                         "WHERE id = " + id;

            int rs = stmt.executeUpdate(sql);
            isSuccess = rs > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }
    public static equipmentModel getEquipmentById(int id) {
        equipmentModel eq = null;
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM equipment WHERE id = " + id);

            if (rs.next()) {
                eq = new equipmentModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getDouble("price_per_day"),
                    rs.getString("description"),
                    rs.getString("image")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return eq;
    }
    public static boolean deleteEquipment(int id) {
        boolean isSuccess = false;
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            String sql = "DELETE FROM equipment WHERE id = " + id;

            int rowsAffected = stmt.executeUpdate(sql);
            isSuccess = rowsAffected > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }

   
    }
