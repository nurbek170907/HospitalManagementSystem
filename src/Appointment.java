public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;
    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) throw new IllegalArgumentException("Patient and doctor are required");
        this.patient = patient; this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room); // composition: owned internally
    }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public void displayInfo() { System.out.println("Appointment: " + patient.getName() + " with Dr. " + doctor.getName() + " (" + doctor.getSpecialization() + "); " + details); }
}
