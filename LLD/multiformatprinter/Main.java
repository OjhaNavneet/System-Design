package LLD.multiformatprinter;

public class Main {
    public static Printer printer;
    public static PrintableDocument documents;
    public static void main(String[] args) {
        printer = new Printer("X9500");
        documents = new TextDocument("systemdesign.txt", "Hello System Design!!!");
        printer.print(documents);
        documents = new ImageDocument("Image.jpg");
        printer.print(documents);

    }
}
