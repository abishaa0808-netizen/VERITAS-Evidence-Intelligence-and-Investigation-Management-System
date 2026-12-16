
import java.io.Console;
import java.util.Scanner;

public class PasswordUtil {

    public static String readPassword(Scanner sc) {

        Console console = System.console();

        if (console != null) {
            char[] password = console.readPassword("  Enter Password: ");
            return new String(password);
        }

        System.out.print("  Enter Password: ");
        return sc.nextLine();
    }
}
