
// generic interface with a method that takes an input and returns a transformed value
interface Transformer<T> {
    T transform(T input);
}

// implement the Transformer interface using Integer as the type
class NegateNumber implements Transformer<Integer>
{
    // negate the input number and return it
    @Override
    public Integer transform(Integer input) {
        return -input;
    }

    public static void main(String[] args) {
        // create a NegateNumber object and test the transform method
        NegateNumber n = new NegateNumber();
        System.out.println(n.transform(6)); // should print -6
    }
}
