import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String firstString, secondString, subStr, newStr;
        int length;

        System.out.print("Enter first String: ");
        firstString = scan.nextLine();

        length = firstString.length();

        if (length > 10) {
            subStr = firstString.substring(4, 10);

            System.out.println("Substring from 5 to 10 is \"" 
                    + subStr + "\", length " + length);
        }
        else {
            System.out.println("String length less than 10");
        }

        System.out.print("\nEnter second String: ");
        secondString = scan.nextLine();

        if (firstString.contains(secondString)) {
            System.out.println("Second String exists in first String");

            newStr = firstString.replace(secondString, "Selamat datang");

            System.out.println("\nNew statement in String 1: " + newStr);
        }
        else {
            System.out.println("Second String does not exist in first String");
        }

        scan.close();
    }
}