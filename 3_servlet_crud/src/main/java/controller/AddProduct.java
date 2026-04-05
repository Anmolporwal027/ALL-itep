package controller;

import java.io.IOException;
import java.io.PrintWriter;
import dao.UserDao;
import dto.UserDto;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddProduct")
public class AddProduct extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String quantity = request.getParameter("quantity");
        String price = request.getParameter("price");
        String category = request.getParameter("category");
        String description = request.getParameter("description");
        String unit = request.getParameter("unit"); // New Parameter

        // Basic Validation
        if (name == null || quantity == null || !quantity.matches("^\\d+$") || price == null) {
            out.print("<script>alert('Invalid Input');</script>");
            RequestDispatcher rd = request.getRequestDispatcher("AddProductForm");
            rd.include(request, response);
            return;
        }

        UserDto userDto = new UserDto();
        userDto.setName(name);
        userDto.setQuantity(quantity);
        userDto.setPrice(price);
        userDto.setCategory(category);
        userDto.setDescription(description);
        userDto.setUnit(unit); // Set Unit

        UserDao userDao = new UserDao();
        int i = userDao.addProduct(userDto);
        if (i == 1) {
            out.print("<script>alert('Product added successfully'); window.location='ViewAllProduct';</script>");
        } else {
            out.print("<script>alert('Error while Adding Product'); window.location='AddProductForm';</script>");
        }
    }
}