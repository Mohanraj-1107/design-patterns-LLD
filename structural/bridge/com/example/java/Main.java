package structural.bridge.com.example.java;

public class Main {
    public static void main(String[] args) {
        
        ExportAction pdfAction=new PDFExportAction();
        ExportAction csvAction=new CSVExportAction();
        ExportAction excelExportAction=new ExcelExportAction();

        Report salesPdfReport=new SalesReport(pdfAction);
        Report salesCsvReport=new SalesReport(csvAction);
        Report salesExcelReport=new SalesReport(excelExportAction);
        salesPdfReport.generateReport();
        salesCsvReport.generateReport();
        salesExcelReport.generateReport();

        Report employeePdfReport=new EmployeeReport(pdfAction);
        Report employeeCsvReport=new EmployeeReport(csvAction);
        Report employeeExcelReport=new EmployeeReport(excelExportAction);
        employeePdfReport.generateReport();
        employeeCsvReport.generateReport();
        employeeExcelReport.generateReport();

        Report inventoryPdfReport=new InventoryReport(pdfAction);
        Report inventoryCsvReport=new InventoryReport(csvAction);
        Report inventoryExcelReport=new InventoryReport(excelExportAction);
        inventoryPdfReport.generateReport();
        inventoryExcelReport.generateReport();
        inventoryCsvReport.generateReport();

    }
}
