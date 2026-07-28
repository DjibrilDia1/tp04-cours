package com.supdeco.tp04.service;

import com.supdeco.tp04.dao.CoursDAO;
import com.supdeco.tp04.modele.Cours;

import java.util.List;

public class CoursService {

    private CoursDAO dao = new CoursDAO();

    public List<Cours> listerTous() {
        return dao.findAll();
    }

    public Cours trouver(int id) {
        return dao.findById(id);
    }

    public boolean ajouter(Cours c) {
        if (!estValide(c)) {
            return false;
        }
        dao.save(c);
        return true;
    }

    public boolean modifier(Cours c) {
        if (!estValide(c)) {
            return false;
        }
        dao.update(c);
        return true;
    }

    public void supprimer(int id) {
        dao.deleteById(id);
    }

    private boolean estValide(Cours c) {
        return c.getCode() != null && !c.getCode().isEmpty()
                && c.getIntitule() != null && !c.getIntitule().isEmpty()
                && c.getEnseignant() != null && !c.getEnseignant().isEmpty()
                && c.getCredits() > 0;
    }
}