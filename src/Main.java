import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        // IDs: patients 1-3, doctors 4-6
        Patient unnamed = new Patient();
        unnamed.setName("Aliya Serikova");
        unnamed.setAge(29);
        unnamed.setDiagnosis("Migraine");
        Patient[] patients = {
                new Patient("Arman Bekov", 45, "Hypertension", 5000),
                new Patient("Dana Omarova", 12, "Asthma", 1500),
                unnamed
        };
        Doctor newDoctor = new Doctor();
        newDoctor.setName("Timur Akhmetov");
        newDoctor.setAge(38);
        newDoctor.setSpecialization("Neurology");
        newDoctor.setSalary(650000);
        Doctor[] doctors = {
                new Doctor("Saule Nurlanova", 50, "Cardiology", 800000),
                new Doctor("Ivan Petrov", 41, "Pulmonology", 700000),
                newDoctor
        };
        Department[] departments = {
                new Department("Therapy", new Doctor[]{doctors[0], doctors[1]}),
                new Department("Neuroscience", new Doctor[]{doctors[2]})
        };
        Appointment[] appointments = {
                new Appointment(patients[0], doctors[0], "2027-01-11", "09:00", "101"),
                new Appointment(patients[1], doctors[1], "2027-01-11", "10:30", "205"),
                new Appointment(patients[2], doctors[2], "2027-01-12", "14:00", "310")
        };

        // Step 9: overridden displayInfo() through a common Person reference
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        System.out.println("All people:");
        for (Person person : people) person.displayInfo();

        while (true) {
            System.out.println("\n1-Patients 2-Doctors 3-Departments 4-Appointments 5-Find person");
            System.out.println("6-Add charge 7-Pay bill 8-Update specialization 0-Exit");
            String choice = read("Choice: ");
            if (choice == null || choice.equals("0")) break;
            switch (choice) {
                case "1" -> { for (Patient p : patients) p.displayInfo(); }
                case "2" -> { for (Doctor d : doctors) d.displayInfo(); }
                case "3" -> { for (Department d : departments) d.displayInfo(); }
                case "4" -> { for (Appointment a : appointments) a.displayInfo(); }
                case "5" -> {
                    int id = readId();
                    Person person = find(people, id);
                    if (person == null) System.out.println("Error: person not found.");
                    else person.displayInfo();
                }
                case "6", "7" -> {
                    Patient patient = (Patient) find(patients, readId());
                    if (patient == null) {
                        System.out.println("Error: patient not found.");
                        break;
                    }
                    double amount = readAmount();
                    boolean ok = choice.equals("6") ? patient.addCharge(amount) : patient.payBill(amount);
                    System.out.println((ok ? "Success." : "Error: operation rejected.")
                            + " Balance: " + patient.getOutstandingBalance());
                }
                case "8" -> {
                    Doctor doctor = (Doctor) find(doctors, readId());
                    if (doctor == null) {
                        System.out.println("Error: doctor not found.");
                        break;
                    }
                    boolean ok = doctor.setSpecialization(read("New specialization: "));
                    System.out.println(ok ? "Success: specialization updated."
                            : "Error: specialization cannot be blank.");
                }
                default -> System.out.println("Error: invalid menu option.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static String read(String prompt) {
        System.out.print(prompt);
        return in.hasNextLine() ? in.nextLine().trim() : null;
    }

    // returns -1 for invalid input
    private static int readId() {
        String line = read("ID: ");
        Scanner check = new Scanner(line == null ? "" : line);
        return check.hasNextInt() ? check.nextInt() : -1;
    }

    // returns -1 for invalid input, which is then rejected by Patient
    private static double readAmount() {
        String line = read("Amount: ");
        Scanner check = new Scanner(line == null ? "" : line).useLocale(Locale.US);
        return check.hasNextDouble() ? check.nextDouble() : -1;
    }

    private static Person find(Person[] people, int id) {
        for (Person person : people) {
            if (person.getId() == id) return person;
        }
        return null;
    }
}
