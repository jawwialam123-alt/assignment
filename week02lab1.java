
import java.util.Scanner;

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a String: ");
    String user = sc.nextLine();

    String reversedPrepend = "";
    String reversedAppend = "";

    // PREPEND
    for (int i = 0; i < user.length(); i++) {
        reversedPrepend = user.charAt(i) + reversedPrepend;
    }

    System.out.println("Using Prepend: " + reversedPrepend);

    // APPEND
    for (int i = user.length() - 1; i >= 0; i--) {
        reversedAppend += user.charAt(i);
    }

    System.out.println("Using Append: " + reversedAppend);

    sc.close();
}
