/*WAP to create dir NIO_Dir and inside it file readme.txt and add some contents and print it.*/
import java.io.*;
import java.nio.file.*;
import java.util.List;
public class NioCreateDirFileDemo {
    public static void main(String[] args) throws IOException {
        // Create NIO_Dir/readme.txt
        Path dirPath = Paths.get("NIO_Dir");
        if (Files.notExists(dirPath)) {
            Files.createDirectory(dirPath);
        }
        Path filePath = dirPath.resolve("readme.txt");	//dir/file by resolve()
        if (Files.notExists(filePath)) {
            Files.createFile(filePath);
        }
        System.out.println("Directory and file created successfully");
		// Write to file
		Path path = Paths.get("NIO_Dir/readme.txt");
        Files.write(path, "Hello from Java NIO".getBytes());	//StandardOpenOption.APPEND ->add content

        // Read from file
        List<String> lines = Files.readAllLines(path);
        for (String line : lines) {
            System.out.println(line);
        }
    }
}