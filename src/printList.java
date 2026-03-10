
import java.util.List;
import java.util.ArrayList;


public class printList {

    // use a wildcard so this method can accept a list of any type
    public static void printList(List<?> list) {
        for (Object o : list) {
            System.out.println(o);
        }
    }

    public static void main(String[] args) {

        // create a list of integers and add some values
        List<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);
        intList.add(4);

        // create a list of strings and add some values
        List<String> strList = new ArrayList<>();
        strList.add("Hello");
        strList.add("World");
        strList.add("Java");

        // print both lists using the same method to show wildcard works with any type
        printList(intList);
        printList(strList);

    }

}


