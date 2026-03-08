package agency;

/**
 * Représente un véhicule disponible à la location.
 */
public interface Vehicle {
    /** @return la marque */
    String getBrand();
    /** @return le modèle */
    String getModel();
    /** @return l'année de production */
    int getProductionYear();
    /** @return le prix journalier en euros */
    double dailyRentalPrice();
    /** @return la représentation textuelle du véhicule */
    String toString();
}
