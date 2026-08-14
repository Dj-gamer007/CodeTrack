import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
public class InputUtils {

    public static int readInt(Scanner scan) {
        while (!scan.hasNextInt()) {
            System.out.println("Invalid input.");
            scan.next();
        }

        return scan.nextInt();
    }
    public static int readPositiveInt(Scanner scan) {
        int value;

        while (true) {
            value = InputUtils.readInt(scan);

            if (value > 0) {
                return value;
            }

            System.out.println("Please enter a positive number.");
        }
    }
    public static boolean readBoolean(Scanner scan) {
        while (!scan.hasNextBoolean()) {
            System.out.println("Invalid input.");
            scan.next();
        }

        return scan.nextBoolean();
    }

    public static LocalDate readValidDate(Scanner scan) {

        while (true) {

            System.out.print("Please enter a date (YYYY-MM-DD): ");

            String date = scan.nextLine();
            String trimmedDate = date.trim();

            try {
                LocalDate parsedDate = LocalDate.parse(trimmedDate);
                return parsedDate;
            }
            catch (DateTimeParseException e) {
                System.out.println("Invalid date. Please try again.");
            }
        }
    }
    public static boolean readYesNo(Scanner scan) {

        while (true) {
            String input = scan.nextLine().trim();

            if (input.equalsIgnoreCase("yes")) {
                return true;
            }

            if (input.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("Invalid input. Please enter Yes or No.");
        }
    }
}