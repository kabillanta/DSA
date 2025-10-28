import java.util.Scanner;

public class DayNine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input food item
        String item = sc.nextLine().trim();

        switch (item) {
            case "Pizza" ->  {
                String size = sc.nextLine().trim();
                switch (size) {
                    case "Small" -> System.out.println("Your Pizza costs ₹150");
                    case "Medium" -> System.out.println("Your Pizza costs ₹250");
                    case "Large" -> System.out.println("Your Pizza costs ₹350");
                    default -> System.out.println("Sorry, invalid size for Pizza!");
                }
            }
            case "Burger" ->  {
                String type = sc.nextLine().trim();
                switch (type) {
                    case "Veg":
                        System.out.println("Your Burger costs ₹120");
                        break;
                    case "Chicken":
                        System.out.println("Your Burger costs ₹180");
                        break;
                    default:
                        System.out.println("Sorry, invalid type for Burger!");
                }
            }
            case "Pasta" ->  {
                String flavor = sc.nextLine().trim();
                switch (flavor) {
                    case "White Sauce":
                        System.out.println("Your Pasta costs ₹200");
                        break;
                    case "Red Sauce":
                        System.out.println("Your Pasta costs ₹220");
                        break;
                    default:
                        System.out.println("Sorry, invalid flavor for Pasta!");
                }
            }
            case "Salad" -> System.out.println("Your Salad costs ₹100");
            default -> System.out.println("Sorry, item not available!");
        }

        sc.close();
    }
}
