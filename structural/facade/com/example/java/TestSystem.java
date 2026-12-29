package structural.facade.com.example.java;

public class TestSystem {
    
    public boolean runUnitTest(String artifact){
        System.out.println("Running unit tests for artifact : "+artifact);
        try{
            //testing logic
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public boolean runIntegrationTest(String artifact){
        System.out.println("Running integration tests for artifact : "+artifact);
        try{
            //logic
            return true;
        }catch(Exception e){
            return false;
        }
    }

    public boolean initiateTesting(String artifact){
        return runUnitTest(artifact) && runIntegrationTest(artifact);
    }
}
