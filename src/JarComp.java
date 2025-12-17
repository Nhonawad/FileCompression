public class JarComp implements CompressionIntf{
    @Override
    public void compressFile(String fileName) {
        System.out.println("Compressing file: " + fileName + " in JAR format");

    }
}
