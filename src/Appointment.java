/**
 * Class to represent an appointment made by a patient
 * Part 4 - Appointment class implementation
 */
public class Appointment {
    // Instance variables for patient details
    private String patientName;
    private String patientMobile;
    private String preferredTimeSlot;
    private HealthProfessional selectedDoctor;  // Can be any HealthProfessional subclass

    // Default constructor
    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "0000000000";
        this.preferredTimeSlot = "09:00";
        this.selectedDoctor = null;
    }

    // Constructor initializing all instance variables
    public Appointment(String patientName, String patientMobile,
                       String preferredTimeSlot, HealthProfessional selectedDoctor) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.preferredTimeSlot = preferredTimeSlot;
        this.selectedDoctor = selectedDoctor;
    }

    // Getter methods
    public String getPatientName() {
        return patientName;
    }

    public String getPatientMobile() {
        return patientMobile;
    }

    public String getPreferredTimeSlot() {
        return preferredTimeSlot;
    }

    public HealthProfessional getSelectedDoctor() {
        return selectedDoctor;
    }

    // Setter methods
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }

    public void setPreferredTimeSlot(String preferredTimeSlot) {
        this.preferredTimeSlot = preferredTimeSlot;
    }

    public void setSelectedDoctor(HealthProfessional selectedDoctor) {
        this.selectedDoctor = selectedDoctor;
    }

    // Method to print all instance variables
    public void printAppointmentDetails() {
        System.out.println("Appointment Details:");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Preferred Time: " + preferredTimeSlot);
        System.out.println("Doctor: " + selectedDoctor.getName());
        System.out.println("Doctor Type: " + selectedDoctor.getClass().getSimpleName());
        System.out.println("-----------------------------------");
    }
}
