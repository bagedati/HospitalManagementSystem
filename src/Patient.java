public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (isValidDiagnosis(diagnosis)) {
            this.diagnosis = diagnosis.trim();
        } else {
            this.diagnosis = "Not assigned";
        }
        if (isValidInitialBalance(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0.0;
        }
    }

    private boolean isValidDiagnosis(String diagnosis) {
        return diagnosis != null && !diagnosis.isBlank();
    }

    private boolean isValidInitialBalance(double balance) {
        return Double.isFinite(balance) && balance >= 0.0;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidDiagnosis(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        double updatedBalance = outstandingBalance + amount;
        if (!Double.isFinite(updatedBalance)) {
            return false;
        }
        outstandingBalance = updatedBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        if (amount > outstandingBalance) {
            return false;
        }
        outstandingBalance = outstandingBalance - amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient [ID=" + id + ", Name=" + getName() + ", Age=" + getAge()
                + ", Diagnosis=" + diagnosis + ", Balance=" + String.format("%.2f", outstandingBalance) + "]");
    }

    @Override
    public String toString() {
        return "Patient [ID=" + id + ", Name=" + getName() + ", Age=" + getAge()
                + ", Diagnosis=" + diagnosis + ", Balance=" + String.format("%.2f", outstandingBalance) + "]";
    }
}
