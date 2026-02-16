package com.wipro.gym.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.gym.bean.GymBean;
import com.wipro.gym.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        try {

            if ("newRecord".equals(operation)) {

                GymBean bean = new GymBean();

                bean.setMemberName(request.getParameter("memberName"));
                bean.setMembershipType(request.getParameter("membershipType"));

                // Date conversion
                String dateStr = request.getParameter("joiningDate");
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date date = sdf.parse(dateStr);
                bean.setJoiningDate(date);

                // Integer conversion
                bean.setDurationMonths(
                        Integer.parseInt(request.getParameter("durationMonths")));

                bean.setFees(
                        Integer.parseInt(request.getParameter("fees")));

                bean.setRemarks(request.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if ("SUCCESS".equals(result)) {
                    response.sendRedirect("success.html");
                } else {
                    response.sendRedirect("error.html");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();   // 🔥 Shows real error in console
            response.sendRedirect("error.html");
        }
    }
}
