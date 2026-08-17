public class Patient {
    String id, firstName, lastName, gender, condition;
    int age;
    PatientCategory category;

    public Patient(String id, String firstName, String lastName,
                   int age, String gender, String condition,
                   PatientCategory category) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.condition = condition;
        this.category = category;
    }

    public void displayDetails() {
        System.out.println(id + " | " + firstName + " " + lastName +
                " | Age: " + age +
                " | " + gender +
                " | " + condition +
                " | " + category);
    }
}
