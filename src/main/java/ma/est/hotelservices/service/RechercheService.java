
package ma.est.hotelservices.service;

import java.util.ArrayList;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;

/** Recherche les chambres qui satisfont une demande. */
public class RechercheService {

    /**
     * Recherche les chambres disponibles pour une demande donnée.
     *
     * @param chambres la liste des chambres à examiner
     * @param demande la demande de séjour
     * @param reservations les réservations existantes
     * @param disponibiliteService le service de disponibilité
     * @return la liste des chambres disponibles
     */
    public List<Chambre> rechercher(List<Chambre> chambres, Demande demande,
                                    List<Reservation> reservations,
                                    DisponibiliteService disponibiliteService) {
        List<Chambre> resultat = new ArrayList<>();

        if (chambres == null || disponibiliteService == null) {
            return resultat;
        }

        if (!datesValides(demande)) {
            return resultat;
        }

        for (Chambre chambre : chambres) {
            ajouterSiDisponible(resultat, chambre, demande, reservations,
                    disponibiliteService);
        }

        return resultat;
    }

    /**
     * Vérifie si la demande possède des dates valides.
     *
     * @param demande la demande à vérifier
     * @return true si les dates sont valides
     */
    private boolean datesValides(Demande demande) {
        return demande != null && demande.datesValides();
    }

    /**
     * Ajoute une chambre au résultat si elle est disponible.
     *
     * @param resultat la liste des chambres retenues
     * @param chambre la chambre à vérifier
     * @param demande la demande de séjour
     * @param reservations les réservations existantes
     * @param disponibiliteService le service de disponibilité
     */
    private void ajouterSiDisponible(List<Chambre> resultat, Chambre chambre,
                                     Demande demande,
                                     List<Reservation> reservations,
                                     DisponibiliteService disponibiliteService) {
        if (disponibiliteService.disponible(chambre, demande, reservations)) {
            resultat.add(chambre);
        }
    }

    /**
     * Convertit un texte en nombre entier.
     *
     * @param texte le texte à convertir
     * @return le nombre converti, ou 0 si la conversion échoue
     */
    public int convertirCapacite(String texte) {
        try {
            return Integer.parseInt(texte);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
