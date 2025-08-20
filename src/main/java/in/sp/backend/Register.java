package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/regForm")
public class Register extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {
        
        PrintWriter out = resp.getWriter();

        String myname = req.getParameter("username");
        String myemail = req.getParameter("email1");
        String mypassword = req.getParameter("pass1");
        String mygender = req.getParameter("gender");  // fixed name
        String mycity = req.getParameter("city1");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/yt_demo", "root", "root"
            );

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO register(name, email, password, gender, city) VALUES (?, ?, ?, ?, ?)"
            );
            ps.setString(1, myname);
            ps.setString(2, myemail);
            ps.setString(3, mypassword);
            ps.setString(4, mygender);
            ps.setString(5, mycity);

            int count = ps.executeUpdate();

            resp.setContentType("text/html");

            if (count > 0) {
                out.print("<h3 style='color:green;'> USER REGISTERED SUCCESSFULLY </h3>");
            } else {
                out.print("<h3 style='color:red;'> REGISTRATION FAILED </h3>");
            }

            RequestDispatcher rd = req.getRequestDispatcher("/register.jsp");
            rd.include(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            resp.setContentType("text/html");
            out.print("<h3 style='color:red;'> Exception occurred : " + e.getMessage() + " </h3>");
            RequestDispatcher rd = req.getRequestDispatcher("/register.jsp");
            rd.include(req, resp);
        }
    }
}
