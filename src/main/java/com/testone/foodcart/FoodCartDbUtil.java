package com.testone.foodcart;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FoodCartDbUtil {
	
	public static List<Food> getFoodList(String category)
	        throws ClassNotFoundException, SQLException {

	    String url = "jdbc:mysql://localhost:3306/test";
	    String username = "root";
	    String password = "908831";

	    ArrayList<Food> food = new ArrayList<>();

	    // Load MySQL Driver
	    Class.forName("com.mysql.cj.jdbc.Driver");

	    // Get Connection
	    Connection con = DriverManager.getConnection(url, username, password);

	    // SQL Query
	    String sql = "SELECT * FROM foodCart A WHERE A.Category = ?  order by A.Price";

	    // Create Prepared Statement
	    PreparedStatement pstmt = con.prepareStatement(sql);

	    // Set the category parameter
	    pstmt.setString(1, category);

	    // Execute Query
	    ResultSet rs = pstmt.executeQuery();

	    // Read Data
	    while (rs.next()) {

	        int id = rs.getInt("id");
	        String item = rs.getString("item");
	        int price = rs.getInt("price");

	        Food f = new Food(id, item, price);
	        food.add(f);
	    }

	    // Close Resources
	    rs.close();
	    pstmt.close();
	    con.close();

	    return food;
	}
}