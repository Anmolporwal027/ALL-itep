package main;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]{2,}");
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 60;
    }

    public static boolean isValidFees(int fees) {
        return fees > 0;
    }

    public static boolean isValidStatus(String status) {
        return status != null &&
               (status.equalsIgnoreCase("ACTIVE") ||
                status.equalsIgnoreCase("DROPPED"));
    }

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
