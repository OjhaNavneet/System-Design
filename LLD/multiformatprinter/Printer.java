package LLD.multiformatprinter;

public class Printer {
    private final String model;
    public Printer(String model ){
        this.model = model;
    }

    public void print(PrintableDocument document){
        System.out.println("\n[Printer " + model + " Status: Starting Print Job]");
        document.print();
        System.out.println("[Printer " + model + " Status: Job Done]");
    }
}
