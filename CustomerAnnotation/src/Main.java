public class Main {

    public static void main(String[] args) {

        Employee emp = new Employee(
                "Madhumitha",
                "madhumitha@gmail.com",
                "9876543210"
        );

        Validator.validate(emp);
    }
}