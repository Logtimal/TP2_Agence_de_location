package agency;

/**
 * Moto disponible à la location.
 * <p>Prix : 0,25 €/cm³ de cylindrée.</p>
 */
public class Motorbike extends AbstractVehicle {

    private final int cylinderCapacity;

    /**
     * @param brand            la marque
     * @param model            le modèle
     * @param productionYear   l'année de production
     * @param cylinderCapacity la cylindrée en cm³ (≥ 50)
     * @throws IllegalArgumentException si l'année ou la cylindrée est invalide
     */
    public Motorbike(String brand, String model, int productionYear, int cylinderCapacity) {
        super(brand, model, productionYear);
        if (cylinderCapacity < 50) {
            throw new IllegalArgumentException("Invalid cylinder capacity: " + cylinderCapacity);
        }
        this.cylinderCapacity = cylinderCapacity;
    }

    /** @return la cylindrée en cm³ */
    public int getCylinderCapacity() { return cylinderCapacity; }

    /** @return 0,25 € × cylindrée */
    @Override
    public double dailyRentalPrice() {
        return 0.25 * cylinderCapacity;
    }

    /** @return ex : {@code Motorbike Yamaha R1 2020 (1000cm³) : 250.0€} */
    @Override
    public String toString() {
        return "Motorbike " + brand + " " + model + " " + productionYear
                + " (" + cylinderCapacity + "cm³) : " + dailyRentalPrice() + "€";
    }
}
