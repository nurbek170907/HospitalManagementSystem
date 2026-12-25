public class Doctor extends Person {
    private String specialization;
    private double salary;
    public Doctor() { this("Unknown", 0, "Not assigned", 0); }
    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = validText(specialization) ? specialization.trim() : "Not assigned";
        this.salary = validMoney(salary) ? salary : 0;
    }
    private boolean validText(String value) { return value != null && !value.isBlank(); }
    private boolean validMoney(double value) { return Double.isFinite(value) && value >= 0; }
    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }
    public void setSpecialization(String specialization) { if (validText(specialization)) this.specialization = specialization.trim(); }
    public void setSalary(double salary) { if (validMoney(salary)) this.salary = salary; }
    @Override public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() { return "Doctor{id=" + id + ", name='" + getName() + "', age=" + getAge() + ", specialization='" + specialization + "', salary=" + String.format("%.2f", salary) + "}"; }
}
