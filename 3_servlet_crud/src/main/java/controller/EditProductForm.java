package controller;
import java.io.*;
import java.util.List;
import dao.UserDao;
import dto.UserDto;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditProductForm")
public class EditProductForm extends HttpServlet{
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        int productId = Integer.parseInt(request.getParameter("id"));
        UserDao userDao = new UserDao();
        UserDto product = userDao.getProductById(productId);

        if (product == null) { out.print("Product not found"); return; }

        request.getRequestDispatcher("profileHeader.html").include(request, response);
        out.print("<div id='container'><div id='card'>");
        out.print("<h2>Update Product</h2>");
        out.print("<form action='UpdateServlet' method='post'>");
        out.print("<input type='hidden' name='id' value='" + product.getId() + "'>");
        
        out.print("<label>Name</label>");
        out.print("<input type='text' value='"+product.getName()+"' name='name' required>");
        
        out.print("<label>Quantity & Unit</label>");
        out.print("<div style='display:flex; gap:10px;'>");
        out.print("<input type='text' value='"+product.getQuantity()+"' name='quantity' required style='flex:1;'>");
        
        out.print("<select name='unit' required style='flex:1;'>");
        String[] units = {"Piece", "Kg", "Lit", "Box", "Mtr"};
        for(String u : units) {
            String sel = u.equals(product.getUnit()) ? "selected" : "";
            out.print("<option value='"+u+"' "+sel+">"+u+"</option>");
        }
        out.print("</select>");
        out.print("</div>");
        
        out.print("<label>Price</label>");
        out.print("<input type='text' value='"+product.getPrice()+"' name='price' required>");
        
        out.print("<label>Category</label>");
        out.print("<select name='category' required>");
        List<String> cats = userDao.getAllCategories();
        for(String c : cats) {
            String selected = c.equals(product.getCategory()) ? "selected" : "";
            out.print("<option value='"+c+"' "+selected+">"+c+"</option>");
        }
        out.print("</select>");

        out.print("<label>Description</label>");
        out.print("<textarea name='description' rows='4' required>"+product.getDescription()+"</textarea>");
        
        out.print("<input type='submit' value='Update'>");
        out.print("</form></div></div>");
    }
}