import java.io.*;

public class CompareBinaryFiles {
    public static void main(String[] args) {
        String ROHIT_SUBJECT_MARKS = "file1.bin";   
        String NONE = "file2.bin";

        try {
            FileInputStream fis1 = new FileInputStream(ROHIT_SUBJECT_MARKS);
            FileInputStream fis2 = new FileInputStream(NONE);

            int b1, b2;
            int position = 1;
            boolean equal = true;

            while (true) {
                b1 = fis1.read();
                b2 = fis2.read();

                if (b1 != b2) {
                    equal = false;
                    System.out.println("Two files are not equal: byte position at which two files differ is " + position);
                    break;
                }

                if (b1 == -1 && b2 == -1) {
                    break;
                }

                position++;
            }

            if (equal) {
                System.out.println("Two files are equal");
            }

            fis1.close();
            fis2.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}