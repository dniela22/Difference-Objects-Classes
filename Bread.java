// Bread is a class. A class is a blueprint for creating Bread objects.
public class Bread {

// These are the attributes (fields) that every Bread object will have.
    String type;
    String flavor;
    boolean isButtery;

// A constructor is called whenever a new Bread object is created.
// It assigns values to the object's attributes.
    public Bread(String type, String flavor, boolean isButtery) {
        this.type = type;
        this.flavor = flavor;
        this.isButtery = isButtery;
    }
    
// This method displays information about a Bread object.
// Every Bread object can use this method.
	public void describeBread() {
        System.out.println("Type: " + type);
        System.out.println("Flavor: " + flavor);
        System.out.println("Buttery: " + isButtery);
    }
}