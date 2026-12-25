public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;
    public Patient() { this("Unknown", 0, "Not assigned", 0); }
    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        this.diagnosis = validText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = validMoney(balance) ? balance : 0;
    }
    private boolean validText(String value) { return value != null && !value.isBlank(); }
    private boolean validMoney(double value) { return Double.isFinite(value) && value >= 0; }
    public String getDiagnosis() { return diagnosis; }
    public double getOutstandingBalance() { return outstandingBalance; }
    public void setDiagnosis(String diagnosis) { if (validText(diagnosis)) this.diagnosis = diagnosis.trim(); }
    @Override public boolean addCharge(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || !Double.isFinite(outstandingBalance + amount)) return false;
        outstandingBalance += amount; return true;
    }
    @Override public boolean payBill(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > outstandingBalance) return false;
        outstandingBalance -= amount; return true;
    }
    @Override public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() { return "Patient{id=" + id + ", name='" + getName() + "', age=" + getAge() + ", diagnosis='" + diagnosis + "', balance=" + String.format("%.2f", outstandingBalance) + "}"; }
}
