package dao;

import modele.depense;
import java.util.ArrayList;
import java.util.List;

public class DepenseRepository {

    private static List<depense> depenses = new ArrayList<>();
    private static int compteur = 1;

    public static void ajouter(String date, String desc, double montant, String categorie) {
        depenses.add(new depense(compteur++, date, desc, montant, categorie));
    }

    public static List<depense> getToutes() {
        return depenses;
    }

    public static void supprimer(int id) {
        depenses.removeIf(d -> d.getId() == id);
    }

    public static List<depense> filtrer(String categorie) {
        List<depense> res = new ArrayList<>();
        for (depense d : depenses) {
            if (d.getCategorie().equalsIgnoreCase(categorie)) {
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
