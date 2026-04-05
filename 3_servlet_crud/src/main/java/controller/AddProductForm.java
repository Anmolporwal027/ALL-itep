package controller;
import java.io.*;
import java.util.List;
import dao.UserDao;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddProductForm")
public class AddProductForm extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        request.getRequestDispatcher("profileHeader.html").include(request, response);

        out.print("<div id='container'><div id='card'>");
        out.print("<h2><i class='fa fa-cart-plus'></i> Add New Product</h2>");
        out.print("<form action='AddProduct' method='post'>");
        
        out.print("<label>Product Name</label>");
        out.print("<input type='text' name='name' placeholder='Enter product name' required>");
        
        // Quantity + Unit Row
        out.print("<label>Stock Quantity & Unit</label>");
        out.print("<div style='display:flex; gap:10px;'>");
        out.print("<input type='text' name='quantity' placeholder='e.g. 50' required style='flex:1;'>");
        out.print("<select name='unit' required style='flex:1;'>");
        out.print("<option value='Piece'>Per Piece</option>");
        out.print("<option value='Kg'>Kg</option>");
        out.print("<option value='Lit'>Litre</option>");
        out.print("<option value='Box'>Box</option>");
        out.print("<option value='Mtr'>Meter</option>");
        out.print("</select>");
        out.print("</div>");
        
        out.print("<label>Price (INR)</label>");
        out.print("<input type='text' name='price' placeholder='e.g. 1200' required>");
        
        out.print("<label>Category</label>");
        out.print("<select name='category' required>");
        out.print("<option value=''>-- Select --</option>");
        
        // Dynamic categories from Database
        UserDao dao = new UserDao();
        List<String> cats = dao.getAllCategories();
        for(String c : cats) {
            out.print("<option value='"+c+"'>"+c+"</option>");
        }
        out.print("</select>");
        
        out.print("<label>Product Description</label>");
        out.print("<textarea name='description' rows='3' required></textarea>");
        
        out.print("<input type='submit' value='Save Product'>");
        out.print("</form></div></div>");
    }
}