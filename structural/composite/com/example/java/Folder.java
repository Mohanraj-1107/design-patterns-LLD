package structural.composite.com.example.java;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem{
    
    private String folderName;
    List<FileSystemItem> items=new ArrayList<>();

    public Folder(String folderName){
        this.folderName=folderName;
    }

    @Override
    public int getFileSize() {
        int total=0;
        for(FileSystemItem item:items){
            total=total+item.getFileSize();
        }
        System.out.println("Total size of folder : "+folderName+" Size : "+total);
        return total;
    }

    @Override
    public void printStructure() {
        System.out.println("Folder : "+this.folderName);
        for(FileSystemItem item:items){
            item.printStructure();
        }
    }

    @Override
    public void delete() {
        for(FileSystemItem item:items){
            item.delete();
        }
        items.clear();
        System.out.println("Deleting folder : "+this.folderName);
    }

    public void addFileSystemItem(FileSystemItem item){
        items.add(item);
    }
}
