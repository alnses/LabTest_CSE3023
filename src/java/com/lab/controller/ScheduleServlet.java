package com.lab.controller;

import com.lab.dao.SessionDAO;
import com.lab.model.SessionBean;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.RequestDispatcher;
import java.io.IOException;
import java.util.List;

@WebServlet("/ScheduleServlet")
public class ScheduleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final SessionDAO dao = new SessionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<SessionBean> list = dao.getAllSessions();
        req.setAttribute("sessionList", list);
        RequestDispatcher rd = req.getRequestDispatcher("/schedule.jsp");
        rd.forward(req, resp);
    }
}