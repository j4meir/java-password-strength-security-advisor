import java.util.Scanner;


/*
 * Password Strength & Security Advisor
 *
 * Purpose:
 * This program allows a user to enter a password and evaluates it against five basic
 * password-strength requirements. The program checks the password's length and determines
 * whether it contains uppercase letters, lowercase letters, numbers, and special characters.
 *
 * After completing the checks, the program gives the password a score from 0 to 5 and
 * classifies it as WEAK, MODERATE, or STRONG. If any requirements are missing, the program
 * provides specific recommendations explaining how the password could be improved.
 *
 * The user may evaluate multiple passwords during the same program session. The program
 * continues running until the user chooses to stop.
 */


public class PasswordStrengthAdvisor {


    /**
     * @param args
     */
    public static void main(String[] args) {
        // Create a Scanner so the program can read text entered by the user.
        // The program will use this Scanner to read both the password being evaluated and the user's
        // decision about whether another password should be checked.
        Scanner input = new Scanner(System.in);
        String checkAnother = "y";

        System.out.println("Password Strength & Security Advisor");
        System.out.println("This program checks five basic password-strength requirements.");
        System.out.println();

        // Start the main program loop. The program will continue asking the user for passwords
        // and evaluating them as long as the user enters "y" when asked whether to continue.
        // Entering "n" will end this loop and allow the program to finish.
        while (checkAnother.equalsIgnoreCase("y")) {
            System.out.print("Enter a password to evaluate: ");
            String password = input.nextLine();

            // Test the password against each of the five security requirements.
            // Each boolean variable stores either true or false depending on whether the password
            // satisfies that specific requirement. The length is checked directly, while separate
            // methods are called to search the password for uppercase letters, lowercase letters,
            // numbers, and special characters.
            boolean longEnough = password.length() >= 8;
            boolean hasUppercase = containsUppercase(password);
            boolean hasLowercase = containsLowercase(password);
            boolean hasDigit = containsDigit(password);
            boolean hasSpecial = containsSpecialCharacter(password);

            // Place all five true/false test results into one boolean array.
            // The enhanced for loop checks each result in the array and adds one point to the score
            // every time a password requirement has been successfully met. The highest possible
            // score is 5 because there are five requirements.
            boolean[] results = {longEnough, hasUppercase, hasLowercase, hasDigit, hasSpecial};
            int score = 0;
            for (boolean result : results) {
                if (result) {
                    score++;
                }
            }


            // Display the results of every password test to the user.
            // The passFail method converts each true or false result into the words "PASS" or "FAIL"
            // so the output is understandable without requiring the user to know what boolean values mean.
            System.out.println("\nSecurity checklist:");
            System.out.println("Length of at least 8 characters: " + passFail(longEnough));
            System.out.println("Contains an uppercase letter: " + passFail(hasUppercase));
            System.out.println("Contains a lowercase letter: " + passFail(hasLowercase));
            System.out.println("Contains a number: " + passFail(hasDigit));
            System.out.println("Contains a special character: " + passFail(hasSpecial));

            // Use the total score to assign the password an overall strength rating.
            // A password meeting all five requirements is rated STRONG.
            // A password meeting three or four requirements is rated MODERATE.
            // A password meeting fewer than three requirements is rated WEAK.
            String rating;
            if (score == 5) {
                rating = "STRONG";
            } else if (score >= 3) {
                rating = "MODERATE";
            } else {
                rating = "WEAK";
            }


            System.out.println("\nStrength score: " + score + " out of 5");
            System.out.println("Overall rating: " + rating);


            // If the password did not receive a perfect score, examine each failed requirement
            // and display a specific recommendation that tells the user how the password could
            // be improved. If all five requirements were met, confirm that no improvements are
            // required based on the checks performed by this program.
            if (score < 5) {
                System.out.println("Recommendations:");
                if (!longEnough) {
                    System.out.println("- Use at least 8 characters.");
                }
                if (!hasUppercase) {
                    System.out.println("- Add at least one uppercase letter.");
                }
                if (!hasLowercase) {
                    System.out.println("- Add at least one lowercase letter.");
                }
                if (!hasDigit) {
                    System.out.println("- Add at least one number.");
                }
                if (!hasSpecial) {
                    System.out.println("- Add at least one special character such as !, @, #, or $.");
                }
            } else {
                System.out.println("This password meets all five requirements checked by the program.");
            }


            // Ask whether the user wants to run another test.
            // Only "y" or "n" are accepted. If any other response is entered, the inner while loop
            // keeps asking for a valid response instead of allowing unexpected input to control the main program loop.
            System.out.print("\nCheck another password? (y/n): ");
            checkAnother = input.nextLine();
            while (!checkAnother.equalsIgnoreCase("y") && !checkAnother.equalsIgnoreCase("n")) {
                System.out.print("Please enter y or n: ");
                checkAnother = input.nextLine();
            }
            System.out.println();
        }


        // Once the user chooses not to check another password, display a final security reminder.
        // Close the Scanner because the program no longer needs to receive any additional input.
        System.out.println("Program finished. Remember to use unique passwords for important accounts.");
        input.close();
    }


    // Search the password from the first character to the last character for an uppercase letter.
    // The loop examines one character at a time. If an uppercase letter is found, the method
    // immediately returns true because the requirement has been satisfied.
    // If the entire password is checked without finding one, the method returns false.
    public static boolean containsUppercase(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                return true;
            }
        }
        return false;
    }


    // Search every character in the password for at least one lowercase letter.
    // If a lowercase letter is located, return true immediately.
    // If the loop reaches the end of the password without finding one, return false.
    public static boolean containsLowercase(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isLowerCase(password.charAt(i))) {
                return true;
            }
        }
        return false;
    }


    // Search every character in the password to determine whether it contains a numeric digit.
    // Character.isDigit checks the current character during each loop iteration.
    // The method returns true when a number is found and false if no numbers are present.
    public static boolean containsDigit(String password) {
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                return true;
            }
        }
        return false;
    }


    // Determine whether the password contains at least one recognized special character.
    // The specialCharacters String contains the symbols that this program accepts.
    // Each password character is compared against that String using indexOf.
    // A result of zero or greater means the character was found, so the method returns true.
    // If no accepted special character is found after checking the full password, it returns false.
    public static boolean containsSpecialCharacter(String password) {
        String specialCharacters = "!@#$%^&*()-_=+[]{};:'\",.<>/?\\|`~";
        for (int i = 0; i < password.length(); i++) {
            if (specialCharacters.indexOf(password.charAt(i)) >= 0) {
                return true;
            }
        }
        return false;
    }


    // Convert a true or false password-test result into user-friendly text.
    // Returning "PASS" for true and "FAIL" for false makes the security checklist easier
    // to understand for a user who does not know Java or boolean terminology.
    public static String passFail(boolean result) {
        if (result) {
            return "PASS";
        }
        return "FAIL";
    }
}
