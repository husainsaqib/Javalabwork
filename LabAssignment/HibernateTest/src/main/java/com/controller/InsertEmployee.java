
package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.Entity.Emp;
import com.DAO.EmployeeDao;
import com.DAO.EmployeeDAOImpl;

@WebServlet("/InsertEmployee")
public class InsertEmployee extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        Emp e = new Emp(name, email);

        try {

            EmployeeDao dao = new EmployeeDAOImpl();

            dao.saveEmp(e);

            response.sendRedirect("success.jsp");

        } catch (Exception ex) {

            ex.printStackTrace();
            response.getWriter().println("Error: " + ex.getMessage());

        }
    }
}
