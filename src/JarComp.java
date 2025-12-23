public class JarComp implements ICompression {
    @Override
    public void compressFile(String fileName) {
        System.out.println("Compressing file: " + fileName + " in JAR format");

    }
}
