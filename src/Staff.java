public class Staff{

    private final String id;
    private String firstName;
    private String lastName;
    private String birthDate;
    private String email;
    private String address;
    private String phoneNumber;
    private double salary;
    private String educationLevel;

//Constructor that creates a new Staff object with all the initial data.
    public Staff(String id,String firstName,String lastName,String birthDate,String email,String address,String phoneNumber,double salary,String educationLevel){
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.birthDate=birthDate;
        this.email=email;
        this.address=address;
        this.phoneNumber=phoneNumber;
        this.salary=salary;
        this.educationLevel=educationLevel;
    }

//Getters:It is used to read the values of the private fields from outside the class
    public String getId(){ return id; }
    public String getFirstName(){ return firstName; }
    public String getLastName(){ return lastName; }
    public String getBirthDate() { return birthDate; }
    public String getEmail() { return email; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getSalary() { return salary; }
    public String getEducationLevel() { return educationLevel; }

//Setters:It is used to change field values
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public void setEmail(String email) { this.email = email; }
    public void setAddress(String address) { this.address = address; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }
}