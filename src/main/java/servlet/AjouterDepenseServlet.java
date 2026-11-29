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

        req.setCharacterEncoding("UTF-8");
        String description = req.getParameter("description");
        double montant;
        try {
            montant = Double.parseDouble(req.getParameter("montant"));
        } catch (NumberFormatException | NullPointerException e) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Montant invalide");
            return;
        }
        if (description == null || description.isBlank() || montant <= 0) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Description et montant positif obligatoires");
            return;
        }
        DepenseRepository.ajouter(
            req.getParameter("date"),
            description.trim(),
            montant,
            req.getParameter("categorie")
        );

        res.sendRedirect("liste");
    }
}



