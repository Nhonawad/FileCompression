public class ZipComp implements ICompression {
    @Override
    public void compressFile(String fileName) {
        System.out.println("Compressing file: " + fileName + " in ZIP format");
    }
}
