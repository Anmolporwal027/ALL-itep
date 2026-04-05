package controller;
import java.io.IOException;
import dao.UserDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddCategoryServlet")
public class AddCategoryServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String newCat = request.getParameter("newCategory");
        if(newCat != null && !newCat.trim().isEmpty()) {
            UserDao dao = new UserDao();
            // Capitalize first letter
            newCat = newCat.substring(0, 1).toUpperCase() + newCat.substring(1).toLowerCase();
            dao.addCategory(newCat);
        }
        // Redirect back to the page the user came from, or home
        String referer = request.getHeader("Referer");
        response.sendRedirect(referer != null ? referer : "ProfileServlet");
    }
}