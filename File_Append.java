package pi;

import java.io.FileWriter;

public class File_Append {
    public static void main(String[] args) {
        String data = " This is appended data";

        try {
        FileWriter output = new FileWriter("D:\\JAVA Task\\Task1\\example1.txt", true); // 'true' for append mode existing file
            output.write(data);
            System.out.println("Data appended to file successfully.");
            output.close();
        } catch (Exception e) {
            System.out.println("File append error");
        }
    }
}
