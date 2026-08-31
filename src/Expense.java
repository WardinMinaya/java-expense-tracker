public class Expense { //Expense class

    private String description; //Stores the expense description
    private double amount; //Stores the expense amount
    private String category; //Stores the expense category

    public Expense(String description, double amount, String category) { //Constructor for Expense objects
        this.description = description; //Sets the object's description
        this.amount = amount; //Sets the object's amount
        this.category = category; //Sets the object's category
    }

    public String getDescription() { //Returns the expense description
        return description;
    }

    public double getAmount() { //Returns the expense amount
        return amount;
    }

    public String getCategory() { //Returns the expense category
        return category;
    }

    public String toString() { //Returns the expense information as text
        return "Description: " + description + "\n" +
               "Amount: $" + amount + "\n" +
               "Category: " + category;
    }
}