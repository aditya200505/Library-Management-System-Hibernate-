<%@ page import="java.util.List" %>
<%@ page import="org.example.entity.AdminRequest" %>
<%@ page import="org.example.entity.RequestStatus" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Requests</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Fraunces:wght@400;600;700&family=Space+Grotesk:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="page">
    <aside class="sidebar">
        <div class="logo">Library Desk</div>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/dashboard">Dashboard</a>
        <a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a>
    </aside>
    <main class="content">
        <div class="hero">
            <div>
                <h1>Admin requests</h1>
                <p>Approve or reject admin capability requests.</p>
            </div>
        </div>
        <%
            List<AdminRequest> requests = (List<AdminRequest>) request.getAttribute("requests");
        %>
        <table class="table">
            <thead>
            <tr>
                <th>Admin</th>
                <th>Action</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
            </thead>
            <tbody>
            <% if (requests != null && !requests.isEmpty()) { %>
                <% for (AdminRequest reqItem : requests) { %>
                <tr>
                    <td><%= reqItem.getAdmin().getUsername() %></td>
                    <td><%= reqItem.getAction() %></td>
                    <td><span class="badge"><%= reqItem.getStatus() %></span></td>
                    <td>
                        <% if (reqItem.getStatus() == RequestStatus.PENDING) { %>
                        <form method="post" action="${pageContext.request.contextPath}/app/super/requests" style="display:inline;">
                            <input type="hidden" name="requestId" value="<%= reqItem.getId() %>">
                            <input type="hidden" name="action" value="approve">
                            <button class="btn" type="submit">Approve</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/app/super/requests" style="display:inline;">
                            <input type="hidden" name="requestId" value="<%= reqItem.getId() %>">
                            <input type="hidden" name="action" value="reject">
                            <button class="btn ghost" type="submit">Reject</button>
                        </form>
                        <% } else { %>
                        -
                        <% } %>
                    </td>
                </tr>
                <% } %>
            <% } else { %>
                <tr>
                    <td colspan="4">No pending requests.</td>
                </tr>
            <% } %>
            </tbody>
        </table>
    </main>
</div>
</body>
</html>
