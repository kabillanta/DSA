import java.util.Scanner;

public class DayEleven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String password = sc.nextLine();
        int conditionsMet = 0;

        // 1. Check length
        if (password.length() >= 8) {
            conditionsMet++;
        }

        // 2. Check uppercase
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                hasUpper = true;
            } else if (ch >= 'a' && ch <= 'z') {
                hasLower = true;
            } else if (ch >= '0' && ch <= '9') {
                hasDigit = true;
            } else {
                hasSpecial = true; // Any non-alphanumeric char treated as special
            }
        }

        if (hasUpper) conditionsMet++;
        if (hasLower) conditionsMet++;
        if (hasDigit) conditionsMet++;
        if (hasSpecial) conditionsMet++;

        // Final strength check
        if (conditionsMet == 5) {
            System.out.println("Strong Password");
        } else if (conditionsMet >= 3) {
            System.out.println("Moderate Password");
        } else {
            System.out.println("Weak Password");
        }

        sc.close();
    }
}
