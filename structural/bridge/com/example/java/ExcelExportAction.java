package structural.bridge.com.example.java;

public class ExcelExportAction implements ExportAction {

    @Override
    public void export() {
        System.out.println("From Excel Export action");
    }
}
