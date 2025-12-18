package LLD.multiformatprinter;

public enum FormatType {
    PDF(0),
    JAVA(1),
    TXT(2),
    JPG(3);

    private final int value;

    private FormatType(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
    
}
