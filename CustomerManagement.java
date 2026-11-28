
import java.sql.*;
import java.util.Scanner;

public class CustomerManagement {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/customer_db";
        String user = "root";
        String pass = "root";

        Scanner sc = new Scanner(System.in);

        try {
            // Connection
            Connection con = DriverManager.getConnection(
                url, user, pass);

            System.out.println("Database Connected!");

            // Customer Details
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            System.out.print("Enter City: ");
            String city = sc.nextLine();

            // Insert Customer
            String q = "INSERT INTO customers VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, city);

            ps.executeUpdate();

            System.out.println("Customer Registered Successfully!");

            // Display All Customers
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM customers");

            System.out.println("\nAll Customers:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +
                    rs.getString(2) + " " +
                    rs.getString(3) + " " +
                    rs.getString(4) + " " +
                    rs.getString(5));
            }

            // Search by Customer ID
            System.out.print("\nEnter Customer ID: ");
            int searchId = sc.nextInt();

            String q1 = "SELECT * FROM customers WHERE customer_id=?";

            PreparedStatement ps1 = con.prepareStatement(q1);
            ps1.setInt(1, searchId);

            ResultSet rs1 = ps1.executeQuery();

            if (rs1.next()) {
                System.out.println("Customer Found!");
                System.out.println("Name: " + rs1.getString(2));
                System.out.println("Email: " + rs1.getString(3));
                System.out.println("Phone: " + rs1.getString(4));
                System.out.println("City: " + rs1.getString(5));
            } else {
                System.out.println("Customer Not Found!");
            }

            // Search by Phone
            sc.nextLine();

            System.out.print("\nEnter Phone Number: ");
            String searchPhone = sc.nextLine();

            String q2 = "SELECT * FROM customers WHERE phone=?";

            PreparedStatement ps2 = con.prepareStatement(q2);
            ps2.setString(1, searchPhone);

            ResultSet rs2 = ps2.executeQuery();

            if (rs2.next()) {
                System.out.println("Customer Found!");
                System.out.println("Name: " + rs2.getString(2));
            } else {
                System.out.println("Customer Not Found!");
            }

            // Search by City
            System.out.print("\nEnter City: ");
            String searchCity = sc.nextLine();

            String q3 = "SELECT * FROM customers WHERE city=?";

            PreparedStatement ps3 = con.prepareStatement(q3);
            ps3.setString(1, searchCity);

            ResultSet rs3 = ps3.executeQuery();

            boolean found = false;

            System.out.println("\nCustomers in " + searchCity + ":");

            while (rs3.next()) {
                found = true;
                System.out.println(rs3.getString(2));
            }

            if (!found) {
                System.out.println("No Customers Found!");
            }

            // Close Connection
            rs3.close();
            ps3.close();
            rs2.close();
            ps2.close();
            rs1.close();
            ps1.close();
            rs.close();
            st.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
