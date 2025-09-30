package ejercicio3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;

public class DirectoryTreeToFile {

    public static void listDirectoryTreeToFile(File directory, String indent, BufferedWriter writer) throws IOException {
        if (directory.isDirectory()) {
            File[] files = directory.listFiles();
            if (files != null) {
                Arrays.sort(files);
                for (File file : files) {
                    String type = file.isDirectory() ? "directory" : "file";
                    String lastModified = new SimpleDateFormat("yyyy-MM-dd - HH:mm:ss").format(file.lastModified());
                    writer.write(indent + file.getName() + " - " + type + " - " + lastModified + "/n");
                    if (file.isDirectory()) {
                        listDirectoryTreeToFile(file, indent + "  ", writer);
                    }
                }
            }
        }
    }
}
