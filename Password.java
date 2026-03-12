import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your password:");
        String password = sc.nextLine();

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for(char c : password.toCharArray()) {
            if(Character.isUpperCase(c))
                hasUpper = true;
            else if(Character.isLowerCase(c))
                hasLower = true;
            else if(Character.isDigit(c))
                hasDigit = true;
            else
                hasSpecial = true;
        }

        if(password.length() >= 8 && hasUpper && hasLower && hasDigit && hasSpecial) {
            System.out.println("Strong Password ✔");
        } else {
            System.out.println("Weak Password ❌");
            System.out.println("Password must contain:");
            System.out.println("- 8 characters");
            System.out.println("- Uppercase letter");
            System.out.println("- Lowercase letter");
            System.out.println("- Number");
            System.out.println("- Special character");
        }

        sc.close();
    }
}