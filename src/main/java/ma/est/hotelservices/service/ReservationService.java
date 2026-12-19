
package ma.est.hotelservices.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;
import ma.est.hotelservices.modele.StatutReservation;

/** Gère les réservations dans une liste locale et isolée. */
public class ReservationService {

    private final List<Reservation> reservations = new ArrayList<>();
    private final DisponibiliteService disponibiliteService;
    private final NotificationService notificationService;
    private int prochainNumero = 1;

    /**
     * Construit le service de réservation avec ses dépendances.
     *
     * @param disponibiliteService le service de vérification de disponibilité
     * @param notificationService le service de gestion des notifications
     */
    public ReservationService(DisponibiliteService disponibiliteService,
                              NotificationService notificationService) {
        this.disponibiliteService = disponibiliteService;
        this.notificationService = notificationService;
    }

    /**
     * Crée une réservation si la chambre est disponible.
     *
     * @param chambre la chambre demandée
     * @param demande les dates et le nombre de personnes
     * @param idClient l'identifiant du client
     * @return la réservation créée, ou null si elle est impossible
     */
    public Reservation reserver(Chambre chambre, Demande demande, String idClient) {
        if (idClient == null || idClient.isBlank()) {
            throw new IllegalArgumentException("Le client générique est obligatoire.");
        }
        if (!disponibiliteService.disponible(chambre, demande, reservations)) {
            return null;
        }

        String id = String.format("R%02d", prochainNumero);
        prochainNumero++;
        Reservation reservation = new Reservation(id, idClient, chambre.getNumero(),
                demande.getArrivee(), demande.getDepart());
        reservations.add(reservation);
        notificationService.simuler(idClient, "Réservation confirmée : " + id);
        return reservation;
    }

    /**
     * Consulte une réservation après vérification des droits d'accès.
     *
     * @param idReservation l'identifiant de la réservation
     * @param idActeur l'identifiant de l'acteur
     * @param reception indique si l'acteur est un membre de la réception
     * @return la réservation trouvée, ou null si elle est inaccessible
     */
    public Reservation consulter(String idReservation, String idActeur,
                                 boolean reception) {
        Reservation reservation = trouver(idReservation);
        if (reservation == null) {
            return null;
        }
        if (!reception && !reservation.appartientA(idActeur)) {
            return null;
        }
        return reservation;
    }

    /**
     * Annule une réservation après vérification des droits d'accès.
     *
     * @param idReservation l'identifiant de la réservation
     * @param idActeur l'identifiant de l'acteur
     * @param reception indique si l'acteur est un membre de la réception
     * @return true si l'annulation a réussi, false sinon
     */
    public boolean annuler(String idReservation, String idActeur, boolean reception) {
        Reservation reservation = trouver(idReservation);
        if (reservation == null) {
            return false;
        }
        if (!reception && !reservation.appartientA(idActeur)) {
            return false;
        }
        if (reservation.getStatut() == StatutReservation.ANNULEE) {
            return false;
        }

        reservation.annuler();
        notificationService.simuler(idActeur, "Réservation annulée : " + idReservation);
        return true;
    }

    /**
     * Retourne la liste des réservations en lecture seule.
     *
     * @return la liste non modifiable des réservations
     */
    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }

    /**
     * Recherche une réservation par son identifiant.
     *
     * @param idReservation l'identifiant recherché
     * @return la réservation correspondante, ou null si elle est absente
     */
    private Reservation trouver(String idReservation) {
        if (reservations.isEmpty()) {
            return null;
        }
        for (Reservation reservation : reservations) {
            if (reservation.getId().equals(idReservation)) {
                return reservation;
            }
        }
        return null;
    }
}
