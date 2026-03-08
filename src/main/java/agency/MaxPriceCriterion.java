package agency;

import java.util.function.Predicate;

/**
 * Critère de sélection des véhicules dont le prix journalier est inférieur ou égal à un maximum.
 */
public class MaxPriceCriterion implements Predicate<Vehicle> {

    private final double maxPrice;

    /**
     * @param maxPrice le prix journalier maximum (inclus)
     */
    public MaxPriceCriterion(double maxPrice) {
        this.maxPrice = maxPrice;
    }

    /** @return {@code true} si le prix est dans la limite */
    @Override
    public boolean test(Vehicle vehicle) {
        return vehicle.dailyRentalPrice() <= maxPrice;
    }
}
