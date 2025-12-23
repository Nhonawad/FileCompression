public class Main {
    public static void main(String[] args) {

        FormatInput format;

        format = new FormatInput(new WordFormat());
        format.formatDocument("This is a sample document content.");

        format = new FormatInput(new PdfFormat());
        format.formatDocument("This is another sample document content.");
    }
}

