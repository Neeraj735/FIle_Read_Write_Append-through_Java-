package pi;

import java.io.FileWriter;
import java.io.IOException;

public class File_Write {
    public static void main(String[] args) {
        String data = "101, Neeraj Singh, Lucknow, Uttar Pradesh, India";

        try {
            FileWriter output = new FileWriter("D:\\JAVA Task\\Task1\\example1.txt");
            output.write(data);
            System.out.println("Data written to file successfully.");
            output.close();
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }
}
