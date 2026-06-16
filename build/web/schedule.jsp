<%-- 
    Document   : schedule
    Created on : 16 Jun 2026, 2:21:07 PM
    Author     : MP2-4
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.html" %>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css" />
<div class="subject-container">
    <div class="top-buttons">
        <a href="<%=request.getContextPath()%>/index.jsp" class="back-btn"><span class="icon">←</span> Back</a>
    </div>
</div>
<h2>Centralized Schedule</h2>
<table border="1" cellpadding="6" cellspacing="0">
    <thead>
        <tr>
            <th>Session ID</th>
            <th>Student Name</th>
            <th>Branch Location</th>
            <th>Lesson Type</th>
            <th>Status</th>
        </tr>
    </thead>
    <tbody>
        <%
            java.util.List list = (java.util.List) request.getAttribute("sessionList");
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    com.lab.model.SessionBean s = (com.lab.model.SessionBean) o;
        %>
        <tr>
            <td><%= s.getSessionId()%></td>
            <td><%= s.getStudentName()%></td>
            <td><%= s.getBranchLocation()%></td>
            <td><%= s.getLessonType()%></td>
            <td><%= s.getStatus()%></td>
        </tr>
        <%
            }
        } else {
        %>
        <tr><td colspan="5">No sessions found.</td></tr>
        <%
            }
        %>
    </tbody>
</table>

<%@ include file="footer.jsp" %>