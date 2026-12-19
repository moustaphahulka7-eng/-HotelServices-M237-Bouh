
package ma.est.hotelservices.modele;

/** Une notification simulée, sans envoi vers un service externe. */
public class Notification {
    private final String destinataire;
    private final String message;

    /**
     * Crée une notification.
     *
     * @param destinataire destinataire de la notification
     * @param message contenu de la notification
     */
    public Notification(String destinataire, String message) {
        this.destinataire = destinataire;
        this.message = message;
    }

    /**
     * Retourne le destinataire.
     *
     * @return destinataire de la notification
     */
    public String getDestinataire() {
        return destinataire;
    }

    /**
     * Retourne le message.
     *
     * @return contenu de la notification
     */
    public String getMessage() {
        return message;
    }
}
