package util;

import java.time.LocalDate;

/**
 * Fournit l'année courante.
 */
public class TimeProvider {

    private TimeProvider() {}

    /**
     * @return l'année en cours
     */
    public static int currentYearValue() {
        return LocalDate.now().getYear();
    }
}
