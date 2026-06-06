import java.util.ArrayList;

/**
 * Represents a student with personal information, an address, and an enrolled class list.
 */
public class Student implements Cloneable {

    private String firstName;
    private String lastName;
    private Long studentId;
    private Address address;
    private ArrayList<String> classes;

    /**
     * Constructs a new Student with the specified fields.
     *
     * @param firstName the student's first name
     * @param lastName  the student's last name
     * @param studentId the unique student ID
     * @param address   the student's mailing address
     */
    public Student(String firstName, String lastName, Long studentId, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentId = studentId;
        this.address = address;
        this.classes = new ArrayList<>();
    }

    /**
     * Copy constructor: creates a deep copy of the given Student.
     *
     * @param other the Student to copy
     */
    public Student(Student other) {
        try {
            Student cloned = (Student) other.clone();
            this.firstName = cloned.firstName;
            this.lastName = cloned.lastName;
            this.studentId = cloned.studentId;
            this.address = cloned.address;   // already deep-copied by clone()
            this.classes = cloned.classes;   // already deep-copied by clone()
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Failed to clone Student", e);
        }
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Student cloned = (Student) super.clone();
        // Deep copy the address
        cloned.address = new Address(this.address);
        // Deep copy the class list
        cloned.classes = new ArrayList<>(this.classes);
        return cloned;
    }

    /**
     * Returns the student's first name.
     *
     * @return the first name
     */
    public String getFirstName() { return firstName; }

    /**
     * Sets the student's first name.
     *
     * @param firstName the new first name
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Returns the student's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }
    /**
     * Sets the student's last name.
     *
     * @param lastName the new last name
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Returns the student's ID.
     *
     * @return the student ID
     */
    public Long getStudentId() {
        return studentId;
    }
    /**
     * Sets the student's ID.
     *
     * @param studentId the new student ID
     */
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    /**
     * Returns the student's address.
     *
     * @return the address
     */
    public Address getAddress() { return address; }

    /**
     * Sets the student's address.
     *
     * @param address the new address
     */
    public void setAddress(Address address) { this.address = address; }

    /**
     * Returns a deep copy of the student's enrolled class list.
     *
     * @return a new list containing the student's classes
     */
    public ArrayList<String> getClasses() {
        return new ArrayList<>(classes);
    }

    /**
     * Adds a class to the student's enrolled class list.
     *
     * @param className the name of the class to add
     */
    public void addClass(String className) {
        classes.add(className);
    }

    /**
     * Removes a class from the student's enrolled class list.
     *
     * @param className the name of the class to remove
     * @throws ClassNotFoundException if the class is not found in the list
     */
    public void removeClass(String className) throws ClassNotFoundException {
        if (!classes.remove(className)) {
            throw new ClassNotFoundException(
                "Class '" + className + "' was not found in " + firstName + " " + lastName + "'s class list."
            );
        }
    }

    /**
     * Returns a formatted string representation of this Student.
     *
     * @return the student's details as a multi-line string
     */
    @Override
    public String toString() {
        return "Student ID : " + studentId + "\n" +
               "Name       : " + firstName + " " + lastName + "\n" +
               "Address    : " + address + "\n" +
               "Classes    : " + classes;
    }
}
