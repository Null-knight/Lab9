import java.io.*;
import java.util.Scanner;

public class StudentFileDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Taking student details
            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            sc.nextLine();
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            // Writing to file
            FileWriter fw = new FileWriter(fileName, true);
            fw.write("Roll No: " + roll + "\n");
            fw.write("Name: " + name + "\n");
            fw.write("Subject: " + subject + "\n");
            fw.write("Marks: " + marks + "\n");
            fw.write("----------------------\n");
            fw.close();

            // Reading file
            System.out.println("\nDisplaying file content:");
            FileReader fr = new FileReader(fileName);
            int ch;
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            fr.close();

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
}