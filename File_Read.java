package pi;

import java.io.FileReader;
import java.io.IOException;

public class File_Read {
    public static void main(String[] args) {
        char[] data = new char[100];

        try {
            FileReader input = new FileReader("D:\\JAVA Task\\Task1\\example1.txt");
            int charsRead = input.read(data);
            input.close();

            if (charsRead != -1) {
                System.out.println("Data read from file:");
                System.out.println(new String(data, 0, charsRead));
            } else {
                System.out.println("No data found in the file.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
