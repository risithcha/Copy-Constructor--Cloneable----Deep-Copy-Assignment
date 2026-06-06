/**
 * Represents a mailing address with street, city, state, and ZIP code.
 */
public class Address implements Cloneable {

    private String address1;
    private String address2;
    private String city;
    private State state;
    private String zipCode;

    /**
     * Constructs a new Address with the specified fields.
     *
     * @param address1 the primary street line
     * @param address2 the secondary street line (e.g., apt/suite); may be empty
     * @param city     the city name
     * @param state    the state abbreviation
     * @param zipCode  the ZIP code
     */
    public Address(String address1, String address2, String city, State state, String zipCode) {
        this.address1 = address1;
        this.address2 = address2;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
    }

    /**
     * Copy constructor: creates a deep copy of the given Address.
     *
     * @param other the Address to copy
     */
    public Address(Address other) {
        try {
            Address cloned = (Address) other.clone();
            this.address1 = cloned.address1;
            this.address2 = cloned.address2;
            this.city = cloned.city;
            this.state = cloned.state;
            this.zipCode = cloned.zipCode;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Failed to clone Address", e);
        }
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        // All fields are String/enum, so shallow clone is a good enough deep copy
        return super.clone();
    }

    /**
     * Returns the primary street line.
     *
     * @return address line 1
     */
    public String getAddress1() { return address1; }

    /**
     * Sets the primary street line.
     *
     * @param address1 the new address line 1
     */
    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    /**
     * Returns the secondary street line.
     *
     * @return address line 2
     */
    public String getAddress2() { return address2; }

    /**
     * Sets the secondary street line.
     *
     * @param address2 the new address line 2
     */
    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    /**
     * Returns the city name.
     *
     * @return the city
     */
    public String getCity() { return city; }

    /**
     * Sets the city name.
     *
     * @param city the new city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Returns the state abbreviation.
     *
     * @return the state
     */
    public State getState() { return state; }

    /**
     * Sets the state abbreviation.
     *
     * @param state the new state
     */
    public void setState(State state) {
        this.state = state;
    }

    /**
     * Returns the ZIP code.
     *
     * @return the ZIP code
     */
    public String getZipCode() { return zipCode; }

    /**
     * Sets the ZIP code.
     *
     * @param zipCode the new ZIP code
     */
    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    /**
     * Returns a formatted string representation of this Address.
     *
     * @return the address as a single-line string
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(address1);
        if (address2 != null && !address2.isEmpty()) {
            sb.append(", ").append(address2);
        }
        sb.append(", ").append(city);
        sb.append(", ").append(state);
        sb.append(" ").append(zipCode);
        return sb.toString();
    }
}
