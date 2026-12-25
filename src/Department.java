public class Department {
    private final String name;
    private final Doctor[] doctors;
    private int doctorCount;
    public Department(String name, Doctor[] doctors) {
        this.name = name == null || name.isBlank() ? "Unnamed department" : name.trim();
        this.doctors = new Doctor[doctors == null ? 0 : doctors.length];
        if (doctors != null) for (Doctor doctor : doctors) if (doctor != null) this.doctors[doctorCount++] = doctor;
    }
    public String getName() { return name; }
    public Doctor[] getDoctors() {
        Doctor[] copy = new Doctor[doctorCount];
        System.arraycopy(doctors, 0, copy, 0, doctorCount);
        return copy;
    }
    public void displayInfo() {
        System.out.println("Department: " + name);
        for (int i = 0; i < doctorCount; i++) System.out.println("  " + doctors[i]);
    }
}
