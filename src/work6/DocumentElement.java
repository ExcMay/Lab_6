package work6;

/**
 * Base interface for all document elements.
 * Contains cloneElement() used for shallow or deep copying.
 */
public interface DocumentElement {
    DocumentElement cloneElement(CloneType type);
    void print();
}