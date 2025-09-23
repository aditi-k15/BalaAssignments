package As5;

import java.io.*;
class SimpleFileReader {
    public void readFile(String filename) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(filename));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                    System.out.println("File closed.");
                }
            } catch (IOException e) {
                System.out.println("Error closing file.");
            }
        }
    }
}

public class FileReaderAditi {
    public static void main(String[] args) {
        SimpleFileReader reader = new SimpleFileReader();
        reader.readFile("test.txt");
        reader.readFile("nofile.txt");
    }
}

