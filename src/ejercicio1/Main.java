package ejercicio1;

public class Main {
    public static void main(String[] args) {
       if (args.length == 0) {
           System.out.println("Please provide a directory path as an argument");
           return;
       }
       DirectoryLister DirectoriesContent = new DirectoryLister();
       DirectoriesContent.listDirectoriesContent("/Users/macbookpro/IdeaProjects/S1.05.Java_Utils/src");
    }
}