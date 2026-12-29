import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient patient1 = new Patient("Amina Nurlan", 28, "Hypertension", 5000.0);
        Patient patient2 = new Patient("Timur Kassym", 42, "Migraine", 2500.0);
        Patient patient3 = new Patient();
        patient3.setName("Dana Alimova");
        patient3.setAge(35);
        patient3.setDiagnosis("Seasonal Flu");
        patient3.addCharge(1500.0);

        Doctor doctor1 = new Doctor("Dr. Arman Suleimenov", 45, "Cardiology", 650000.0);
        Doctor doctor2 = new Doctor("Dr. Elena Petrova", 39, "Neurology", 620000.0);
        Doctor doctor3 = new Doctor();
        doctor3.setName("Dr. Marat Bekov");
        doctor3.setAge(50);
        doctor3.setSpecialization("Internal Medicine");
        doctor3.setSalary(580000.0);

        Patient[] patients = {patient1, patient2, patient3};
        Doctor[] doctors = {doctor1, doctor2, doctor3};
        Person[] people = {patient1, patient2, patient3, doctor1, doctor2, doctor3};

        Doctor[] cardiologyDoctors = {doctor1, doctor3};
        Doctor[] neurologyDoctors = {doctor2};

        Department dept1 = new Department("Cardiology & Therapy", cardiologyDoctors);
        Department dept2 = new Department("Neurology", neurologyDoctors);
        Department[] departments = {dept1, dept2};

        Appointment app1 = new Appointment(patient1, doctor1, "2026-12-30", "10:00", "Room 204");
        Appointment app2 = new Appointment(patient2, doctor2, "2026-12-30", "11:30", "Room 305");
        Appointment app3 = new Appointment(patient3, doctor3, "2026-12-31", "14:00", "Room 108");
        Appointment[] appointments = {app1, app2, app3};

        System.out.println("=== Hospital Management System ===");
        System.out.println("Polymorphism Demo (Person[] calling displayInfo()):");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                String badInput = scanner.nextLine();
                System.out.println("Error: Invalid menu input '" + badInput + "'. Please enter a number from 0 to 8.");
                System.out.println();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    displayAllPatients(patients);
                    break;
                case 2:
                    displayAllDoctors(doctors);
                    break;
                case 3:
                    displayAllDepartments(departments);
                    break;
                case 4:
                    displayAllAppointments(appointments);
                    break;
                case 5:
                    findPersonById(scanner, people);
                    break;
                case 6:
                    addPatientCharge(scanner, patients);
                    break;
                case 7:
                    payPatientBill(scanner, patients);
                    break;
                case 8:
                    updateDoctorSpecialization(scanner, doctors);
                    break;
                case 0:
                    System.out.println("Exiting Hospital Management System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Error: Unknown option. Please choose between 0 and 8.");
                    break;
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("--- Main Menu ---");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static void displayAllPatients(Patient[] patients) {
        System.out.println("--- All Patients ---");
        for (int i = 0; i < patients.length; i++) {
            patients[i].displayInfo();
        }
    }

    private static void displayAllDoctors(Doctor[] doctors) {
        System.out.println("--- All Doctors ---");
        for (int i = 0; i < doctors.length; i++) {
            doctors[i].displayInfo();
        }
    }

    private static void displayAllDepartments(Department[] departments) {
        System.out.println("--- Departments and Doctors ---");
        for (int i = 0; i < departments.length; i++) {
            departments[i].displayDepartmentInfo();
        }
    }

    private static void displayAllAppointments(Appointment[] appointments) {
        System.out.println("--- Appointments ---");
        for (int i = 0; i < appointments.length; i++) {
            appointments[i].displayAppointmentInfo();
        }
    }

    private static void findPersonById(Scanner scanner, Person[] people) {
        System.out.print("Enter person ID: ");
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Error: Invalid ID format. Please enter an integer.");
            return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < people.length; i++) {
            if (people[i].getId() == id) {
                System.out.println("Person found:");
                people[i].displayInfo();
                return;
            }
        }
        System.out.println("Error: No person found with ID " + id + ".");
    }

    private static Patient searchPatientById(Patient[] patients, int id) {
        for (int i = 0; i < patients.length; i++) {
            if (patients[i].getId() == id) {
                return patients[i];
            }
        }
        return null;
    }

    private static Doctor searchDoctorById(Doctor[] doctors, int id) {
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i].getId() == id) {
                return doctors[i];
            }
        }
        return null;
    }

    private static void addPatientCharge(Scanner scanner, Patient[] patients) {
        System.out.print("Enter patient ID: ");
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Error: Invalid ID format.");
            return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Patient patient = searchPatientById(patients, id);
        if (patient == null) {
            System.out.println("Error: Patient with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter charge amount: ");
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.println("Error: Invalid amount format.");
            return;
        }
        double amount = scanner.nextDouble();
        scanner.nextLine();

        Billable billablePatient = patient;
        if (billablePatient.addCharge(amount)) {
            System.out.println("Success: Charge added. New balance: "
                    + String.format("%.2f", patient.getOutstandingBalance()));
        } else {
            System.out.println("Error: Charge rejected. Amount must be finite and positive. Balance remains: "
                    + String.format("%.2f", patient.getOutstandingBalance()));
        }
    }

    private static void payPatientBill(Scanner scanner, Patient[] patients) {
        System.out.print("Enter patient ID: ");
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Error: Invalid ID format.");
            return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Patient patient = searchPatientById(patients, id);
        if (patient == null) {
            System.out.println("Error: Patient with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter payment amount: ");
        if (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.println("Error: Invalid amount format.");
            return;
        }
        double amount = scanner.nextDouble();
        scanner.nextLine();

        Billable billablePatient = patient;
        if (billablePatient.payBill(amount)) {
            System.out.println("Success: Payment accepted. Remaining balance: "
                    + String.format("%.2f", patient.getOutstandingBalance()));
        } else {
            System.out.println("Error: Payment rejected. Amount must be positive and cannot exceed balance ("
                    + String.format("%.2f", patient.getOutstandingBalance()) + ").");
        }
    }

    private static void updateDoctorSpecialization(Scanner scanner, Doctor[] doctors) {
        System.out.print("Enter doctor ID: ");
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Error: Invalid ID format.");
            return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        Doctor doctor = searchDoctorById(doctors, id);
        if (doctor == null) {
            System.out.println("Error: Doctor with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new specialization: ");
        String newSpecialization = scanner.nextLine();

        if (doctor.setSpecialization(newSpecialization)) {
            System.out.println("Success: Doctor specialization updated to '" + doctor.getSpecialization() + "'.");
        } else {
            System.out.println("Error: Invalid specialization. Value cannot be blank. Current specialization remains '"
                    + doctor.getSpecialization() + "'.");
        }
    }
}
