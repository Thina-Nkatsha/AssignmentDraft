import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Hospital hospital = new Hospital();

        int choice;

        do {
            System.out.println("\n===== HOSPITAL SYSTEM =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Display Patients");
            System.out.println("4. Allocate Bed");
            System.out.println("5. Release Bed");
            System.out.println("6. Display Beds");
            System.out.println("7. Ward Report");
            System.out.println("0. Exit");

            System.out.print("Choose: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Patient ID: ");
                    String id = input.nextLine();

                    System.out.print("First Name: ");
                    String first = input.nextLine();

                    System.out.print("Last Name: ");
                    String last = input.nextLine();

                    System.out.print("Age: ");
                    int age = input.nextInt();
                    input.nextLine();

                    System.out.print("Gender: ");
                    String gender = input.nextLine();

                    System.out.print("Medical Condition: ");
                    String condition = input.nextLine();

                    System.out.println("1. Inpatient");
                    System.out.println("2. Outpatient");
                    System.out.println("3. Emergency");
                    System.out.print("Category: ");
                    int category = input.nextInt();

                    Patient patient;

                    if (category == 1) {
                        patient = new Inpatient(
                                id, first, last, age,
                                gender, condition);
                    } else if (category == 2) {
                        patient = new Patient(
                                id, first, last, age,
                                gender, condition,
                                PatientCategory.OUTPATIENT);
                    } else {
                        patient = new Patient(
                                id, first, last, age,
                                gender, condition,
                                PatientCategory.EMERGENCY);
                    }

                    if (hospital.addPatient(patient))
                        System.out.println("Patient registered.");
                    else
                        System.out.println("Patient ID already exists.");

                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = input.nextLine();

                    Patient found = hospital.findPatient(id);

                    if (found != null)
                        found.displayDetails();
                    else
                        System.out.println("Patient not found.");

                    break;

                case 3:
                    hospital.displayPatients();
                    break;

                case 4:
                    System.out.print("Patient ID: ");
                    id = input.nextLine();

                    System.out.print("Bed number (1-20): ");
                    int bed = input.nextInt();

                    if (hospital.allocateBed(id, bed))
                        System.out.println("Bed allocated.");
                    else
                        System.out.println("Cannot allocate bed.");

                    break;

                case 5:
                    System.out.print("Bed number: ");
                    bed = input.nextInt();

                    if (hospital.releaseBed(bed))
                        System.out.println("Bed released.");
                    else
                        System.out.println("Cannot release bed.");

                    break;

                case 6:
                    hospital.displayBeds();
                    break;

                case 7:
                    hospital.report();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        input.close();
    }
}
