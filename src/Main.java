import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the zip format: RAR/ZIP/JAR: ");
        String name = scanner.nextLine();
        ICompression compFileType = null;

        if (name.equalsIgnoreCase("RAR")) {
             compFileType = new RarComp();
        } else if (name.equalsIgnoreCase("ZIP")) {
             compFileType = new ZipComp();
        } else if (name.equalsIgnoreCase("JAR")) {
             compFileType = new JarComp();
        } else {
            System.out.println("Invalid format selected.");
        }
        scanner.close();


        Compress fileType = new Compress(compFileType);
        fileType.compressFile("SampleFile.txt");
        System.out.println("Compression completed.");

    }
}