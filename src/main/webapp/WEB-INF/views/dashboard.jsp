<%@ page import="org.example.entity.User" %>
<%@ page import="org.example.entity.Role" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Fraunces:wght@400;600;700&family=Space+Grotesk:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<%
    User user = (User) session.getAttribute("user");
%>
<div class="page">
    <aside class="sidebar">
        <div class="logo">Library Desk</div>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/dashboard">Dashboard</a>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/search">Search Books</a>
        <% if (user.getRole() != Role.USER) { %>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/books/add">Add Book</a>
        <% } %>
        <% if (user.getRole() == Role.ADMIN) { %>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/admin/request">Request Permission</a>
        <% } %>
        <% if (user.getRole() == Role.SUPER_ADMIN) { %>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/super/requests">Admin Requests</a>
        <% } %>
        <a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a>
    </aside>
    <main class="content">
        <div class="topbar">
            <div>
                <h1>Welcome, <%= user.getFullName() %></h1>
                <p class="muted">Role: <span class="badge"><%= user.getRole() %></span> | Context Path: <span class="badge secondary">${pageContext.request.contextPath}</span></p>
            </div>
            <div class="user">Signed in as <%= user.getUsername() %></div>
        </div>

        <div class="card-grid">
            <div class="card">
                <h3>Search the catalog</h3>
                <p>Look up books by title, author, or ISBN.</p>
                <a class="btn" href="${pageContext.request.contextPath}/app/search">Search Books</a>
            </div>
            <% if (user.getRole() != Role.USER) { %>
            <div class="card">
                <h3>Add new inventory</h3>
                <p>Create new book entries and manage stock.</p>
                <a class="btn" href="${pageContext.request.contextPath}/app/books/add">Add Book</a>
            </div>
            <% } %>
            <% if (user.getRole() == Role.ADMIN) { %>
            <div class="card">
                <h3>Request new privilege</h3>
                <p>Ask Super Admin for extended actions.</p>
                <a class="btn ghost" href="${pageContext.request.contextPath}/app/admin/request">Request Permission</a>
            </div>
            <% } %>
            <% if (user.getRole() == Role.SUPER_ADMIN) { %>
            <div class="card">
                <h3>Approve admin requests</h3>
                <p>Review and approve admin capability requests.</p>
                <a class="btn secondary" href="${pageContext.request.contextPath}/app/super/requests">Review Requests</a>
            </div>
            <% } %>
        </div>
        <% if (user.getRole() == Role.ADMIN) { %>
        <div class="card" style="margin-top:24px;">
            <h3>Admin permissions</h3>
            <p>Delete book permission: <strong><%= (Boolean.TRUE.equals(request.getAttribute("deleteAllowed"))) ? "Granted" : "Not granted" %></strong></p>
        </div>
        <% } %>
    </main>
</div>
</body>
</html>
