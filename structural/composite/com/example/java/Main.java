package structural.composite.com.example.java;

public class Main {
    public static void main(String[] args) {

        Folder folder1=new Folder("Folder1");
        FileSystemItem file1=new File(10,"file1");
        FileSystemItem file2=new File(20,"file2");
        FileSystemItem file3=new File(30,"file3");
        file1.getFileSize();
        folder1.addFileSystemItem(file1);
        folder1.addFileSystemItem(file2);
        folder1.addFileSystemItem(file3);
        folder1.printStructure();
        folder1.getFileSize();

        Folder folder2=new Folder("Folder1");
        FileSystemItem file4=new File(10,"file4");
        FileSystemItem file5=new File(20,"file5");
        FileSystemItem file6=new File(30,"file6");
        folder2.addFileSystemItem(file4);
        folder2.addFileSystemItem(file5);
        folder2.addFileSystemItem(file6);
        folder2.printStructure();
        folder2.getFileSize();
        folder2.delete();
    }
}