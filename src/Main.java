import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        boolean done = false;

        while (!done) {
            displayList(list);
            String cmd = SafeInput.getRegExString(in,
                    "Enter command [A,D,I,P,Q]:", "[AaDdIiPpQq]").toUpperCase();

            switch (cmd) {
                case "A":
                    addItem(in, list);
                    break;
                case "D":
                    deleteItem(in, list);
                    break;
                case "I":
                    insertItem(in, list);
                    break;
                case "P":
                    displayList(list);
                    break;
                case "Q":
                    if (SafeInput.getYNConfirm(in, "Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        }

        System.out.println("Goodbye!");

    }

    private static void displayList(ArrayList<String> list) {
        System.out.println("\nCurrent List:");
        if (list.isEmpty()) {
            System.out.println("[Empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d: %s%n", i, list.get(i));
            }
        }

        System.out.println("\nMenu:");
        System.out.println("A – Add an item");
        System.out.println("D – Delete an item");
        System.out.println("I – Insert an item");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit");
    }

    private static void addItem(Scanner in, ArrayList<String> list) {
        String item = SafeInput.getNonZeroLenString(in, "Enter item to add:");
        list.add(item);
    }

    private static void deleteItem(Scanner in, ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        int index = SafeInput.getRangedInt(in,
                "Enter index of item to delete:", 0, list.size() - 1);
        list.remove(index);
    }

    private static void insertItem(Scanner in, ArrayList<String> list) {
        int index = SafeInput.getRangedInt(in,
                "Enter index to insert at (0 to " + list.size() + "):", 0, list.size());
        String item = SafeInput.getNonZeroLenString(in, "Enter item to insert:");
        list.add(index, item);
    }
}