public class WordFormat implements IFormat {
    @Override
    public void format(String content) {
        System.out.println("Generating Word document with content: " + content);
    }
}
