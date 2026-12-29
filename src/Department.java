public class Department {
    private final String name;
    private final Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = name != null && !name.isBlank() ? name : "Not assigned";
        this.doctors = doctors != null ? doctors.clone() : new Doctor[0];
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            if (doctor != null) System.out.println("  " + doctor.shortLabel() + " | " + doctor);
        }
    }
}
