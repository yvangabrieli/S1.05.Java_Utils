package ejercicio2;

import java.io.File;
import java.util.ArrayList;
import java.text.SimpleDateFormat;
import java.util.Arrays;

public class DirectoryTreeLister {
    public static void listDirectoryTree(File dir, String indent) {
        if (!dir.exists()) {
            System.out.println("Invalid directory: " + dir.getAbsolutePath());
            //throw new IllegalArgumentException("The directory does not exist in the system.");
            return;
        }
            File[] files = dir.listFiles();
            if (files == null || files.length == 0) return;

            // Sort into and Alphabetical order
        Arrays.sort(files);
                for (File file : files) {
                    String type = file.isDirectory() ? "dir" : "file";
                    String lastModified = new SimpleDateFormat("dd/MM/yyyy - HH:mm:ss").format(file.lastModified());
                    System.out.println(indent + file.getName() + " - " + type + " - " + lastModified);
                    listDirectoryTree(file, indent + "  ");
                }
            }
        }

