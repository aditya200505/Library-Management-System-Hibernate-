<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Library Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Fraunces:wght@400;600;700&family=Space+Grotesk:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="form-card">
    <h2>Library Management System</h2>
    <p class="muted">Sign in to access your workspace.</p>
    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
    <div class="error"><%= error %></div>
    <%
        }
    %>
    <form method="post" action="${pageContext.request.contextPath}/login">
        <div class="form-field">
            <label for="username">Username</label>
            <input id="username" name="username" type="text" required>
        </div>
        <div class="form-field">
            <label for="password">Password</label>
            <input id="password" name="password" type="password" required>
        </div>
        <button class="btn" type="submit">Login</button>
    </form>
    <p class="muted" style="margin-top:16px;">
        Demo credentials:
        <br>superadmin / super123
        <br>admin / admin123
        <br>user / user123
    </p>
</div>
</body>
</html>
