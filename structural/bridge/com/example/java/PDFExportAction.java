package structural.bridge.com.example.java;

public class PDFExportAction implements ExportAction{

    @Override
    public void export() {
        System.out.println("From PDF export action");
    }
    
}
