package agency;

import org.junit.jupiter.api.Test;
import util.TimeProvider;
import static org.assertj.core.api.Assertions.*;

class UnknownVehicleExceptionTest {

    private static final int YEAR = TimeProvider.currentYearValue();

    @Test
    void getMessage_containsVehicleToString() {
        // given
        Car car = new Car("Peugeot", "208", YEAR, 5);
        UnknownVehicleException ex = new UnknownVehicleException(car);

        // when / then
        assertThat(ex.getMessage()).contains(car.toString());
    }

    @Test
    void getVehicle_returnsTheVehicle() {
        // given
        Car car = new Car("Peugeot", "208", YEAR, 5);

        // when / then
        assertThat(new UnknownVehicleException(car).getVehicle()).isEqualTo(car);
    }

    @Test
    void isInstanceOf_RuntimeException() {
        // given
        Car car = new Car("Peugeot", "208", YEAR, 5);

        // when / then
        assertThat(new UnknownVehicleException(car)).isInstanceOf(RuntimeException.class);
    }
}
