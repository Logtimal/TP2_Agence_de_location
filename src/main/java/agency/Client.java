package agency;

/**
 * Représente un client de l'agence de location.
 */
public class Client {

    private final String firstName;
    private final String lastName;
    private final int birthYear;

    /**
     * @param firstName le prénom
     * @param lastName  le nom de famille
     * @param birthYear l'année de naissance
     */
    public Client(String firstName, String lastName, int birthYear) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthYear = birthYear;
    }

    /** @return le prénom */
    public String getFirstName() { return firstName; }
    /** @return le nom de famille */
    public String getLastName() { return lastName; }
    /** @return l'année de naissance */
    public int getBirthYear() { return birthYear; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client other = (Client) o;
        return birthYear == other.birthYear
                && firstName.equals(other.firstName)
                && lastName.equals(other.lastName);
    }

    @Override
    public int hashCode() {
        int result = firstName.hashCode();
        result = 31 * result + lastName.hashCode();
        result = 31 * result + birthYear;
        return result;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + birthYear + ")";
    }
}
