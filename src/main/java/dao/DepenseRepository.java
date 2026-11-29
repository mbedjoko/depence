package dao;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import modele.depense;
import java.util.ArrayList;
import java.util.List;

public class DepenseRepository {

    private static final List<depense> depenses = new CopyOnWriteArrayList<>();
    private static final AtomicInteger compteur = new AtomicInteger(1);

    public static void ajouter(String date, String desc, double montant, String categorie) {
        depenses.add(new depense(compteur.getAndIncrement(), date, desc, montant, categorie));
    }

    public static List<depense> getToutes() {
        return depenses;
    }

    public static void supprimer(int id) {
        depenses.removeIf(d -> d.getId() == id);
    }

    public static List<depense> filtrer(String categorie) {
        List<depense> res = new ArrayList<>();
        if (categorie == null || categorie.isBlank()) {
            return new ArrayList<>(depenses);
        }
        for (depense d : depenses) {
            if (categorie.equalsIgnoreCase(d.getCategorie())) {
                res.add(d);
            }
        }
        return res;
    }

    public static double total() {
        double somme = 0;
        for (depense d : depenses) {
            somme += d.getMontant();
        }
        return somme;
    }
    public static double total(List<depense> liste) {
        double somme = 0;
        for (depense d : liste) {
            somme += d.getMontant();
        }
        return somme;
    }

}
