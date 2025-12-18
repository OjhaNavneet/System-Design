package LLD.multiformatprinter;

public class ImageDocument implements PrintableDocument{
    public String fileName;

    public ImageDocument(String fileName){
        this.fileName = fileName;
    }

    @Override
    public void print() {
        System.out.println("Print Image document");
    }

    @Override
    public String getDocumentType() {
        return FormatType.JPG.toString();
    }
    
}
