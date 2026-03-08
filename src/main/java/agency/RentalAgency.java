package agency;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * Agence de location de véhicules.
 * <p>Gère le parc de véhicules et les locations par les clients.</p>
 */
public class RentalAgency {

    private final List<Vehicle> vehicles;
    private final Map<Client, Vehicle> rentedVehicles;

    /** Construit une agence sans véhicules. */
    public RentalAgency() {
        this.vehicles = new ArrayList<>();
        this.rentedVehicles = new HashMap<>();
    }

    /**
     * Construit une agence avec une liste initiale de véhicules.
     *
     * @param vehicles la liste de véhicules initiale
     */
    public RentalAgency(List<Vehicle> vehicles) {
        this.vehicles = new ArrayList<>(vehicles);
        this.rentedVehicles = new HashMap<>();
    }

    /**
     * Ajoute un véhicule si absent.
     *
     * @param vehicle le véhicule à ajouter
     * @return {@code true} si ajouté, {@code false} s'il était déjà présent
     */
    public boolean add(Vehicle vehicle) {
        if (vehicles.contains(vehicle)) return false;
        vehicles.add(vehicle);
        return true;
    }

    /**
     * Retire un véhicule de l'agence.
     *
     * @param vehicle le véhicule à retirer
     * @throws UnknownVehicleException si le véhicule est absent
     */
    public void remove(Vehicle vehicle) {
        if (!vehicles.contains(vehicle)) throw new UnknownVehicleException(vehicle);
        vehicles.remove(vehicle);
    }

    /**
     * @param vehicle le véhicule à tester
     * @return {@code true} si le véhicule est dans l'agence
     */
    public boolean contains(Vehicle vehicle) {
        return vehicles.contains(vehicle);
    }

    /** @return la liste des véhicules de l'agence */
    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    /**
     * Sélectionne les véhicules satisfaisant le critère.
     *
     * @param criterion le prédicat de sélection
     * @return la liste des véhicules correspondants
     */
    public List<Vehicle> select(Predicate<Vehicle> criterion) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (criterion.test(v)) result.add(v);
        }
        return result;
    }

    /**
     * Affiche sur la sortie standard les véhicules satisfaisant le critère.
     *
     * @param criterion le prédicat de sélection
     */
    public void printSelectedVehicles(Predicate<Vehicle> criterion) {
        for (Vehicle v : select(criterion)) {
            System.out.println(v);
        }
    }

    /**
     * Loue un véhicule à un client.
     *
     * @param client  le client
     * @param vehicle le véhicule à louer
     * @return le prix journalier
     * @throws UnknownVehicleException si le véhicule n'est pas dans l'agence
     * @throws IllegalStateException   si le véhicule est déjà loué ou le client loue déjà
     */
    public double rentVehicle(Client client, Vehicle vehicle) {
        if (!contains(vehicle)) throw new UnknownVehicleException(vehicle);
        if (vehicleIsRented(vehicle)) throw new IllegalStateException("Vehicle already rented: " + vehicle);
        if (aVehicleIsRentedBy(client)) throw new IllegalStateException("Client already renting: " + client);
        rentedVehicles.put(client, vehicle);
        return vehicle.dailyRentalPrice();
    }

    /**
     * @param client le client
     * @return {@code true} si le client loue actuellement un véhicule
     */
    public boolean aVehicleIsRentedBy(Client client) {
        return rentedVehicles.containsKey(client);
    }

    /**
     * @param v le véhicule
     * @return {@code true} si le véhicule est actuellement loué
     */
    public boolean vehicleIsRented(Vehicle v) {
        return rentedVehicles.containsValue(v);
    }

    /**
     * Enregistre le retour du véhicule. Sans effet si le client ne louait rien.
     *
     * @param client le client rendant son véhicule
     */
    public void returnVehicle(Client client) {
        rentedVehicles.remove(client);
    }

    /** @return la collection des véhicules actuellement loués */
    public Collection<Vehicle> allRentedVehicles() {
        return rentedVehicles.values();
    }
}
