import java.io.File;
import java.io.IOException;

class FileHandler {
    FileHandler(String path) throws IOException {
        File f = new File(path);
        if (!f.exists()) throw new IOException("File not found: " + path);
    }
}

public class ExceptionPropagationConstructors {
    public static void main(String[] args) {
        try {
            new FileHandler("missing.txt");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
