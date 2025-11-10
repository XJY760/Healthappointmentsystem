/**
 * Child class representing General Practitioner
 * Part 2 - Child class implementation
 */
public class GeneralPractitioner extends HealthProfessional {
    // Additional instance variable to differentiate from other health professionals
    private boolean canPrescribeMedication;
    private String clinicLocation;

    // Default constructor
    public GeneralPractitioner() {
        super();  // Call parent default constructor
        this.canPrescribeMedication = true;
        this.clinicLocation = "Main Clinic";
    }

    // Constructor initializing all variables
    public GeneralPractitioner(int id, String name, String specialization,
                               boolean canPrescribeMedication, String clinicLocation) {
        super(id, name, specialization);
        this.canPrescribeMedication = canPrescribeMedication;
        this.clinicLocation = clinicLocation;
    }

    // Getter methods
    public boolean canPrescribeMedication() {
        return canPrescribeMedication;
    }

    public String getClinicLocation() {
        return clinicLocation;
    }

    // Setter methods
    public void setCanPrescribeMedication(boolean canPrescribeMedication) {
        this.canPrescribeMedication = canPrescribeMedication;
    }

    public void setClinicLocation(String clinicLocation) {
        this.clinicLocation = clinicLocation;
    }

    // Override method to print health professional details
    @Override
    public void printDetails() {
        System.out.println("The health professional details are:");
        System.out.println("Type: General Practitioner");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Specialization: " + getSpecialization());
        System.out.println("Can Prescribe Medication: " + canPrescribeMedication);
        System.out.println("Clinic Location: " + clinicLocation);
        System.out.println("-----------------------------------");
    }
}
