public class Employee {

    @EmployeeValidation(
        pattern = "^[A-Za-z ]{3,}$",
        message = "Invalid Name"
    )
    String name;

    @EmployeeValidation(
        pattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$",
        message = "Invalid Email"
    )
    String email;

    @EmployeeValidation(
        pattern = "^[0-9]{10}$",
        message = "Invalid Phone Number"
    )
    String phone;

    public Employee(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}