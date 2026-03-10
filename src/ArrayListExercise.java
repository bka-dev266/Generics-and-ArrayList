import java.util.ArrayList;

public class ArrayListExercise {

    public static void main(String[] args) {

        // Create an ArrayList to store 8 strings
        ArrayList<String> fruits = new ArrayList<String>();

        // Add initial 8 elements to the ArrayList
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");
        fruits.add("Grape");
        fruits.add("Strawberry");
        fruits.add("Blueberry");
        fruits.add("Watermelon");

        System.out.println("=== Original ArrayList ===");
        printList(fruits);

        // Add 2 more elements to the ArrayList
        fruits.add("Kiwi");
        fruits.add("Peach");

        System.out.println("\n=== After Adding 2 Elements ===");
        printList(fruits);

        // Modify an element at index 2 (change "Orange" to "Pineapple")
        fruits.set(2, "Pineapple");

        System.out.println("\n=== After Modifying Element at Index 2 ===");
        printList(fruits);

        // Remove an element by index (remove element at index 5)
        fruits.remove(5);

        System.out.println("\n=== After Removing Element at Index 5 ===");
        printList(fruits);

        // Remove an element by string value (remove "Banana")
        fruits.remove("Banana");

        System.out.println("\n=== After Removing 'Banana' by Value ===");
        printList(fruits);

    }

    // Helper method to print all elements in the ArrayList
    public static void printList(ArrayList<String> list) {
        // Loop through each element using enhanced for loop
        for (String fruit : list) {
            System.out.println(fruit);
        }
        // Print the current size of the ArrayList
        System.out.println("Total elements: " + list.size());
    }
}