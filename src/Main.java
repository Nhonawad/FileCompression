import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  // create Scanner

        System.out.print("Enter the zip format: RAR/ZIP/JAR: ");
        String name = scanner.nextLine();
        CompressionIntf CompFileType = null;

        if (name.equalsIgnoreCase("RAR")) {
             CompFileType = new RarComp();
        } else if (name.equalsIgnoreCase("ZIP")) {
             CompFileType = new ZipComp();
        } else if (name.equalsIgnoreCase("JAR")) {
             CompFileType = new JarComp();
        } else {
            System.out.println("Invalid format selected.");
        }
        scanner.close();


        Compress c1 = new Compress(CompFileType);
        c1.compressFile("SampleFile.txt");

    }
}