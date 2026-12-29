public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis : "Not assigned";
        this.outstandingBalance = Double.isFinite(balance) && balance >= 0 ? balance : 0;
    }

    private boolean isValidText(String value) { return value != null && !value.isBlank(); }
    private boolean isValidAmount(double value) { return Double.isFinite(value) && value > 0; }

    public String getDiagnosis() { return diagnosis; }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) return false;
        this.diagnosis = diagnosis;
        return true;
    }

    public double getOutstandingBalance() { return outstandingBalance; }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) return false;
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) return false;
        outstandingBalance -= amount;
        return true;
    }

    @Override
    public void displayInfo() { System.out.println(this); }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name=" + getName() + ", age=" + getAge()
                + ", diagnosis=" + diagnosis + ", balance=" + outstandingBalance + "}";
    }
}
