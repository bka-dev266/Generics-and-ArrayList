
// create a generic class that can hold two different types
public class PairBox <T , U> {
    private T tValue;
    private U uValue;

    // constructor to set both values when the object is created
    public PairBox(T tValue, U uValue) {
        this.tValue = tValue;
        this.uValue = uValue;
    }

    // getter methods to return each value
    public T getKey() {
        return tValue;
    }
    public U getValue() {
        return uValue;
    }

    // setter methods to update each value
    public void setKey(T key) {
        this.tValue = key;
    }
    public void setValue(U value) {
        this.uValue = value;
    }

    public static void main(String[] args) {

        // create a PairBox with a String and an Integer and print both values
        PairBox <String, Integer> pairBox = new PairBox <String , Integer> ("hello", 42);
        System.out.println(pairBox.getKey() + " " + pairBox.getValue());

        // update the first value and print again to show the setter works
        pairBox.setKey("world");

        System.out.println(pairBox.getKey() + " " + pairBox.getValue());

    }

}
