# Java File Utilities Exercises

## 📄 Description - Statement of the Exercise

This repository contains a set of Java exercises designed to practice file system operations, text file handling, and object serialization.  
All exercises must be executed from the command line, not only from the IDE.  

- # Navigate to project root
cd /Users/macbookpro/IdeaProjects/S1.05.Java_Utils

# --------------------------
- **Exercise 1**: Create a class that lists alphabetically the contents of a directory received as a parameter.
  - javac -d out src/ejercicio1/DirectoryLister.java src/ejercicio1/Main.java
  - java -cp out ejercicio1.Main src

- **Exercise 2**: Extend the previous class to list a full directory tree recursively, showing each item alphabetically, marking it as directory (D) or file (F), and printing its last modified date.
  - javac -d out src/ejercicio2/DirectoryTreeLister.java src/ejercicio2/Main.java
  - java -cp out ejercicio2.Main src

- **Exercise 3**: Modify the program to save the directory tree output into a TXT file instead of printing it.
  - javac -d out src/ejercicio3/DirectoryTreeToFile.java src/ejercicio3/Main.java
  - java -cp out ejercicio3.Main src
    
- **Exercise 4**: Add functionality to read any TXT file and display its content in the console.
  - javac -d out src/ejercicio4/ReadTextFile.java src/ejercicio4/Main.java
  - java -cp out ejercicio4.Main directory_tree.txt
    
- **Exercise 5**: Implement serialization of a Java object into a `.ser` file, and then deserialize it back into memory.
  - javac -d out src/ejercicio5/SerializeDemo.java
  - java -cp out ejercicio5.SerializeDemo


## 💻 Technologies Used

- Java SE (tested with OpenJDK 24)  
- JDK (Java Development Kit)  
- Eclipse or IntelliJ IDEA (for development)  

## 📋 Requirements

- Java JDK installed and configured (`JAVA_HOME` must point to your JDK installation).  
- Access to the system terminal/command line.  
- Use of relative paths (no absolute paths in code).  
- Use of `File.separator` for portability across operating systems.  

## 🛠️ Installation

1. Clone the repository:  
```bash
git clone https://github.com/yvangabrieli/S1.04.Java_Utils
```
