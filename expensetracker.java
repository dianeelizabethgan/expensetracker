import java.util.Scanner;

public class expensetrackerjava {

    public static void main(String[] args) {
        Scanner exp = new Scanner(System.in);
        int choice;

    System.out.println("[1] Add Expense");
    System.out.println("[2] View Expenses");
    System.out.println("[3] Update Expense");
    System.out.println("[4] Delete Expense");
    System.out.println("[5] Exit");
    
    System.out.print("Choose here: ");
    choice = exp.nextInt();
    exp.nextLine();

    switch (choice) {
        case 1:
            System.out.println("Add Expense selected!");

            break;
        case 2:
            System.out.println("View Expenses selected!");

            break;
        case 3:
            System.out.println("Update Expense selected!");

            break;
        case 4:
            System.out.println("Delete Expense selected!");

            break;
        case 5:
            System.out.println("Exiting...");
            break;
        default:
            System.out.println("Invalid choice, please try again.");
    }

}
}
