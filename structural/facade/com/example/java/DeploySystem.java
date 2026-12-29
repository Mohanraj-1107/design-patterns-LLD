package structural.facade.com.example.java;

public class DeploySystem {
    
    public boolean deployArtifact(String artifactUrl,String serverAddress){
        System.out.println("Deployment initiated for server : "+serverAddress);
        try{
            //logic 
            System.out.println("Deployment Completed for server : "+serverAddress + " Artifact : "+artifactUrl);
            return true;
        }catch(Exception e){
            return false;
        }
    }
}
