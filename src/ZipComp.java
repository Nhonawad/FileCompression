public class ZipComp implements CompressionIntf{
    @Override
    public void compressFile(String fileName) {
        System.out.println("Compressing file: " + fileName + " in ZIP format");
    }
}
