package com.va.week6.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.va.week6.dao.StudentDao;
import com.va.week6.model.Student;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private StudentDao stDao;

    @Override
    public void init() {
        stDao = new StudentDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String firstName = request.getParameter("firstName");
        String lastName  = request.getParameter("lastName");
        String grade     = request.getParameter("grade");

        if (firstName == null || firstName.trim().isEmpty() ||
            lastName == null  || lastName.trim().isEmpty() ||
            grade == null     || grade.trim().isEmpty()) {

            request.setAttribute("error", "All fields are required.");
            request.getRequestDispatcher("/RegistrationPage.jsp").forward(request, response);
            return;
        }

        Student st = new Student();
        st.setFirstName(firstName.trim());
        st.setLastName(lastName.trim());
        st.setGrade(grade.trim());

        try {
            stDao.registerStudent(st);
            response.sendRedirect("StudentInfo.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/RegistrationPage.jsp").forward(request, response);
        }
    }
}
