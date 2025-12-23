public class PdfFormat implements IFormat {
    @Override
    public void format(String content) {
        System.out.println("Generating PDF document with content: " + content);
    }
}
