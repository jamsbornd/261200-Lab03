public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, AB, B, O)
    private String phoneNumber; // patient's phone number (000-000-0000)

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        // TODO: Initialize fields with validation
        this.id = (id > 0) ? id: -1;
        this.name = name;
        this.birthYear = (birthYear >= 1900 && birthYear <= 2026) ? birthYear : 2000;
        this.height = (height > 0 && height < 300) ? height: 150;
        this.weight = (weight > 0.5 && weight < 500) ? weight: 50;
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return this.id;
    }

    // TODO: Implement getters for other fields

    public String getName(){
        return this.name;
    }

    public double getHeight(){
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getAge(int currentYear) {
        if((currentYear-this.birthYear) < 0)
            return -1;
        else
            return currentYear-this.birthYear;
    }

    public double getBMI(){
        double heightMeter = this.height / 100.0;
        return this.weight/(heightMeter * heightMeter);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }
}