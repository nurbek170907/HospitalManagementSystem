import java.util.Scanner;

public class Main {
    private static final Patient[] patients = {
        new Patient("Amina Sadyk", 28, "Flu", 5000),
        new Patient(),
        new Patient("Dias Omar", 41, "Back pain", 1200)
    };
    private static final Doctor[] doctors = {
        new Doctor("Aigerim Nurlan", 38, "Cardiology", 650000),
        new Doctor("Murat Bek", 45, "Neurology", 720000),
        new Doctor("Dana Ali", 33, "Pediatrics", 590000)
    };
    private static final Department[] departments = {
        new Department("General Medicine", new Doctor[]{doctors[0], doctors[2]}),
        new Department("Neurology", new Doctor[]{doctors[1]})
    };
    private static final Appointment[] appointments = {
        new Appointment(patients[0], doctors[0], "2026-12-26", "10:00", "Room 101"),
        new Appointment(patients[1], doctors[1], "2026-12-26", "11:30", "Room 204"),
        new Appointment(patients[2], doctors[2], "2026-12-27", "09:00", "Room 105")
    };
    private static final Person[] people = {patients[0], doctors[0], patients[1], doctors[1], patients[2], doctors[2]};

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.print("Choose an option: ");
                if (!scanner.hasNextInt()) { System.out.println("Invalid input. Enter a number."); scanner.nextLine(); continue; }
                int choice = scanner.nextInt(); scanner.nextLine();
                switch (choice) {
                    case 1 -> showPatients();
                    case 2 -> showDoctors();
                    case 3 -> { for (Department d : departments) d.displayInfo(); }
                    case 4 -> { for (Appointment a : appointments) a.displayInfo(); }
                    case 5 -> findPerson(scanner);
                    case 6 -> changeBalance(scanner, true);
                    case 7 -> changeBalance(scanner, false);
                    case 8 -> updateSpecialization(scanner);
                    case 0 -> { running = false; System.out.println("Goodbye."); }
                    default -> System.out.println("Unknown option. Try again.");
                }
                System.out.println();
            }
        }
    }
    private static void printMenu() {
        System.out.println("=== Hospital Management System ===");
        System.out.println("1 - Display all patients\n2 - Display all doctors\n3 - Display departments and their doctors\n4 - Display appointments and details\n5 - Find a person by ID\n6 - Add a patient charge\n7 - Pay a patient bill\n8 - Update a doctor's specialization\n0 - Exit");
    }
    private static void showPatients() { for (Patient p : patients) p.displayInfo(); }
    private static void showDoctors() { for (Doctor d : doctors) d.displayInfo(); }
    private static Person findById(int id) { for (Person p : people) if (p.getId() == id) return p; return null; }
    private static Patient findPatient(int id) { for (Patient p : patients) if (p.getId() == id) return p; return null; }
    private static Doctor findDoctor(int id) { for (Doctor d : doctors) if (d.getId() == id) return d; return null; }
    private static Integer readInt(Scanner s, String prompt) {
        System.out.print(prompt); if (!s.hasNextInt()) { System.out.println("Invalid number."); s.nextLine(); return null; }
        int value = s.nextInt(); s.nextLine(); return value;
    }
    private static Double readDouble(Scanner s, String prompt) {
        System.out.print(prompt); if (!s.hasNextDouble()) { System.out.println("Invalid amount."); s.nextLine(); return null; }
        double value = s.nextDouble(); s.nextLine(); return value;
    }
    private static void findPerson(Scanner s) {
        Integer id = readInt(s, "Enter person ID: "); if (id == null) return;
        Person person = findById(id); if (person == null) System.out.println("Person not found."); else person.displayInfo();
    }
    private static void changeBalance(Scanner s, boolean charge) {
        Integer id = readInt(s, "Enter patient ID: "); if (id == null) return;
        Patient p = findPatient(id); if (p == null) { System.out.println("Patient not found."); return; }
        Double amount = readDouble(s, "Enter amount: "); if (amount == null) return;
        boolean ok = charge ? p.addCharge(amount) : p.payBill(amount);
        System.out.println(ok ? "Operation successful. New balance: " + p.getOutstandingBalance() : "Operation rejected. Balance unchanged.");
    }
    private static void updateSpecialization(Scanner s) {
        Integer id = readInt(s, "Enter doctor ID: "); if (id == null) return;
        Doctor d = findDoctor(id); if (d == null) { System.out.println("Doctor not found."); return; }
        System.out.print("Enter new specialization: "); String value = s.nextLine();
        if (value.isBlank()) System.out.println("Specialization cannot be blank.");
        else { d.setSpecialization(value); System.out.println("Specialization updated."); }
    }
}
