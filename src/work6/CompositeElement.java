package work6;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite element that contains child DocumentElements.
 * Example: Document, Section, Page.
 */
public class CompositeElement implements DocumentElement {

    private final String name;
    private final List<DocumentElement> children = new ArrayList<>();

    public CompositeElement(String name) {
        this.name = name;
    }

    public void add(DocumentElement e) {
        System.out.println("Add child to " + name + ": " + e);
        children.add(e);
    }

    @Override
    public DocumentElement cloneElement(CloneType type) {
        System.out.println("Cloning CompositeElement: " + name + " (" + type + ")");
        CompositeElement copy = new CompositeElement(name);

        if (type == CloneType.SHALLOW) {
            copy.children.addAll(children); // копіюємо посилання
        }
        else { // DEEP
            for (DocumentElement c : children) {
                copy.children.add(c.cloneElement(CloneType.DEEP));
            }
        }
        return copy;
    }

    @Override
    public void print() {
        System.out.println("Composite: " + name);
        for (DocumentElement c : children) c.print();
    }
}