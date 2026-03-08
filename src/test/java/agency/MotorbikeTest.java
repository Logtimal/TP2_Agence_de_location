package agency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import util.TimeProvider;
import static org.assertj.core.api.Assertions.*;

class MotorbikeTest {

    private static final int YEAR = TimeProvider.currentYearValue();

    // --- Constructeur ---

    @Test
    void constructor_createsMotorbikeWithExpectedAttributes() {
        // when
        Motorbike m = new Motorbike("Yamaha", "R1", YEAR, 1000);

        // then
        assertThat(m.getBrand()).isEqualTo("Yamaha");
        assertThat(m.getModel()).isEqualTo("R1");
        assertThat(m.getProductionYear()).isEqualTo(YEAR);
        assertThat(m.getCylinderCapacity()).isEqualTo(1000);
    }

    @ParameterizedTest
    @ValueSource(ints = {1899, 1500, 0})
    void constructor_throwsIllegalArgument_whenYearBefore1900(int invalidYear) {
        // when / then
        assertThatThrownBy(() -> new Motorbike("Yamaha", "R1", invalidYear, 500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(String.valueOf(invalidYear));
    }

    @ParameterizedTest
    @ValueSource(ints = {49, 10, 0})
    void constructor_throwsIllegalArgument_whenCylinderCapacityBelow50(int invalidCc) {
        // when / then
        assertThatThrownBy(() -> new Motorbike("Yamaha", "R1", YEAR, invalidCc))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(String.valueOf(invalidCc));
    }

    @Test
    void constructor_accepts_cylinderCapacityOf50() {
        // when / then
        assertThatCode(() -> new Motorbike("Yamaha", "R1", YEAR, 50)).doesNotThrowAnyException();
    }

    // --- dailyRentalPrice ---

    @ParameterizedTest
    @CsvSource({"50, 12.5", "500, 125.0", "1000, 250.0"})
    void dailyRentalPrice_is025PerCc(int cc, double expectedPrice) {
        // given
        Motorbike m = new Motorbike("Yamaha", "R1", YEAR, cc);

        // when / then
        assertThat(m.dailyRentalPrice()).isEqualTo(expectedPrice);
    }

    // --- toString ---

    @Test
    void toString_containsExpectedFields() {
        // given
        Motorbike m = new Motorbike("Yamaha", "R1", YEAR, 500);

        // when
        String result = m.toString();

        // then
        assertThat(result).startsWith("Motorbike")
                .contains("Yamaha", "R1", String.valueOf(YEAR), "500cm³")
                .contains("€");
    }

    // --- equals / hashCode ---

    @Test
    void equals_returnsTrue_whenSameBrandModelYear() {
        // given
        Motorbike m1 = new Motorbike("Yamaha", "R1", YEAR, 1000);
        Motorbike m2 = new Motorbike("Yamaha", "R1", YEAR, 600);

        // then
        assertThat(m1).isEqualTo(m2);
    }

    @Test
    void equals_returnsTrue_whenSameReference() {
        // given
        Motorbike m = new Motorbike("Yamaha", "R1", YEAR, 1000);

        // then
        assertThat(m).isEqualTo(m);
    }

    @Test
    void equals_returnsFalse_whenNull() {
        assertThat(new Motorbike("Yamaha", "R1", YEAR, 1000)).isNotEqualTo(null);
    }

    @Test
    void equals_returnsFalse_whenDifferentBrand() {
        assertThat(new Motorbike("Yamaha", "R1", YEAR, 1000)).isNotEqualTo(new Motorbike("Honda", "R1", YEAR, 1000));
    }

    @Test
    void hashCode_isSame_forEqualMotorbikes() {
        // given
        Motorbike m1 = new Motorbike("Yamaha", "R1", YEAR, 1000);
        Motorbike m2 = new Motorbike("Yamaha", "R1", YEAR, 600);

        // then
        assertThat(m1.hashCode()).isEqualTo(m2.hashCode());
    }
}
