# Java File Handling Example

This project demonstrates basic file handling operations in Java, including creating, writing, reading, and appending to a file, all in a single program.

## Steps Performed

1. **Create a File**
   - Checks if `example1.txt` exists in `D:\JAVA Task\Task1`.
   - If not, creates the file.

2. **Write to the File**
   - Writes the string `101, Neeraj Singh, Lucknow, Uttar Pradesh, India` to the file.
   - This overwrites any existing content.

3. **Read from the File**
   - Reads and displays the current content of the file.

4. **Append to the File**
   - Appends the string ` This is appended data` to the end of the file.

5. **Read from the File Again**
   - Reads and displays the updated content of the file after appending.

## How to Run


1. **Compile the code:**
   ```sh
   javac -d . File_Handling_All.java
   ```

2. **Run the program:**
   ```sh
   java pi.File_Handling_All
   ```

## File Structure

- `File_Handling_All.java` — Main Java file containing all file handling operations.
- The file operated on is: `D:\JAVA Task\Task1\example1.txt`


## Output Example

```
File created: example1.txt
Data written to file successfully.
Data read from file:
101, Neeraj Singh, Lucknow, Uttar Pradesh, India
Data appended to file successfully.
Data read from file after append:
101, Neeraj Singh, Lucknow, Uttar Pradesh, India This is appended data
```

---

**Note:**  
- Make sure the directory `D:\JAVA Task\Task1` exists before running the program.
- The program will create `example1.txt` if it