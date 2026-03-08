package agency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.assertj.core.api.Assertions.*;

class ClientTest {

    // --- Constructeur / getters ---

    @Test
    void constructor_createsClientWithExpectedAttributes() {
        // when
        Client c = new Client("Alice", "Dupont", 1990);

        // then
        assertThat(c.getFirstName()).isEqualTo("Alice");
        assertThat(c.getLastName()).isEqualTo("Dupont");
        assertThat(c.getBirthYear()).isEqualTo(1990);
    }

    // --- toString ---

    @Test
    void toString_returnsExpectedFormat() {
        // given
        Client c = new Client("Alice", "Dupont", 1990);

        // when / then
        assertThat(c.toString()).isEqualTo("Alice Dupont (1990)");
    }

    // --- equals ---

    @Test
    void equals_returnsTrue_whenSameAttributes() {
        // given
        Client c1 = new Client("Alice", "Dupont", 1990);
        Client c2 = new Client("Alice", "Dupont", 1990);

        // then
        assertThat(c1).isEqualTo(c2);
    }

    @Test
    void equals_returnsTrue_whenSameReference() {
        // given
        Client c = new Client("Alice", "Dupont", 1990);

        // then
        assertThat(c).isEqualTo(c);
    }

    @Test
    void equals_returnsFalse_whenNull() {
        assertThat(new Client("Alice", "Dupont", 1990)).isNotEqualTo(null);
    }

    @ParameterizedTest
    @CsvSource({
        "Bob,   Dupont, 1990",
        "Alice, Martin, 1990",
        "Alice, Dupont, 1985"
    })
    void equals_returnsFalse_whenAnyAttributeDiffers(String firstName, String lastName, int birthYear) {
        // given
        Client base = new Client("Alice", "Dupont", 1990);
        Client other = new Client(firstName.trim(), lastName.trim(), birthYear);

        // then
        assertThat(base).isNotEqualTo(other);
    }

    // --- hashCode ---

    @Test
    void hashCode_isSame_forEqualClients() {
        // given
        Client c1 = new Client("Alice", "Dupont", 1990);
        Client c2 = new Client("Alice", "Dupont", 1990);

        // then
        assertThat(c1.hashCode()).isEqualTo(c2.hashCode());
    }
}

