package structural.composite.filemanagement;

public class BinaryFile extends File{
    private long size;

    public BinaryFile(String name,long size) {
        super(name);
        this.size = size;
    }

    @Override
    public void ls() {
        System.out.println(getName()+"\t"+size);
    }

    @Override
    public void addFile(File file) {
         throw new UnsupportedOperationException("cannot add file to leaf node");
    }

    @Override
    public File[] getFiles() {
        throw new UnsupportedOperationException("cannot get file to leaf node");
    }

    @Override
    public boolean removeFile(File file) {
        throw new UnsupportedOperationException("cannot remove file from leaf node");
    }
}
