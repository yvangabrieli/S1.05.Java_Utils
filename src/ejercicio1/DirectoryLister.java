package ejercicio1;

import java.io.File;
import java.util.Arrays;

public class DirectoryLister {
    public void listDirectoriesContent(String Path ) {
        File dir = new File(Path);
        if  (!dir.exists() || !dir.isDirectory()) {
            throw new IllegalArgumentException("The directory does not exist in the system.");
        }
        File[] files = dir.listFiles();
        if (files == null) return; // listFiles() can return null if an I/O error occurs or dir is not a directory

        Arrays.sort(files); // sort alphabetically

        for (File f : files) {
            System.out.println(f.getName());
        }
    }
}
