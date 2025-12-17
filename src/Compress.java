public class Compress {
    private final CompressionIntf compressionStrategy;
    public Compress(CompressionIntf compressionStrategy){
        this.compressionStrategy = compressionStrategy;
    }
    public void compressFile(String fileName){
        compressionStrategy.compressFile(fileName);
    }

}
