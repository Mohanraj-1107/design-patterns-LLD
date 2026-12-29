package structural.facade.com.example.java;

public class BuildSystem {

    private String artifactPath=null;

    public boolean compileProject(String branch){
        System.out.println("Build Started for branch : "+branch);
        try{
            //build generation logic
            System.out.println("Compilation in progress : ");
            System.out.println("Build completed");
            artifactPath="https://ghrc:test.com";
        }catch(Exception e){
            return false;
        }
        return true;
    }

    public String getArtifactPath(){
        return artifactPath;
    }
}
