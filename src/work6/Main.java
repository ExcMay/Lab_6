package work6;

/**
 * Demonstrates shallow vs deep cloning of a document structure.
 */
public class Main {
    public static void main(String[] args) {

        CompositeElement doc = new CompositeElement("Document");
        CompositeElement page1 = new CompositeElement("Page1");
        CompositeElement page2 = new CompositeElement("Page2");

        page1.add(new SimpleElement("TextBlock"));
        page2.add(new SimpleElement("Image"));

        doc.add(page1);
        doc.add(page2);

        System.out.println("\n=== ORIGINAL DOCUMENT ===");
        doc.print();

        DocumentElement shallowCopy = doc.cloneElement(CloneType.SHALLOW);
        DocumentElement deepCopy = doc.cloneElement(CloneType.DEEP);

        System.out.println("\n=== MODIFY ORIGINAL (add new element to page1) ===");
        page1.add(new SimpleElement("NewText"));

        System.out.println("\n--- Shallow copy reacts to changes ---");
        shallowCopy.print();

        System.out.println("\n--- Deep copy does NOT react to changes ---");
        deepCopy.print();
    }
}