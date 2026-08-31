import java.util.Scanner; //Import Scanner library

public class Main { //Main class
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); //Creates Scanner to read keyboard input
        int choice; //Creates int variable named choice for the user's selection

        do{
            System.out.println("================================"); //Title bracket
            System.out.println("    Personal Expense Tracker"); //Title 
            System.out.println("================================"); //Title bracket

            System.out.println("1. Add expense"); //Option1
            System.out.println("2. View expenses"); //Option2
            System.out.println("3. Exit"); //Option3

            System.out.print("Choose an option "); //Request user input
            choice = input.nextInt(); //Reads user input and stores it under int choice

            switch (choice) {
                case 1:
                    input.nextLine();

                    System.out.print("Expense Description: ");
                    String description = input.nextLine(); //Creates string variable and stores it as description

                     System.out.print("Expense Amount: $");
                     double amount = input.nextDouble(); //Creates double variable and stores it as ammount

                     input.nextLine();

                     System.out.print("Expense Category: ");
                     String category = input.nextLine(); //Creates string variable and stores it as category

                     System.out.println(); //Creates spacing
                     System.out.println("Expense added:");
                     System.out.println("Description: " + description); //Summary of added expense
                     System.out.println("Amount: $" + amount); //Summary of added expense
                     System.out.println("Category: " + category); //Summary of added expense

                     break; //Exits switch
            
                case 2:
                    System.out.println("You selected View Expenses."); //User input confirmation
                    break; //Exits switch

                case 3:
                    System.out.println("Closing the program."); //User input confirmation
                    break; //Exits switch
            
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3."); //Invalid user input
                }

                System.out.println(); //Creates spacing

            } while (choice != 3); //Repeats the menu until option 3 is selected

        input.close(); //Closes Scanner
    }
}