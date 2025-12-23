public class FormatInput {
    private final IFormat FormatStrategy;
    public FormatInput(IFormat FormatStrategy){
        this.FormatStrategy = FormatStrategy;
    }
    public void formatDocument(String content){
        FormatStrategy.format(content);
    }
}
