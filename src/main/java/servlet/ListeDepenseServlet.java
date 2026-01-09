package servlet;

import java.io.IOException;

import dao.DepenseRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/liste")
public class ListeDepenseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setAttribute("depenses", DepenseRepository.getToutes());
        req.setAttribute("total", DepenseRepository.total());

        req.getRequestDispatcher("index.jsp").forward(req, res);
    }
}

