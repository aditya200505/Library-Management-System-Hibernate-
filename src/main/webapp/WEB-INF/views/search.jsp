<%@ page import="java.util.List" %>
<%@ page import="org.example.entity.Book" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Search Books</title>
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
                <h1>Find a book</h1>
                <p>Search by title, author, or ISBN.</p>
            </div>
        </div>
        <div class="card" style="margin-top:20px;">
            <form method="get" action="${pageContext.request.contextPath}/app/search">
                <div class="form-field">
                    <label for="q">Search query</label>
                    <input id="q" name="q" type="text" value="${requestScope.query}">
                </div>
                <button class="btn" type="submit">Search</button>
            </form>
        </div>

        <%
            List<Book> books = (List<Book>) request.getAttribute("books");
        %>
        <table class="table">
            <thead>
            <tr>
                <th>Title</th>
                <th>Author</th>
                <th>ISBN</th>
                <th>Year</th>
                <th>Copies</th>
            </tr>
            </thead>
            <tbody>
            <% if (books != null && !books.isEmpty()) { %>
                <% for (Book book : books) { %>
                <tr>
                    <td><%= book.getTitle() %></td>
                    <td><%= book.getAuthor() %></td>
                    <td><%= book.getIsbn() %></td>
                    <td><%= book.getPublishedYear() == null ? "-" : book.getPublishedYear() %></td>
                    <td><%= book.getCopies() %></td>
                </tr>
                <% } %>
            <% } else { %>
                <tr>
                    <td colspan="5">No books found.</td>
                </tr>
            <% } %>
            </tbody>
        </table>
    </main>
</div>
</body>
</html>
