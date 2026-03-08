package agency;

import util.TimeProvider;

/**
 * Voiture disponible à la location.
 * <p>Prix : 40 €/siège si ≤ 5 ans, 20 €/siège sinon.</p>
 */
public class Car extends AbstractVehicle {

    private final int numberOfSeats;

    /**
     * @param brand          la marque
     * @param model          le modèle
     * @param productionYear l'année de production
     * @param numberOfSeats  le nombre de sièges (≥ 1)
     * @throws IllegalArgumentException si l'année ou le nombre de sièges est invalide
     */
    public Car(String brand, String model, int productionYear, int numberOfSeats) {
        super(brand, model, productionYear);
        if (numberOfSeats < 1) {
            throw new IllegalArgumentException("Invalid number of seats: " + numberOfSeats);
        }
        this.numberOfSeats = numberOfSeats;
    }

    /** @return le nombre de sièges */
    public int getNumberOfSeats() { return numberOfSeats; }

    /** @return {@code true} si la voiture a 5 ans ou moins */
    public boolean isNew() {
        return (TimeProvider.currentYearValue() - productionYear) <= 5;
    }

    /** @return 40 €/siège si récente, 20 €/siège sinon */
    @Override
    public double dailyRentalPrice() {
        return isNew() ? 40.0 * numberOfSeats : 20.0 * numberOfSeats;
    }

    /** @return ex : {@code Car Peugeot 208 2020 (5 seats) : 200.0€} */
    @Override
    public String toString() {
        String seats = numberOfSeats > 1 ? numberOfSeats + " seats" : "1 seat";
        return "Car " + brand + " " + model + " " + productionYear
                + " (" + seats + ") : " + dailyRentalPrice() + "€";
    }
}
