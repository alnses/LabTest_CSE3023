<%-- 
    Document   : book_session
    Created on : 16 Jun 2026, 2:20:45 PM
    Author     : MP2-4
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="header.html" %>
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css" />
<div class="subject-container">
    <div class="top-buttons">
        <a href="<%=request.getContextPath()%>/index.jsp" class="back-btn"><span class="icon">←</span> Back</a>
    </div>

    <h2>Book a Training Session</h2>
    <form method="POST" action="BookSessionServlet">
        <label>Student Name:<br/>
            <input type="text" name="student_name" required />
        </label>
        <br/><br/>
        <label>Branch Location:<br/>
            <select name="branch_location" required>
                <option value="Kuala Lumpur">Kuala Lumpur</option>
                <option value="Penang">Penang</option>
                <option value="Johor">Johor</option>
            </select>
        </label>
        <br/><br/>
        <label>Lesson Type:<br/>
            <select name="lesson_type" required>
                <option value="Manual Car">Manual Car</option>
                <option value="Automatic Car">Automatic Car</option>
                <option value="Motorcycle">Motorcycle</option>
            </select>
        </label>
        <br/><br/>
        <button type="submit">Book Session</button>
    </form>
</div>

<%@ include file="footer.jsp" %>
