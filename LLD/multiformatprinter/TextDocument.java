package LLD.multiformatprinter;

public class TextDocument implements PrintableDocument{
    public String fileName;
    public String text;

    public TextDocument(String fileName, String text ){
        this.fileName = fileName;
        this.text = text;
    }

    @Override
    public void print() {
        System.out.println("Print text formatted data");
    }

    @Override
    public String getDocumentType() {
        return FormatType.TXT.toString();
    }   
}
