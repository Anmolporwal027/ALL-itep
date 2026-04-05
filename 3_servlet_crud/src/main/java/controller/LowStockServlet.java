package controller;
import java.io.*;
import java.util.List;
import dao.UserDao;
import dto.UserDto;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LowStockServlet")
public class LowStockServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        List<UserDto> list = new UserDao().getLowStock();

        request.getRequestDispatcher("profileHeader.html").include(request, response);
        out.print("<div id='container'><div id='card'>");
        out.print("<h2 style='color:red;'>Low Stock (< 10)</h2>");
        out.print("<table><thead><tr><th>ID</th><th>Name</th><th>Qty</th><th>Price</th><th>Category</th></tr></thead><tbody>");
        for (UserDto p : list) {
            String u = p.getUnit() == null ? "" : p.getUnit();
            out.print("<tr>");
            out.print("<td>"+p.getId()+"</td>");
            out.print("<td>"+p.getName()+"</td>");
            // Display Quantity with Unit
            out.print("<td style='font-weight:bold; color:red;'>" + p.getQuantity() + " " + u + "</td>");
            out.print("<td>"+p.getPrice()+"</td>");
            out.print("<td>"+p.getCategory()+"</td>");
            out.print("</tr>");
        }
        out.print("</tbody></table></div></div>");
    }
}