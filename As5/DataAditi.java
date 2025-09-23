package As5;

import java.io.*;
class DataReader {
    public void readData() throws IOException {
        throw new IOException("Data not found");
    }
}
class DataProcessor {
    private DataReader reader = new DataReader();
    public void handleData() {
        try {
            reader.readData();
        } catch (IOException e) {
            System.out.println("Handled in DataProcessor: " + e.getMessage());
        }
    }

    public void propagateData() throws IOException {
        reader.readData();
    }
}
public class DataAditi {
    public static void main(String[] args) {
        DataProcessor dp = new DataProcessor();
        dp.handleData();
        try {
            dp.propagateData();
        } catch (IOException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}


