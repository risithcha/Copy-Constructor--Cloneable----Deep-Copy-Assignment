/**
 * Entry point
 */
public class Main {

    /**
     * Deep copying of Student objects using the copy constructor.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {

        // Create an address shared by the siblings
        Address address = new Address("123 Main St", "", "Springfield", State.IL, "62701");

        // Create Student 1 and add classes
        Student student1 = new Student("Alice", "Smith", 100001L, address);
        student1.addClass("Art");
        student1.addClass("Chemistry");
        student1.addClass("PE");
        student1.addClass("English");

        // Create Student 2 as a deep copy of Student 1 (sibling - same last name and address)
        Student student2 = new Student(student1);
        student2.setFirstName("Bob");
        student2.setStudentId(100002L);

        // For Student 2: remove Art and add Band
        try {
            student2.removeClass("Art");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        student2.addClass("Band");

        // Print both students
        System.out.println("=== Student 1 ===");
        System.out.println(student1);
        System.out.println();
        System.out.println("=== Student 2 ===");
        System.out.println(student2);
    }
}
