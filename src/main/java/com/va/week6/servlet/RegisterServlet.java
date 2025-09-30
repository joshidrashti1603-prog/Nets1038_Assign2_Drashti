package com.va.week6.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.va.week6.dao.registerDAVO;
import com.va.week6.model.RegisterUser;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private registerDAVO registerDao;

    @Override
    public void init() { registerDao = new registerDAVO(); }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String userId        = request.getParameter("userId");
        String pass          = request.getParameter("pass");
        String fullName      = request.getParameter("fullName");
        String country       = request.getParameter("country");
        String zip           = request.getParameter("zip");
        String username      = request.getParameter("username");
        String userEmail     = request.getParameter("userEmail");
        String preferredName = request.getParameter("preferredName");
        String address       = request.getParameter("address");

        String err = null;
        if (userId == null || !userId.matches("^\\d{5,12}$")) {
            err = "User ID must be 5-12 digits.";
        } else if (fullName == null || fullName.length() > 20 || !fullName.matches("^[A-Za-z ]{1,20}$")) {
            err = "Full name must be letters/spaces only, max 20 chars.";
        } else if (pass == null || !pass.matches("^[A-Za-z0-9$%&*]{8,16}$")) {
            err = "Password invalid. Only letters, numbers, $,%,&,* allowed. Length 8-16.";
        } else if (zip == null || !zip.matches("^\\d{5}$")) {
            err = "Zip must be exactly 5 digits.";
        } else if (country == null || country.trim().isEmpty()) {
            err = "Country required.";
        } else if (username == null || username.trim().isEmpty()) {
            err = "Username required.";
        } else if (userEmail == null || userEmail.trim().isEmpty()) {
            err = "Email required.";
        }

        if (err != null) {
            request.setAttribute("error", err);
            request.setAttribute("userId", userId);
            request.setAttribute("fullName", fullName);
            request.setAttribute("username", username);
            request.setAttribute("userEmail", userEmail);
            request.getRequestDispatcher("/registerUser.jsp").forward(request, response);
            return;
        }

        RegisterUser u = new RegisterUser();
        u.setUserId(userId);
        u.setPass(pass);              
        u.setFullName(fullName);
        u.setCountry(country);
        u.setZip(zip);
        u.setUsername(username);
        u.setUserEmail(userEmail);
        u.setPreferredName(preferredName);
        u.setAddress(address);

        try {
            int rows = registerDao.registerUSER(u);
            if (rows > 0) {
                response.sendRedirect("NewFile.jsp"); // success page
            } else {
                request.setAttribute("error", "Insert failed.");
                request.getRequestDispatcher("/registerUser.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/registerUser.jsp").forward(request, response);
        }

    }
}
