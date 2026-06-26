public class Main {

    public static void main(String[] args) {

        // Croissant is an object. An object is an instance of the Bread class.
        Bread croissant = new Bread("Croissant", "Flaky", true);

        // Sourdough is another object created from the same Bread class.
        Bread sourdough = new Bread("Sourdough", "Tangy", false);

        // Calling the method for each object.
        croissant.describeBread();
        sourdough.describeBread();
    }
}