package structural.facade.com.example.java;

public class DeploymentFacade {

    BuildSystem buildSystem=new BuildSystem();
    TestSystem testSystem=new TestSystem();
    DeploySystem deploySystem=new DeploySystem();

    public boolean TriggerDeploymentWorkflow(String branch , String serverIp){
        //step1 : Build 
        boolean buildStatus=buildSystem.compileProject(branch);
        if(!buildStatus){
            System.out.println("Build failed Kindly check the logs : ");
            return false;
        }
        String artifact=buildSystem.getArtifactPath();

        //step2 : Testing
        boolean testingStatus=testSystem.initiateTesting(artifact);
        if(!testingStatus){
            System.err.println("Testing failed : Kindly check the logs once");
            return false;
        }

        //step 3 : Deployment
        boolean deployStatus=deploySystem.deployArtifact(artifact, serverIp);
        if(!deployStatus){
            System.err.println("Deployement failed ,Kindly check the server logs");
            return false;
        }

        return buildStatus && testingStatus && deployStatus;
    }
}
