public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization : "Not assigned";
        this.salary = isValidSalary(salary) ? salary : 0;
    }

    private boolean isValidText(String value) { return value != null && !value.isBlank(); }
    private boolean isValidSalary(double value) { return Double.isFinite(value) && value >= 0; }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) return false;
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) return false;
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() { System.out.println(this); }

    @Override
    public String toString() {
        return "Doctor{id=" + id + ", name=" + getName() + ", age=" + getAge()
                + ", specialization=" + specialization + ", salary=" + salary + "}";
    }
}
