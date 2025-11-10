/**
 * Child class representing Cardiologist
 * Part 2 - Second child class implementation
 */
public class Cardiologist extends HealthProfessional {
    // Additional instance variable to differentiate
    private boolean performsSurgery;
    private String certificationLevel;

    // Default constructor
    public Cardiologist() {
        super();
        this.performsSurgery = false;
        this.certificationLevel = "Basic";
    }

    // Constructor initializing all variables
    public Cardiologist(int id, String name, String specialization,
                        boolean performsSurgery, String certificationLevel) {
        super(id, name, specialization);
        this.performsSurgery = performsSurgery;
        this.certificationLevel = certificationLevel;
    }

    // Getter methods
    public boolean performsSurgery() {
        return performsSurgery;
    }

    public String getCertificationLevel() {
        return certificationLevel;
    }

    // Setter methods
    public void setPerformsSurgery(boolean performsSurgery) {
        this.performsSurgery = performsSurgery;
    }

    public void setCertificationLevel(String certificationLevel) {
        this.certificationLevel = certificationLevel;
    }

    // Override method to print health professional details
    @Override
    public void printDetails() {
        System.out.println("The health professional details are:");
        System.out.println("Type: Cardiologist");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Specialization: " + getSpecialization());
        System.out.println("Performs Surgery: " + performsSurgery);
        System.out.println("Certification Level: " + certificationLevel);
        System.out.println("-----------------------------------");
    }
}
