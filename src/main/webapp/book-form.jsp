<%--
  Created by IntelliJ IDEA.
  User: GIAP
  Date: 15/08/2025
  Time: 9:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Book Form</title>
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card">
                <div class="card-header">
                    <h3 class="text-center">
                        <c:if test="${book != null}">
                            Edit Book
                        </c:if>
                        <c:if test="${book == null}">
                            Add New Book
                        </c:if>
                    </h3>
                </div>
                <div class="card-body">
                    <form action="<c:if test='${book != null}'>update-book</c:if><c:if test='${book == null}'>insert-book</c:if>" method="post">
                        <c:if test="${book != null}">
                            <input type="hidden" name="id" value="<c:out value='${book.id}' />" />
                        </c:if>

                        <div class="form-group">
                            <label>Title:</label>
                            <input type="text" class="form-control" name="title"
                                   value="<c:out value='${book.title}' />" required>
                        </div>

                        <div class="form-group">
                            <label>Author:</label>
                            <input type="text" class="form-control" name="author"
                                   value="<c:out value='${book.author}' />" required>
                        </div>

                        <div class="form-group">
                            <label>Category:</label>
                            <input type="text" class="form-control" name="category"
                                   value="<c:out value='${book.category}' />" required>
                        </div>

                        <div class="form-group">
                            <label>Price:</label>
                            <input type="number" step="0.01" class="form-control" name="price"
                                   value="<c:out value='${book.price}' />" required>
                        </div>

                        <div class="text-center">
                            <button type="submit" class="btn btn-success">Save</button>
                            <a href="list-books" class="btn btn-secondary">Cancel</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>

