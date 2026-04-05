package controller;
import java.io.*;
import dao.UserDao;
import dto.UserDto;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/UpdateServlet")
public class UpdateServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String quantity = request.getParameter("quantity");
        String price = request.getParameter("price");
        String category = request.getParameter("category");
        String description = request.getParameter("description");
        String unit = request.getParameter("unit"); // Capture Unit

        UserDto product = new UserDto();
        product.setId(id);
        product.setName(name);
        product.setQuantity(quantity);
        product.setPrice(price);
        product.setCategory(category);
        product.setDescription(description);
        product.setUnit(unit); // Set Unit

        if (new UserDao().updateProduct(product) != 0) {
            response.sendRedirect("ViewAllProduct");
        } else {
            out.print("<script>alert('Update Failed'); history.back();</script>");
        }
    }
}