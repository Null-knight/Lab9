import java.io.*;
import java.util.Scanner;

public class FileCopyDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter source file name: ");
            String source = sc.nextLine();

            System.out.print("Enter destination file name: ");
            String dest = sc.nextLine();

            // Character Stream Copy
            FileReader fr = new FileReader(source);
            FileWriter fw = new FileWriter(dest);
            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);
            }
            fr.close();
            fw.close();

            // Byte Stream Copy (for binary)
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(dest);
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
            fis.close();
            fos.close();

            System.out.println("File Copied");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}