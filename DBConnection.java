package DemoProject;


	import java.sql.Connection;
	import java.sql.DriverManager;

	public class DBConnection {
	    private static Connection con;

	    public static Connection getConnection() {
	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	    		String url="jdbc:mysql://localhost:3306/cab_management";
	    		String user="root";
	    		String password="TIGER";
	    		con=DriverManager.getConnection(url,user,password);
	            
	        } catch (Exception e) {
	            System.out.println("Database connection error: " + e);
	        }
	        return con;
	    }
	}


