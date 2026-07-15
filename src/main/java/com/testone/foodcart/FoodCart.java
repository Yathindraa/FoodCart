package com.testone.foodcart;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FoodCart
 */
@WebServlet("/FoodCart")
public class FoodCart extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// get the data from the database(model)
		try {
			List<Food> vegItems = FoodCartDbUtil.getFoodList("Veg");
			List<Food> nonVegItems = FoodCartDbUtil.getFoodList("Non-Veg");
			List<Food> chineseItems = FoodCartDbUtil.getFoodList("Chinese");
			List<Food> beverageItems = FoodCartDbUtil.getFoodList("Beverages");
			request.setAttribute("vegItems", vegItems);
			request.setAttribute("nonVegItems", nonVegItems);
			request.setAttribute("chineseItems", chineseItems);
			request.setAttribute("beverageItems", beverageItems);
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		// redirect to a different page(view)
		RequestDispatcher dispatcher = request.getRequestDispatcher("show-food.jsp");
		dispatcher.forward(request, response);
	}
}