package DemoProject;



	import java.sql.*;
	import java.util.Scanner;

	public class CustomerService {
	    Connection con = DBConnection.getConnection();
	    Scanner sc = new Scanner(System.in);

	    // Register a new customer
	    public void registerCustomer() {
	        try {
	            System.out.print("Enter Name: ");
	            String name = sc.nextLine();
	            System.out.print("Enter Email: ");
	            String email = sc.nextLine();
	            System.out.print("Enter Password: ");
	            String password = sc.nextLine();
	            System.out.print("Enter Phone: ");
	            String phone = sc.nextLine();

	            String sql = "INSERT INTO customers (name, email, password, phone) VALUES (?, ?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, name);
	            ps.setString(2, email);
	            ps.setString(3, password);
	            ps.setString(4, phone);
	            ps.executeUpdate();

	            System.out.println("✅ Registration Successful!");
	        } catch (SQLIntegrityConstraintViolationException e) {
	            System.out.println("⚠️ Email already registered!");
	        } catch (Exception e) {
	            System.out.println("Error: " + e);
	        }
	    }

	    // Login
	    public int loginCustomer() {
	        int customerId = -1;
	        try {
	            System.out.print("Enter Email: ");
	            String email = sc.nextLine();
	            System.out.print("Enter Password: ");
	            String password = sc.nextLine();

	            String sql = "SELECT customer_id FROM customers WHERE email=? AND password=?";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, email);
	            ps.setString(2, password);
	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {
	                customerId = rs.getInt(1);
	                System.out.println("✅ Login Successful! Welcome.");
	            } else {
	                System.out.println("❌ Invalid email or password!");
	            }
	        } catch (Exception e) {
	            System.out.println("Error: " + e);
	        }
	        return customerId;
	    }
	}


