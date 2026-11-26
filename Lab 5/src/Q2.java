import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str1, str2;
        int length;

        System.out.print("Enter first String: ");
        str1 = scan.nextLine();

        length = str1.length();

        if (length > 8) {
            System.out.println("Valid password!!");
            System.out.println("First String: \"" + str1 
                    + "\" with length " + length);
        }
        else {
            System.out.println("Invalid password");
        }

        System.out.print("\nEnter second String: ");
        str2 = scan.nextLine();

        if (str1.contains(str2)) {
            System.out.println("Second String exists in first String");
        }
        else {
            System.out.println("Second String does not exist in first String");

            str1 = str1.concat(str2);

            System.out.println("\nNew statement in String 1: " + str1);
        }

        scan.close();
    }
}