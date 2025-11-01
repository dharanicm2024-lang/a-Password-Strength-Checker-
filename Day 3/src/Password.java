import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== PASSWORD STRENGTH CHECKER =====");
        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        int strengthScore = checkStrength(password);

        if (strengthScore <= 2)
            System.out.println("🔴 Strength: WEAK");
        else if (strengthScore == 3)
            System.out.println("🟡 Strength: MEDIUM");
        else
            System.out.println("🟢 Strength: STRONG");

        sc.close();
    }

    public static int checkStrength(String password) {
        int score = 0;

        if (password.length() >= 8) score++; // length check
        if (password.matches(".*[A-Z].*")) score++; // uppercase
        if (password.matches(".*[a-z].*")) score++; // lowercase
        if (password.matches(".*\\d.*")) score++; // number
        if (password.matches(".*[@#$%^&+=!].*")) score++; // special character

        return score;
    }
}
