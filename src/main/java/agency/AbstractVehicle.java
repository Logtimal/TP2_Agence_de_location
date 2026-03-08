package agency;

import util.TimeProvider;

/**
 * Classe abstraite factorisant les attributs et comportements communs à {@link Car} et {@link Motorbike}.
 */
public abstract class AbstractVehicle implements Vehicle {

    protected final String brand;
    protected final String model;
    protected final int productionYear;

    /**
     * @param brand          la marque
     * @param model          le modèle
     * @param productionYear l'année de production (1900 ≤ année ≤ année courante)
     * @throws IllegalArgumentException si l'année est invalide
     */
    protected AbstractVehicle(String brand, String model, int productionYear) {
        int currentYear = TimeProvider.currentYearValue();
        if (productionYear < 1900 || productionYear > currentYear) {
            throw new IllegalArgumentException("Invalid production year: " + productionYear);
        }
        this.brand = brand;
        this.model = model;
        this.productionYear = productionYear;
    }

    @Override
    public String getBrand() { return brand; }

    @Override
    public String getModel() { return model; }

    @Override
    public int getProductionYear() { return productionYear; }

    /**
     * Deux véhicules sont égaux s'ils sont de la même classe et ont la même marque, modèle et année.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AbstractVehicle other = (AbstractVehicle) o;
        return productionYear == other.productionYear
                && brand.equals(other.brand)
                && model.equals(other.model);
    }

    @Override
    public int hashCode() {
        int result = brand.hashCode();
        result = 31 * result + model.hashCode();
        result = 31 * result + productionYear;
        return result;
    }
}
