public class Inpatient extends Patient {

    String wardNumber;
    String bedNumber;

    public Inpatient(String id, String firstName, String lastName,
                     int age, String gender, String condition) {

        super(id, firstName, lastName, age, gender,
                condition, PatientCategory.INPATIENT);

        wardNumber = "Ward 1";
        bedNumber = "Not Assigned";
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Ward: " + wardNumber + " | Bed: " + bedNumber);
    }
}
