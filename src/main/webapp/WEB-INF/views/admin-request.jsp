<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Request Permission</title>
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
                <h1>Request admin permission</h1>
                <p>Send a request to the Super Admin.</p>
            </div>
        </div>
        <div class="card" style="margin-top:20px; max-width:520px;">
            <form method="post" action="${pageContext.request.contextPath}/app/admin/request">
                <div class="form-field">
                    <label for="action">Permission</label>
                    <select id="action" name="action">
                        <option value="DELETE_BOOK">Delete books</option>
                    </select>
                </div>
                <button class="btn" type="submit">Submit Request</button>
            </form>
        </div>
    </main>
</div>
</body>
</html>
