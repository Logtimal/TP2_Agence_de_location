package agency;

import java.util.function.Predicate;

/**
 * Critère de sélection des véhicules par marque.
 */
public class BrandCriterion implements Predicate<Vehicle> {

    private final String brand;

    /**
     * @param brand la marque à filtrer
     */
    public BrandCriterion(String brand) {
        this.brand = brand;
    }

    /** @return {@code true} si la marque du véhicule correspond */
    @Override
    public boolean test(Vehicle vehicle) {
        return vehicle.getBrand().equals(brand);
    }
}
