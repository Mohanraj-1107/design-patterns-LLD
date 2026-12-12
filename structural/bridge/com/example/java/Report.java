package structural.bridge.com.example.java;

public abstract class Report {

    protected ExportAction action;

    public Report(ExportAction action){
        this.action=action;
    } 

    public void generateReport(){
        System.out.println("Generating report");
        action.export();
    }
}
