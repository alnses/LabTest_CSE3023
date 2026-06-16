<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.html" %>

<!-- Link to CSS (put this link into header.html head section for best practice) -->
<link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css" />

<div class="subject-container">
    <div class="subject-card" role="main" aria-labelledby="landing-title">
        <div class="subject-title" id="landing-title">
            <h1>DriveSmart Academy</h1>
            <p>Book lessons at any branch nationwide.</p>
        </div>

        <div class="top-buttons" style="justify-content:center;margin-top:18px;">
            <a href="<%=request.getContextPath()%>/book_session.jsp" class="add-btn" role="button">Book a Session</a>
            <a href="<%=request.getContextPath()%>/ScheduleServlet" class="edit-btn" role="button">View Schedule</a>
        </div>
    </div>
</div>

<%@ include file="footer.jsp" %>