public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (isValidName(name)) {
            this.name = name.trim();
        } else {
            this.name = "Not assigned";
        }
        if (doctors != null) {
            this.doctors = doctors;
        } else {
            this.doctors = new Doctor[0];
        }
    }

    private boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors;
    }

    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name.trim();
        return true;
    }

    public void displayDepartmentInfo() {
        System.out.println("Department: " + name);
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i] != null) {
                System.out.println("  - " + doctors[i].getDirectoryLabel()
                        + " | Specialization: " + doctors[i].getSpecialization()
                        + " | Salary: " + String.format("%.2f", doctors[i].getSalary()));
            }
        }
    }

    @Override
    public String toString() {
        return "Department [Name=" + name + ", DoctorCount=" + doctors.length + "]";
    }
}
