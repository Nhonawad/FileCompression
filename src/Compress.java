public class Compress {
    private final ICompression compressionStrategy;
    public Compress(ICompression compressionStrategy){
        this.compressionStrategy = compressionStrategy;
    }
    public void compressFile(String fileName){
        compressionStrategy.compressFile(fileName);
    }

}
