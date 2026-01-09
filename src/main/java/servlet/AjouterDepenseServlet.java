package servlet;

import java.io.IOException;

import dao.DepenseRepository;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ajouter")
public class AjouterDepenseServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        DepenseRepository.ajouter(
            req.getParameter("date"),
            req.getParameter("description"),
            Double.parseDouble(req.getParameter("montant")),
            req.getParameter("categorie")
        );

        res.sendRedirect("liste");
    }
}



