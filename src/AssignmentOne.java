import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class for the Health Service Appointment System
 * PROG2004 Assignment 1
 */
public class AssignmentOne {
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Part 3 – Using classes and objects
        System.out.println("=== PART 3 - Using classes and objects ===");

        // Create three General Practitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Smith", "Family Medicine", true, "Main Clinic");
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. Johnson", "Pediatrics", true, "Children's Wing");
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Brown", "Geriatrics", true, "Senior Care Center");

        // Create two Cardiologist objects
        Cardiologist cardio1 = new Cardiologist(201, "Dr. Wilson", "Cardiac Surgery", true, "Advanced");
        Cardiologist cardio2 = new Cardiologist(202, "Dr. Davis", "Non-invasive Cardiology", false, "Specialist");

        // Print details of all health professionals
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        cardio1.printDetails();
        cardio2.printDetails();

        System.out.println("---");

        // Part 5 – Collection of appointments
        System.out.println("=== PART 5 - Collection of appointments ===");

        // Demonstrate the collection and methods
        createAppointment("John Doe", "0412345678", "09:00", gp1);
        createAppointment("Jane Smith", "0498765432", "10:30", gp2);
        createAppointment("Bob Wilson", "0432145698", "14:00", cardio1);
        createAppointment("Alice Brown", "0477889911", "11:15", cardio2);

        // Print existing appointments
        printExistingAppointments();

        // Cancel one appointment
        cancelBooking("0498765432");

        // Print appointments again to show updated collection
        printExistingAppointments();

        System.out.println("---");

        scanner.close();
    }

    /**
     * Creates a new appointment and adds it to the ArrayList
     * Polymorphism allows this method to handle any HealthProfessional subclass
     */
    public static void createAppointment(String patientName, String patientMobile,
                                         String preferredTimeSlot, HealthProfessional doctor) {
        // Validate required information
        if (patientName == null || patientName.trim().isEmpty() ||
                patientMobile == null || patientMobile.trim().isEmpty() ||
                preferredTimeSlot == null || preferredTimeSlot.trim().isEmpty() ||
                doctor == null) {
            System.out.println("Error: All appointment details are required. Appointment not created.");
            return;
        }

        // Create new appointment
        Appointment newAppointment = new Appointment(patientName, patientMobile, preferredTimeSlot, doctor);
        appointments.add(newAppointment);
        System.out.println("Appointment created successfully for " + patientName + " at " + preferredTimeSlot);
    }

    /**
     * Displays all existing appointments in the ArrayList
     */
    public static void printExistingAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No existing appointments found.");
            return;
        }

        System.out.println("=== EXISTING APPOINTMENTS ===");
        for (int i = 0; i < appointments.size(); i++) {
            System.out.println("Appointment #" + (i + 1) + ":");
            appointments.get(i).printAppointmentDetails();
        }
    }

    /**
     * Cancels a booking using patient's mobile phone
     */
    public static void cancelBooking(String patientMobile) {
        if (patientMobile == null || patientMobile.trim().isEmpty()) {
            System.out.println("Error: Mobile number is required to cancel booking.");
            return;
        }

        boolean found = false;
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getPatientMobile().equals(patientMobile)) {
                Appointment cancelled = appointments.remove(i);
                System.out.println("Appointment cancelled for: " + cancelled.getPatientName());
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Error: No appointment found with mobile number: " + patientMobile);
        }
    }
}