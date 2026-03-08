package agency;

/**
 * Exception levée quand on tente de manipuler un véhicule absent de l'agence.
 */
public class UnknownVehicleException extends RuntimeException {

    private final transient Vehicle vehicle;

    /**
     * @param vehicle le véhicule introuvable dans l'agence
     */
    public UnknownVehicleException(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /** @return le véhicule concerné */
    public Vehicle getVehicle() { return vehicle; }

    @Override
    public String getMessage() {
        return "The vehicle does not exist in the agency: " + vehicle.toString();
    }
}
