package servlet;

import java.io.IOException;
import java.util.List;

import dao.DepenseRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modele.depense;

@WebServlet("/filtrer")
public class FiltrerDepenseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String cat = req.getParameter("categorie");

        List<depense> liste = DepenseRepository.filtrer(cat);
        req.setAttribute("depenses", liste);
        req.setAttribute("total", DepenseRepository.total(liste));
        req.setAttribute("categorie", cat);


        req.getRequestDispatcher("index.jsp").forward(req, res);
    }
}

