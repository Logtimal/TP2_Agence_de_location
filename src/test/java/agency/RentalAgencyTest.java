package agency;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.TimeProvider;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class RentalAgencyTest {

    private static final int YEAR = TimeProvider.currentYearValue();

    private Car car1;
    private Car car2;
    private Motorbike moto1;
    private RentalAgency agency;
    private Client client1;
    private Client client2;

    @BeforeEach
    void setUp() {
        car1   = new Car("Peugeot", "208", YEAR, 5);
        car2   = new Car("Renault", "Clio", YEAR - 6, 5);
        moto1  = new Motorbike("Yamaha", "R1", YEAR, 1000);
        agency = new RentalAgency();
        client1 = new Client("Alice", "Dupont", 1990);
        client2 = new Client("Bob",   "Martin", 1985);
    }

    // --- Gestion du parc ---

    @Test
    void add_returnsTrue_whenVehicleIsNew() {
        // when
        boolean result = agency.add(car1);

        // then
        assertThat(result).isTrue();
        assertThat(agency.contains(car1)).isTrue();
    }

    @Test
    void add_returnsFalse_whenVehicleAlreadyPresent() {
        // given
        agency.add(car1);

        // when / then
        assertThat(agency.add(car1)).isFalse();
    }

    @Test
    void remove_removesVehicle_whenPresent() {
        // given
        agency.add(car1);

        // when
        agency.remove(car1);

        // then
        assertThat(agency.contains(car1)).isFalse();
    }

    @Test
    void remove_throws_whenVehicleUnknown() {
        // when / then
        assertThatThrownBy(() -> agency.remove(car1))
                .isInstanceOf(UnknownVehicleException.class);
    }

    @Test
    void constructor_withList_initializesFleet() {
        // given / when
        RentalAgency a = new RentalAgency(List.of(car1, car2));

        // then
        assertThat(a.contains(car1)).isTrue();
        assertThat(a.contains(car2)).isTrue();
    }

    @Test
    void getVehicles_returnsAllVehicles() {
        // given
        agency.add(car1);
        agency.add(car2);

        // when / then
        assertThat(agency.getVehicles()).containsExactly(car1, car2);
    }

    // --- Sélection ---

    @Test
    void select_byBrand_returnsMatchingVehicles() {
        // given
        agency.add(car1); agency.add(car2); agency.add(moto1);

        // when
        List<Vehicle> result = agency.select(new BrandCriterion("Peugeot"));

        // then
        assertThat(result).containsExactly(car1);
    }

    @Test
    void select_byMaxPrice_returnsVehiclesUnderOrAtLimit() {
        // given — car1: 200€, car2: 100€, moto1: 250€
        agency.add(car1); agency.add(car2); agency.add(moto1);

        // when
        List<Vehicle> result = agency.select(new MaxPriceCriterion(200.0));

        // then
        assertThat(result).contains(car1, car2).doesNotContain(moto1);
    }

    @Test
    void select_returnsEmpty_whenNoMatch() {
        // given
        agency.add(car1);

        // when
        List<Vehicle> result = agency.select(new BrandCriterion("BMW"));

        // then
        assertThat(result).isEmpty();
    }

    @Test
    void printSelectedVehicles_doesNotThrow() {
        // given
        agency.add(car1);

        // when / then
        assertThatCode(() -> agency.printSelectedVehicles(new BrandCriterion("Peugeot")))
                .doesNotThrowAnyException();
    }

    // --- Location ---

    @Test
    void rentVehicle_returnsPrice_andMarksVehicleRented() {
        // given
        agency.add(car1);

        // when
        double price = agency.rentVehicle(client1, car1);

        // then
        assertThat(price).isEqualTo(car1.dailyRentalPrice());
        assertThat(agency.vehicleIsRented(car1)).isTrue();
        assertThat(agency.aVehicleIsRentedBy(client1)).isTrue();
    }

    @Test
    void rentVehicle_throws_whenVehicleUnknown() {
        // when / then
        assertThatThrownBy(() -> agency.rentVehicle(client1, car1))
                .isInstanceOf(UnknownVehicleException.class);
    }

    @Test
    void rentVehicle_throws_whenVehicleAlreadyRented() {
        // given
        agency.add(car1);
        agency.rentVehicle(client1, car1);

        // when / then
        assertThatThrownBy(() -> agency.rentVehicle(client2, car1))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void rentVehicle_throws_whenClientAlreadyRenting() {
        // given
        agency.add(car1); agency.add(moto1);
        agency.rentVehicle(client1, car1);

        // when / then
        assertThatThrownBy(() -> agency.rentVehicle(client1, moto1))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void returnVehicle_freesVehicle() {
        // given
        agency.add(car1);
        agency.rentVehicle(client1, car1);

        // when
        agency.returnVehicle(client1);

        // then
        assertThat(agency.vehicleIsRented(car1)).isFalse();
        assertThat(agency.aVehicleIsRentedBy(client1)).isFalse();
    }

    @Test
    void returnVehicle_doesNothing_whenClientNotRenting() {
        // when / then
        assertThatCode(() -> agency.returnVehicle(client1)).doesNotThrowAnyException();
    }

    @Test
    void allRentedVehicles_returnsOnlyRentedVehicles() {
        // given
        agency.add(car1); agency.add(moto1);
        agency.rentVehicle(client1, car1);

        // when / then
        assertThat(agency.allRentedVehicles()).contains(car1).doesNotContain(moto1);
    }

    @Test
    void vehicleIsRented_returnsFalse_whenNotRented() {
        // given
        agency.add(car1);

        // when / then
        assertThat(agency.vehicleIsRented(car1)).isFalse();
    }

    @Test
    void aVehicleIsRentedBy_returnsFalse_whenClientNotRenting() {
        // when / then
        assertThat(agency.aVehicleIsRentedBy(client1)).isFalse();
    }
}
