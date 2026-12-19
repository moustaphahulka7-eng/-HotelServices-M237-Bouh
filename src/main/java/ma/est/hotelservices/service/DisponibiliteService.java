package ma.est.hotelservices.service;

import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;

/** Vérifie si une chambre peut accepter une demande. */
public class DisponibiliteService {

    /**
     * Vérifie la disponibilité d'une chambre pour une demande donnée.
     *
     * @param chambre la chambre concernée
     * @param demande la demande de séjour
     * @param reservations la liste des réservations existantes
     * @return true si la chambre est disponible, false sinon
     */
    public boolean disponible(Chambre chambre, Demande demande,
                              List<Reservation> reservations) {
        if (!demandeValide(chambre, demande)) {
            return false;
        }
        return !aUnConflit(chambre, demande, reservations);
    }

    private boolean demandeValide(Chambre chambre, Demande demande) {
        return chambre != null
                && demande != null
                && demande.datesValides()
                && demande.getNombrePersonnes() > 0
                && demande.getNombrePersonnes() <= chambre.getCapacite();
    }

    private boolean aUnConflit(Chambre chambre, Demande demande,
                               List<Reservation> reservations) {
        if (reservations == null) {
            return false;
        }
        for (Reservation reservation : reservations) {
            if (reservation.estEnConflit(chambre, demande)) {
                return true;
            }
        }
        return false;
    }
}