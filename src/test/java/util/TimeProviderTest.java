package util;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.assertj.core.api.Assertions.*;

class TimeProviderTest {

    @Test
    void currentYearValue_returnsCurrentYear() {
        // given
        int expected = LocalDate.now().getYear();

        // when
        int actual = TimeProvider.currentYearValue();

        // then
        assertThat(actual).isEqualTo(expected);
    }
}
