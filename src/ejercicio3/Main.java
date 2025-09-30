package ejercicio3;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Directory_tree.txt"))){
           DirectoryTreeToFile.listDirectoryTreeToFile(new File("C:\\example"), "", writer);
        }
    }
}
