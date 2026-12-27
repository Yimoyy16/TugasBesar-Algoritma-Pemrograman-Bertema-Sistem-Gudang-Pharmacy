import java.util.Scanner;

/**
 * Utilitas pembacaan input dari keyboard.
 */
public class Input {
    private static final Scanner sc = new Scanner(System.in);

    public static String bacaString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public static int bacaInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(bacaString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    public static long bacaLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(bacaString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }
}
