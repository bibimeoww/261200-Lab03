public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Example usage from specification
        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
        System.out.println("Blood Group: " + patient.getBloodGroup());
        System.out.println("Phone Number: " + patient.getPhoneNumber());
        System.out.println(patient.getDetails(currentYear));
        System.out.println("------------------------------------");

        // Test 5-parameter constructor chaining
        Patient validPt = new Patient(1002, "Jai Foofong", 2006, 170.0, 62.5);
        System.out.println(validPt.getDetails(currentYear));
        System.out.println("------------------------------------");

        // Test invalid field validation
        Patient invalidPt = new Patient(-5, "", 2030, -160.0, -65.0, "XYZ", "invalid-phone");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.println("------------------------------------");

        // Test default constructor and invalid currentYear
        Patient defaultPt = new Patient();
        System.out.println(defaultPt.getDetails(1026));
    }
}
