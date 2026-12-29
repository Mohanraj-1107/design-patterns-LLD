package structural.facade.com.example.java;

public class Main {
    public static void main(String[] args) {
        DeploymentFacade facade=new DeploymentFacade();
        boolean status1=facade.TriggerDeploymentWorkflow("master","10.20.40.10");
        String msg=status1?"Completed":"Failed";
        System.out.println("Deployment workflow status : "+msg);

        System.out.println("-----------------------");

        boolean status2=facade.TriggerDeploymentWorkflow("main", "10.20.40.11");
        msg=status2?"Completed":"Failed";
        System.out.println("Deployment workflow status : "+msg);
    }
}
