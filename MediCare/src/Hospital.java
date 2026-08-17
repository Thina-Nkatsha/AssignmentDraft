import java.util.ArrayList;

public class Hospital {

    ArrayList<Patient> patients = new ArrayList<>();
    String[] beds = new String[20];

    public Hospital() {
        for (int i = 0; i < 20; i++) {
            beds[i] = "Available";
        }
    }

    // Register patient
    public boolean addPatient(Patient p) {

        if (findPatient(p.id) != null) {
            return false;
        }

        patients.add(p);
        return true;
    }

    // Search patient
    public Patient findPatient(String id) {

        for (Patient p : patients) {
            if (p.id.equals(id)) {
                return p;
            }
        }

        return null;
    }

    //Update

    //Delete

    // Display patients
    public void displayPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }

        for (Patient p : patients) {
            p.displayDetails();
        }
    }

    // Allocate bed
    public boolean allocateBed(String id, int bedNumber) {

        Patient p = findPatient(id);

        if (!(p instanceof Inpatient)) {
            return false;
        }

        if (bedNumber < 1 || bedNumber > 20) {
            return false;
        }

        if (!beds[bedNumber - 1].equals("Available")) {
            return false;
        }

        Inpatient patient = (Inpatient) p;

        beds[bedNumber - 1] = id;
        patient.bedNumber = "B" + String.format("%02d", bedNumber);

        return true;
    }

    // Release bed
    public boolean releaseBed(int bedNumber) {

        if (bedNumber < 1 || bedNumber > 20) {
            return false;
        }

        if (beds[bedNumber - 1].equals("Available")) {
            return false;
        }

        Patient p = findPatient(beds[bedNumber - 1]);

        if (p instanceof Inpatient) {
            ((Inpatient) p).bedNumber = "Not Assigned";
        }

        beds[bedNumber - 1] = "Available";

        return true;
    }

    // Display beds
    public void displayBeds() {

        for (int i = 0; i < 20; i++) {

            String bed = "B" + String.format("%02d", i + 1);

            System.out.println(bed + " : " + beds[i]);
        }
    }

    // Report
    public void report() {

        int occupied = 0;

        for (String bed : beds) {
            if (!bed.equals("Available")) {
                occupied++;
            }
        }

        System.out.println("\n===== WARD REPORT =====");
        System.out.println("Patients: " + patients.size());
        System.out.println("Occupied beds: " + occupied);
        System.out.println("Available beds: " + (20 - occupied));
        System.out.println("Occupancy: " + (occupied * 100 / 20) + "%");
    }
}

