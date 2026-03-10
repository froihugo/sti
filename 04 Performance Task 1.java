import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;

public class FileInfoProgram {

    public static void main(String[] args) {

        // Change this path when testing
        File file = new File("sample.txt");

        try {
            // 1. Retrieve absolute file path
            System.out.println("Absolute Path: " + file.getAbsolutePath());

            // 2. Check if file exists
            if (file.exists()) {

                System.out.println("File exists!");

                // Display file name
                System.out.println("File Name: " + file.getName());

                // Display parent directory
                System.out.println("Parent Directory: " + file.getParent());

                // Display file size
                System.out.println("File Size: " + file.length() + " bytes");

                // Display creation time
                BasicFileAttributes attr = Files.readAttributes(file.toPath(), BasicFileAttributes.class);
                System.out.println("Creation Time: " + attr.creationTime());

            } else {
                System.out.println("File does NOT exist.");
            }

        } catch (IOException e) {
            System.out.println("Error reading file attributes.");
        }
    }
}