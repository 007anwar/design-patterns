package structural.composite.filemanagement;

public class Client {
    public static void main(String[] args) {
         createTreeOne().ls();
         createThreeTwo().ls();
    }

    private static File createTreeOne()
    {
     File file1=new BinaryFile("file1",100);
        Directory dir1 = new Directory("dir1");
        dir1.addFile(file1);
        BinaryFile file2 = new BinaryFile("file2", 2000);
        BinaryFile file3 = new BinaryFile("file3", 150);
        Directory dir2 = new Directory("dir2");
        dir2.addFile(file2);
        dir2.addFile(file3);
        dir2.addFile(dir1);
        return dir2;
    }

    private static File createThreeTwo()
    {
        return new BinaryFile("Another file",200);
    }
}
