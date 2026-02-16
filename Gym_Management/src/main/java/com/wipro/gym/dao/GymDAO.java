package com.wipro.gym.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.DriverManager;

import com.wipro.gym.bean.GymBean;

public class GymDAO {

    public String createRecord(GymBean bean) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/gymdb",
                    "root",
                    "root");

            String sql = "INSERT INTO gym_members " +
                    "(member_name, membership_type, joining_date, duration_months, fees, remarks) " +
                    "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bean.getMemberName());
            ps.setString(2, bean.getMembershipType());
            ps.setDate(3, new java.sql.Date(bean.getJoiningDate().getTime()));
            ps.setInt(4, bean.getDurationMonths());
            ps.setInt(5, bean.getFees());
            ps.setString(6, bean.getRemarks());

            int rows = ps.executeUpdate();

            con.close();

            if (rows > 0) {
                return "SUCCESS";
            } else {
                return "FAIL";
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }
}
