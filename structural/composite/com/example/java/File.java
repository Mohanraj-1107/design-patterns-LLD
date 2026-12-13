package structural.composite.com.example.java;

public class File implements FileSystemItem {

    private int size;
    private String name;

    public File(int size,String name){
        this.size=size;
        this.name=name;
    }

    @Override
    public int getFileSize() {
        System.out.println("File Name : "+name+" File Size : "+size);
        return size;
    }

    @Override
    public void printStructure() {
        System.out.println("File Name : "+name+" File Size : "+size);
    }

    @Override
    public void delete() {
         System.out.println("Deleting file Name : "+name);
    }
}
