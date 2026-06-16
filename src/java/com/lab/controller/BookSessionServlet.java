package com.lab.controller;

import com.lab.model.SessionBean;
import com.lab.dao.SessionDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/BookSessionServlet")
public class BookSessionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final SessionDAO dao = new SessionDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String studentName = req.getParameter("student_name");
        String branch = req.getParameter("branch_location");
        String lesson = req.getParameter("lesson_type");

        SessionBean session = new SessionBean();
        session.setStudentName(studentName);
        session.setBranchLocation(branch);
        session.setLessonType(lesson);
        session.setStatus("Booked");

        dao.bookSession(session);

        resp.sendRedirect(req.getContextPath() + "/ScheduleServlet");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/book_session.jsp");
    }
}