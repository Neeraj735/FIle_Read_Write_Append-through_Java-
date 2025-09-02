package pi;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class File_Handling {
    public static void main(String[] args) {
        // 1. Create the file if it does not exist
        // -------------------------------------------------
        // This block checks if the file exists. If not, it creates the file.
        File myFile = new File("D:\\JAVA Task\\Task1\\example1.txt");
        try {
            if (myFile.createNewFile()) {
                System.out.println("File created: " + myFile.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while creating the file.");
            e.printStackTrace();
        }

        // 2. Write data to the file (overwrites existing content)
        // -------------------------------------------------
        // This block writes initial data to the file, replacing any existing content.
        String data = "101, Neeraj Singh, Lucknow, Uttar Pradesh, India";
        try {
            FileWriter output = new FileWriter(myFile);
            output.write(data);
            System.out.println("Data written to file successfully.");
            output.close();
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }

        // 3. Read and display the file content
        // -------------------------------------------------
        // This block reads the content of the file and prints it to the console.
        char[] readBuffer = new char[200];
        try {
            FileReader input = new FileReader(myFile);
            int charsRead = input.read(readBuffer);
            input.close();

            if (charsRead != -1) {
                System.out.println("Data read from file:");
                System.out.println(new String(readBuffer, 0, charsRead));
            } else {
                System.out.println("No data found in the file.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }

        // 4. Append data to the file
        // -------------------------------------------------
        // This block appends additional data to the file without removing existing content.
        String appendData = " This is appended data";
        try {
            FileWriter output = new FileWriter(myFile, true); // true for append mode
            output.write(appendData);
            System.out.println("Data appended to file successfully.");
            output.close();
        } catch (IOException e) {
            System.out.println("File append error");
            e.printStackTrace();
        }

        // 5. Read and display the file content again after appending
        // -------------------------------------------------
        // This block reads the updated content of the file and prints it to the console.
        char[] readBuffer2 = new char[300];
        try {
            FileReader input = new FileReader(myFile);
            int charsRead = input.read(readBuffer2);
            input.close();

            if (charsRead != -1) {
                System.out.println("Data read from file after append:");
                System.out.println(new String(readBuffer2, 0, charsRead));
            } else {
                System.out.println("No data found in the file.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file after append.");
            e.printStackTrace();
        }
    }
}