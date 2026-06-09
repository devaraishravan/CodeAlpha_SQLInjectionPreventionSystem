public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        userService.registerUser(
                "Shravan",
                "shravan@123",
                "SECURE2026"
        );
    }
}