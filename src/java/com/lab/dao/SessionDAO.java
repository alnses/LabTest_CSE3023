package com.lab.dao;

import com.lab.model.SessionBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SessionDAO {

    // update credentials
    private static final String URL = "jdbc:mysql://localhost:3306/drivesmart_db?serverTimezone=UTC&useSSL=false";
    private static final String USER = "root";
    private static final String PASS = "";

    private Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/drivesmart_db?serverTimezone=UTC&useSSL=false",
                    "root",
                    ""
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    public void bookSession(SessionBean session) {
        String sql = "INSERT INTO Training_Sessions (student_name, branch_location, lesson_type, status) VALUES (?,?,?,?)";
        try (Connection conn = getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, session.getStudentName());
            ps.setString(2, session.getBranchLocation());
            ps.setString(3, session.getLessonType());
            ps.setString(4, session.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<SessionBean> getAllSessions() {
        String sql = "SELECT session_id, student_name, branch_location, lesson_type, status FROM Training_Sessions ORDER BY branch_location ASC";
        List<SessionBean> list = new ArrayList<>();
        try (Connection conn = getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                SessionBean s = new SessionBean(
                        rs.getInt("session_id"),
                        rs.getString("student_name"),
                        rs.getString("branch_location"),
                        rs.getString("lesson_type"),
                        rs.getString("status")
                );
                list.add(s);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<SessionBean> getSessionsByStudent(String studentName) {
        String sql = "SELECT session_id, student_name, branch_location, lesson_type, status FROM Training_Sessions WHERE student_name = ? ORDER BY created_at DESC";
        List<SessionBean> list = new ArrayList<>();
        try (Connection conn = getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentName);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SessionBean(
                            rs.getInt("session_id"),
                            rs.getString("student_name"),
                            rs.getString("branch_location"),
                            rs.getString("lesson_type"),
                            rs.getString("status")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
