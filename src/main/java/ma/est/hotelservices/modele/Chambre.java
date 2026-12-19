
package ma.est.hotelservices.modele;

/** Une chambre identifiée par son numéro et sa capacité. */
public class Chambre {
    private final String numero;
    private final int capacite;

    /**
     * Crée une chambre avec un numéro et une capacité.
     *
     * @param numero le numéro de la chambre
     * @param capacite la capacité maximale de la chambre
     */
    public Chambre(String numero, int capacite) {
        this.numero = numero;
        this.capacite = capacite;
    }

    /**
     * Retourne le numéro de la chambre.
     *
     * @return le numéro de la chambre
     */
    public String getNumero() {
        return numero;
    }

    /**
     * Retourne la capacité de la chambre.
     *
     * @return la capacité de la chambre
     */
    public int getCapacite() {
        return capacite;
    }
}
