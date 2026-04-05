package controller;
import java.io.*;
import java.util.List;
import dao.UserDao;
import dto.UserDto;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewAllProduct")
public class ViewAllProduct extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String sort = request.getParameter("sort");
        List<UserDto> list = new UserDao().getAllProduct(sort);

        request.getRequestDispatcher("profileHeader.html").include(request, response);
        out.print("<div id='container' class='wide-container'><div id='card'>");
        out.print("<h2>Inventory</h2>");
        
        out.print("<table><thead><tr><th>ID</th><th>Details</th><th>Stock</th><th>Price</th><th>Category</th><th>Actions</th></tr></thead><tbody>");
        
        for (UserDto p : list) {
            String u = p.getUnit() == null ? "" : p.getUnit();
            out.print("<tr>");
            out.print("<td>#" + p.getId() + "</td>");
            out.print("<td><strong>" + p.getName() + "</strong><br><small>" + p.getDescription() + "</small></td>");
            
            // Display Quantity with Unit
            out.print("<td>" + p.getQuantity() + " " + u + "</td>");
            
            out.print("<td>₹" + p.getPrice() + "</td>");
            out.print("<td><span style='background:#e0e7ff; color:#4338ca; padding:4px 10px; border-radius:15px; font-size:12px;'>" + p.getCategory() + "</span></td>");
            out.print("<td>");
            out.print("<a href='EditProductForm?id="+p.getId()+"' style='color:#4f46e5; margin-right:15px;'><i class='fa fa-edit'></i></a>");
            out.print("<a href='DeleteServlet?id="+p.getId()+"' style='color:#ef4444;' onclick='return confirm(\"Delete?\")'><i class='fa fa-trash'></i></a>");
            out.print("</td>");
            out.print("</tr>");
        }
        out.print("</tbody></table></div></div>");
    }
}