package com.example.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;


@WebServlet("/VehicleServiceBooking")
public class VehicleServiceBooking extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/vehicleservice";
    private static final String DB_USER = "root"; // change to your MySQL username
    private static final String DB_PASS = "cslikitha"; // change to your MySQL password

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String vehicle = request.getParameter("vehicle");
        String serviceType = request.getParameter("serviceType");
        String date = request.getParameter("date");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            // Insert booking
            String insertSQL = "INSERT INTO bookings (customer_name, phone, vehicle_model, service_type, booking_date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertSQL);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, vehicle);
            ps.setString(4, serviceType);
            ps.setString(5, date);
            ps.executeUpdate();

            out.println("<h2>Booking Successful!</h2>");
            out.println("<h3>All Bookings:</h3>");

            // Display bookings
            String selectSQL = "SELECT * FROM bookings ORDER BY booking_date DESC";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectSQL);

            out.println("<table border='1'>");
            out.println("<tr><th>ID</th><th>Customer Name</th><th>Phone</th><th>Vehicle</th><th>Service Type</th><th>Date</th><th>Status</th></tr>");
            while (rs.next()) {
                out.println("<tr><td>" + rs.getInt("id") + "</td><td>"
                        + rs.getString("customer_name") + "</td><td>"
                        + rs.getString("phone") + "</td><td>"
                        + rs.getString("vehicle_model") + "</td><td>"
                        + rs.getString("service_type") + "</td><td>"
                        + rs.getDate("booking_date") + "</td><td>"
                        + rs.getString("status") + "</td></tr>");
            }
            out.println("</table>");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
        System.out.println(name+" "+phone+" "+vehicle+" "+serviceType+" "+date);
    }
}
