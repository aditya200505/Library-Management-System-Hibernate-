<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add Book</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
    <link href="https://fonts.googleapis.com/css2?family=Fraunces:wght@400;600;700&family=Space+Grotesk:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="page">
    <aside class="sidebar">
        <div class="logo">Library Desk</div>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/dashboard">Dashboard</a>
        <a class="nav-link" href="${pageContext.request.contextPath}/app/search">Search Books</a>
        <a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a>
    </aside>
    <main class="content">
        <div class="hero">
            <div>
                <h1>Add a new book</h1>
                <p>Provide the metadata and stock count.</p>
            </div>
        </div>
        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
        <div class="error"><%= error %></div>
        <%
            }
        %>
        <div class="card" style="margin-top:20px; max-width:620px;">
            <form method="post" action="${pageContext.request.contextPath}/app/books/add">
                <div class="form-field">
                    <label for="isbn">ISBN</label>
                    <input id="isbn" name="isbn" type="text" required>
                </div>
                <div class="form-field">
                    <label for="title">Title</label>
                    <input id="title" name="title" type="text" required>
                </div>
                <div class="form-field">
                    <label for="author">Author</label>
                    <input id="author" name="author" type="text" required>
                </div>
                <div class="form-field">
                    <label for="year">Published Year</label>
                    <input id="year" name="year" type="number" min="1500" max="2100">
                </div>
                <div class="form-field">
                    <label for="copies">Copies</label>
                    <input id="copies" name="copies" type="number" min="1" value="1">
                </div>
                <button class="btn" type="submit">Save Book</button>
            </form>
        </div>
    </main>
</div>
</body>
</html>
