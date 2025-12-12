package work6;

/**
 * Simple leaf element (text, image, table).
 */
public class SimpleElement implements DocumentElement {
    private final String name;

    public SimpleElement(String name) {
        this.name = name;
    }

    @Override
    public DocumentElement cloneElement(CloneType type) {
        System.out.println("Cloning SimpleElement: " + name);
        return new SimpleElement(name); // однаково для shallow/deep
    }

    @Override
    public void print() {
        System.out.println("  Simple: " + name);
    }
}