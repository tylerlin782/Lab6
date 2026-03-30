import java.util.Scanner;

/**
 * Triangle class represents a triangle with a name, base, and height.
 * 
 * @author Tyler Lin
 * @version v1.0
 * @since 3/21/2026
 */
public class Triangle {

    private String name;
    private double base;
    private double height;

    /**
     * No-arg constructor.
     * Sets name to "Unknown", base to 0.0, and height to 0.0
     */
    public Triangle() {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * Constructor that sets all instance variables
     * 
     * @param inName name of triangle
     * @param inBase base of triangle
     * @param inHeight height of triangle
     */
    public Triangle(String inName, double inBase, double inHeight) {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Prompts user to input triangle name, base, and height
     */
    public void readInput() {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("What is the triangle's name: ");
        name = keyboard.nextLine();

        System.out.print("What is the triangle's base: ");
        base = keyboard.nextDouble();

        System.out.print("What is the triangle's height: ");
        height = keyboard.nextDouble();
    }

    /**
     * Displays triangle information and area
     */
    public void writeOutput() {
        System.out.println("Triangle name is: " + name);
        System.out.println("Triangle base is: " + base);
        System.out.println("Triangle height is: " + height);
        System.out.printf("Triangle area is: %.1f\n", getArea());
    }

    /**
     * Sets triangle name
     * 
     * @param newName new triangle name
     */
    public void setName(String newName) {
        name = newName;
    }

    /**
     * Sets triangle base
     * 
     * @param newBase new base value
     */
    public void setBase(double newBase) {
        base = newBase;
    }

    /**
     * Sets triangle height
     * 
     * @param newHeight new height value
     */
    public void setHeight(double newHeight) {
        height = newHeight;
    }

    /**
     * Calculates triangle area
     * 
     * @return area of triangle
     */
    private double getArea() {
        return 0.5 * base * height;
    }
}