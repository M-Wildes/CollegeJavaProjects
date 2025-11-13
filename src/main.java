import java.util.Scanner;

public static void main() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Whats your name? ");  // Asks for student name
    String customerName = scanner.nextLine();
    System.out.println("Are you a student? "); // Asks for student status
    String studentStatus = scanner.nextLine().toLowerCase();

    if (Objects.equals(studentStatus, "yes")) { // If statement to validate student status
        System.out.println("Hello " + customerName + ", you are eligible for a student discount");
    }
    else {
        System.out.println("Hello " + customerName + ", you are not eligible for a student discount");
    }

}

