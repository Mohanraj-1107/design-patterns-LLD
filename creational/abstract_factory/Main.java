package creational.abstract_factory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String type=sc.next();
        switch (type) {
            case "macos":
                GUIFactory macFactory=new MacOSGUIFactory();
                Client client=new Client(macFactory);
                client.getTypes();
                break;
            case "windows":
                GUIFactory windowsFactory=new WindowsGUIFactory();
                Client client2=new Client(windowsFactory);
                client2.getTypes(); 
                break;
            default:
                break;
        }
    }
}
