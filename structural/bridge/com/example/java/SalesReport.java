package structural.bridge.com.example.java;

public class SalesReport extends Report {

    public SalesReport(ExportAction action) {
        super(action);
    }

    @Override
    public void generateReport(){
        System.out.println("Sales Report : Generating report ");
        action.export();
    }
}
