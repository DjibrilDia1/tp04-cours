package com.supdeco.tp04.dao;

import com.supdeco.tp04.modele.Cours;

import java.util.ArrayList;
import java.util.List;

public class CoursDAO {

    private static List<Cours> bdd = new ArrayList<>();
    private static int compteur = 1;

    public List<Cours> findAll() {
        return new ArrayList<>(bdd);
    }

    public Cours findById(int id) {
        for (Cours c : bdd) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public void save(Cours c) {
        c.setId(compteur++);
        bdd.add(c);
    }

    public void update(Cours coursModifie) {
        Cours existant = findById(coursModifie.getId());
        if (existant != null) {
            existant.setCode(coursModifie.getCode());
            existant.setIntitule(coursModifie.getIntitule());
            existant.setCredits(coursModifie.getCredits());
            existant.setEnseignant(coursModifie.getEnseignant());
        }
    }

    public void deleteById(int id) {
        bdd.removeIf(c -> c.getId() == id);
    }
}