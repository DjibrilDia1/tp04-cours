package com.supdeco.tp04.controleur;

import com.supdeco.tp04.modele.Cours;
import com.supdeco.tp04.service.CoursService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/cours")
public class CoursControleur extends HttpServlet {

    private CoursService service;

    @Override
    public void init() {
        service = new CoursService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) {
            action = "liste";
        }

        switch (action) {
            case "nouveau":
                afficherFormulaire(req, resp, null);
                break;

            case "modifier":
                Cours coursAModifier = service.trouver(lireId(req));
                afficherFormulaire(req, resp, coursAModifier);
                break;

            case "supprimer":
                service.supprimer(lireId(req));
                resp.sendRedirect(req.getContextPath() + "/cours?action=liste");
                break;

            case "liste":
            default:
                listerCours(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String idParam = req.getParameter("id");
        String code = req.getParameter("code");
        String intitule = req.getParameter("intitule");
        String enseignant = req.getParameter("enseignant");
        int credits = lireCredits(req.getParameter("credits"));

        Cours cours = new Cours();
        cours.setCode(code);
        cours.setIntitule(intitule);
        cours.setCredits(credits);
        cours.setEnseignant(enseignant);

        boolean estModification = idParam != null && !idParam.isEmpty();
        boolean succes;

        if (estModification) {
            cours.setId(Integer.parseInt(idParam));
            succes = service.modifier(cours);
        } else {
            succes = service.ajouter(cours);
        }

        if (!succes) {
            afficherFormulaire(req, resp, cours);
            return;
        }

        resp.sendRedirect(req.getContextPath() + "/cours?action=liste");
    }

    private void listerCours(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Cours> liste = service.listerTous();
        req.setAttribute("listeCours", liste);
        req.getRequestDispatcher("/WEB-INF/vues/liste_cours.jsp").forward(req, resp);
    }

    private void afficherFormulaire(HttpServletRequest req, HttpServletResponse resp, Cours cours)
            throws ServletException, IOException {
        req.setAttribute("cours", cours);
        req.getRequestDispatcher("/WEB-INF/vues/formulaire_cours.jsp").forward(req, resp);
    }

    private int lireId(HttpServletRequest req) {
        try {
            return Integer.parseInt(req.getParameter("id"));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int lireCredits(String valeur) {
        try {
            return Integer.parseInt(valeur);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}