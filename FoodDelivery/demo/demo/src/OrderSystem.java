import java.sql.*;
import java.util.Scanner;

public class OrderSystem {

    static final String URL = "jdbc:mysql://localhost:3306/hotel";
    static final String USER = "root";
    static final String PASSWORD = "your_password"; // change this

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Enter Customer ID:");
            int customerId = sc.nextInt();

            System.out.println("Enter Restaurant ID:");
            int restaurantId = sc.nextInt();

            System.out.println("Enter Delivery Person ID:");
            int deliveryId = sc.nextInt();

            String query = "INSERT INTO Orders(customer_id, restaurant_id, delivery_id) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            ps.setInt(2, restaurantId);
            ps.setInt(3, deliveryId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Order Placed Successfully!");
            } else {
                System.out.println("Order Failed!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}