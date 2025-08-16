package com.bookstore.view;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bookstore.controller.BookDAO;
import com.bookstore.model.Book;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet({"/", "/list-books", "/new-book", "/insert-book", "/edit-book", "/update-book", "/delete-book"})
public class BookServlet extends HttpServlet{
    private static final long serialVersionUID = 1L;
    private BookDAO bookDAO;

    public void init() {
        bookDAO = new BookDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();

        try {
            switch (action) {
                case "/list-books":
                    listBooks(request, response);
                    break;
                case "/new-book":
                    showNewBookForm(request, response);
                    break;
                case "/edit-book":
                    showEditBookForm(request, response);
                    break;
                case "/":
                default:
                    showHome(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getServletPath();
        try {
            switch (action) {
                case "/insert-book":
                    addBook(request, response);
                    break;
                case "/update-book":
                    editBook(request, response);
                    break;
                case "/delete-book":
                    deleteBook(request, response);
                    break;
                default:
                    response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                            "Method not allowed for this action: " + action);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        List<Book> books = bookDAO.getAllBooks();
        request.setAttribute("books", books);
        RequestDispatcher dispatcher = request.getRequestDispatcher("book-list.jsp");
        dispatcher.forward(request, response);
    }

    private void showNewBookForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("book-form.jsp");
        dispatcher.forward(request, response);
    }

    private void showEditBookForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        String bookId = request.getParameter("id");
        Book existingBook = bookDAO.getBookById(bookId);
        request.setAttribute("book", existingBook);
        RequestDispatcher dispatcher = request.getRequestDispatcher("book-form.jsp");
        dispatcher.forward(request, response);
    }

    private void addBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));

        Book newBook = new Book(title, author, category, price);
        bookDAO.insertBook(newBook);
        response.sendRedirect("list-books");
    }

    private void editBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        String bookId = request.getParameter("id");
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));

        Book book = new Book(bookId, title, author, category, price);
        bookDAO.updateBook(book);
        response.sendRedirect("list-books");
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, SQLException {
        String bookId = request.getParameter("id");
        bookDAO.deleteBook(bookId);
        response.sendRedirect("list-books");
    }

    private void showHome(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("index.jsp");
        dispatcher.forward(request, response);
    }
}
