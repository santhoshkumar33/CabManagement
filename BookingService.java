package DemoProject;



	import java.sql.*;
	import java.util.Scanner;

	public class BookingService {
	    Connection con = DBConnection.getConnection();
	    Scanner sc = new Scanner(System.in);

	    // Book a cab
	    public void bookCab(int customerId) {
	        try {
	            System.out.print("Enter Pickup Location: ");
	            String pickup = sc.nextLine();
	            System.out.print("Enter Drop Location: ");
	            String drop = sc.nextLine();

	            // Show available cabs
	            String sql = "SELECT cab_id, model, reg_no FROM cabs WHERE status='Available'";
	            Statement st = con.createStatement();
	            ResultSet rs = st.executeQuery(sql);

	            System.out.println("Available Cabs:");
	            while (rs.next()) {
	                System.out.println(rs.getInt(1) + " - " + rs.getString(2) + " (" + rs.getString(3) + ")");
	            }

	            System.out.print("Enter Cab ID to book: ");
	            int cabId = sc.nextInt();
	            sc.nextLine(); // consume newline

	            String sql2 = "INSERT INTO bookings (customer_id, cab_id, pickup, drop_location, date) VALUES (?, ?, ?, ?, CURDATE())";
	            PreparedStatement ps = con.prepareStatement(sql2);
	            ps.setInt(1, customerId);
	            ps.setInt(2, cabId);
	            ps.setString(3, pickup);
	            ps.setString(4, drop);
	            ps.executeUpdate();

	            String sql3 = "UPDATE cabs SET status='Booked' WHERE cab_id=?";
	            PreparedStatement ps2 = con.prepareStatement(sql3);
	            ps2.setInt(1, cabId);
	            ps2.executeUpdate();

	            System.out.println("🚖 Cab booked successfully!");
	        } catch (Exception e) {
	            System.out.println("Error: " + e);
	        }
	    }
	}


