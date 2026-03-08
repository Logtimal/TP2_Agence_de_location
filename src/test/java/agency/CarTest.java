package agency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import util.TimeProvider;
import static org.assertj.core.api.Assertions.*;

class CarTest {

    private static final int YEAR = TimeProvider.currentYearValue();

    // --- Constructeur ---

    @Test
    void constructor_createsCarWithExpectedAttributes() {
        // when
        Car car = new Car("Peugeot", "208", YEAR, 5);

        // then
        assertThat(car.getBrand()).isEqualTo("Peugeot");
        assertThat(car.getModel()).isEqualTo("208");
        assertThat(car.getProductionYear()).isEqualTo(YEAR);
        assertThat(car.getNumberOfSeats()).isEqualTo(5);
    }

    @ParameterizedTest
    @ValueSource(ints = {1899, 1500, 0})
    void constructor_throwsIllegalArgument_whenYearBefore1900(int invalidYear) {
        // when / then
        assertThatThrownBy(() -> new Car("Peugeot", "208", invalidYear, 5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(String.valueOf(invalidYear));
    }

    @Test
    void constructor_throwsIllegalArgument_whenYearInFuture() {
        // given
        int futureYear = YEAR + 1;

        // when / then
        assertThatThrownBy(() -> new Car("Peugeot", "208", futureYear, 5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(String.valueOf(futureYear));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, -10})
    void constructor_throwsIllegalArgument_whenSeatsBelowOne(int invalidSeats) {
        // when / then
        assertThatThrownBy(() -> new Car("Peugeot", "208", YEAR, invalidSeats))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(String.valueOf(invalidSeats));
    }

    // --- isNew ---

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 5})
    void isNew_returnsTrue_whenCarIsAtMost5YearsOld(int ageInYears) {
        // given
        Car car = new Car("Peugeot", "208", YEAR - ageInYears, 5);

        // when / then
        assertThat(car.isNew()).isTrue();
    }

    @ParameterizedTest
    @ValueSource(ints = {6, 10, 20})
    void isNew_returnsFalse_whenCarIsMoreThan5YearsOld(int ageInYears) {
        // given
        Car car = new Car("Peugeot", "208", YEAR - ageInYears, 5);

        // when / then
        assertThat(car.isNew()).isFalse();
    }

    // --- dailyRentalPrice ---

    @ParameterizedTest
    @CsvSource({"5, 200.0", "1, 40.0", "3, 120.0"})
    void dailyRentalPrice_newCar_is40PerSeat(int seats, double expectedPrice) {
        // given
        Car car = new Car("Peugeot", "208", YEAR, seats);

        // when / then
        assertThat(car.dailyRentalPrice()).isEqualTo(expectedPrice);
    }

    @ParameterizedTest
    @CsvSource({"5, 100.0", "1, 20.0", "3, 60.0"})
    void dailyRentalPrice_oldCar_is20PerSeat(int seats, double expectedPrice) {
        // given
        Car car = new Car("Peugeot", "208", YEAR - 6, seats);

        // when / then
        assertThat(car.dailyRentalPrice()).isEqualTo(expectedPrice);
    }

    // --- toString ---

    @Test
    void toString_containsSeatsPlural_whenMultipleSeats() {
        // given
        Car car = new Car("Peugeot", "208", YEAR, 3);

        // when
        String result = car.toString();

        // then
        assertThat(result).startsWith("Car")
                .contains("Peugeot", "208", String.valueOf(YEAR), "3 seats")
                .contains("€");
    }

    @Test
    void toString_containsSeatSingular_whenOneSeat() {
        // given
        Car car = new Car("Peugeot", "208", YEAR, 1);

        // when
        String result = car.toString();

        // then
        assertThat(result).contains("1 seat").doesNotContain("1 seats");
    }

    // --- equals / hashCode ---

    @Test
    void equals_returnsTrue_whenSameBrandModelYear() {
        // given
        Car car1 = new Car("Peugeot", "208", YEAR, 5);
        Car car2 = new Car("Peugeot", "208", YEAR, 3);

        // then
        assertThat(car1).isEqualTo(car2);
    }

    @Test
    void equals_returnsTrue_whenSameReference() {
        // given
        Car car = new Car("Peugeot", "208", YEAR, 5);

        // then
        assertThat(car).isEqualTo(car);
    }

    @Test
    void equals_returnsFalse_whenNull() {
        assertThat(new Car("Peugeot", "208", YEAR, 5)).isNotEqualTo(null);
    }

    @Test
    void equals_returnsFalse_whenDifferentModel() {
        assertThat(new Car("Peugeot", "208", YEAR, 5)).isNotEqualTo(new Car("Peugeot", "308", YEAR, 5));
    }

    @Test
    void equals_returnsFalse_whenComparedToMotorbike() {
        assertThat(new Car("Yamaha", "R1", YEAR, 2)).isNotEqualTo(new Motorbike("Yamaha", "R1", YEAR, 1000));
    }

    @Test
    void hashCode_isSame_forEqualCars() {
        // given
        Car car1 = new Car("Peugeot", "208", YEAR, 5);
        Car car2 = new Car("Peugeot", "208", YEAR, 3);

        // then
        assertThat(car1.hashCode()).isEqualTo(car2.hashCode());
    }
}
