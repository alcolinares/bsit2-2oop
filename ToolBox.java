import java.util.InputMismatchException;
import java.util.Scanner;

public class ToolBox {

    private static final Scanner scanner = new Scanner(System.in);

    static class Box {
        int value;

        Box(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {
        int choice = -1;
        int x = 5;
        int y = 9;
        Box box = new Box(10);

        do {
            printMenu();

            try {
                choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        scanner.nextLine(); 
                        System.out.print("Enter your name: ");
                        String name = scanner.nextLine();

                        if (name.trim().isEmpty()) {
                            System.out.println("Name cannot be empty.");
                        } else {
                            System.out.println(greet(name));
                        }
                        break;

                    case 2:
                        System.out.print("Sides (1 = Square, 2 = Rectangle): ");
                        int sideChoice = scanner.nextInt();

                        if (sideChoice == 1) {
                            System.out.print("Enter side length: ");
                            double side = scanner.nextDouble();

                            if (side <= 0) {
                                System.out.println("Length must be greater than zero.");
                            } else {
                                System.out.println("Area of square = " + area(side));
                            }
                        } else if (sideChoice == 2) {
                            System.out.print("Enter length: ");
                            double length = scanner.nextDouble();

                            System.out.print("Enter width: ");
                            double width = scanner.nextDouble();

                            if (length <= 0 || width <= 0) {
                                System.out.println("Values must be greater than zero.");
                            } else {
                                System.out.println("Area of rectangle = " + area(length, width));
                            }
                        } else {
                            System.out.println("Invalid choice.");
                        }
                        break;

                    case 3:
                        System.out.println("Sum of 4, 8, 15 = " + sum(4, 8, 15));
                        System.out.println("Sum of 2, 4, 6, 8, 10 = " + sum(2, 4, 6, 8, 10));
                        break;

                    case 4:
                        System.out.println("Before swap: x = " + x + ", y = " + y);
                        swap(x, y);
                        System.out.println("After swap: x = " + x + ", y = " + y);
                        System.out.println("Java is pass-by-value.");
                        break;

                    case 5:
                        System.out.println("Before: box.value = " + box.value);
                        addToBox(box, 25);
                        System.out.println("After: box.value = " + box.value);
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                scanner.nextLine(); 
                choice = -1;       
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== JAVA TOOLBOX =====");
        System.out.println("1 - Greet Me");
        System.out.println("2 - Area");
        System.out.println("3 - Sum of Numbers");
        System.out.println("4 - Swap Demo");
        System.out.println("5 - Box Demo");
        System.out.println("0 - Exit");
        System.out.print("Choose an option: ");
    }

    static String greet(String name) {
        return "Hello, " + name + "! Welcome to my Java Toolbox.";
    }

    static double area(double side) {
        return side * side;
    }

    static double area(double length, double width) {
        return length * width;
    }

    static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("(Inside swap) a = " + a + ", b = " + b);
    }

    static void addToBox(Box box, int amount) {
        if (amount > 0) {
            box.value += amount;
        } else {
            System.out.println("Amount must be positive.");
        }
    }
}
