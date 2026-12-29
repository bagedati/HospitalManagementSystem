public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayAppointmentInfo() {
        System.out.println("Appointment:");
        if (patient != null) {
            System.out.println("  Patient -> " + patient.getDirectoryLabel()
                    + " | Diagnosis: " + patient.getDiagnosis()
                    + " | Balance: " + String.format("%.2f", patient.getOutstandingBalance()));
        } else {
            System.out.println("  Patient -> Not assigned");
        }
        if (doctor != null) {
            System.out.println("  Doctor  -> " + doctor.getDirectoryLabel()
                    + " | Specialization: " + doctor.getSpecialization());
        } else {
            System.out.println("  Doctor  -> Not assigned");
        }
        details.displayDetails();
    }

    @Override
    public String toString() {
        String patientText = "Not assigned";
        String doctorText = "Not assigned";
        if (patient != null) {
            patientText = patient.getDirectoryLabel();
        }
        if (doctor != null) {
            doctorText = doctor.getDirectoryLabel() + " (" + doctor.getSpecialization() + ")";
        }
        return "Appointment [Patient=" + patientText + ", Doctor=" + doctorText + ", " + details.toString() + "]";
    }
}
