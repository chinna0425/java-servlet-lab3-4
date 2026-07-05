package org.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.utils.DBConnection;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String branch = request.getParameter("branch");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student(name,branch) VALUES(?,?)");

            ps.setString(1, name);
            ps.setString(2, branch);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                out.println("<h2>Student Added Successfully</h2>");

            } else {
                out.println("<h2>Student Not Added</h2>");
            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}