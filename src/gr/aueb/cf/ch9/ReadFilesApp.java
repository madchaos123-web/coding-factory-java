package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReadFilesApp {
    static void main() {
        try{
            Path path = Path.of("C:/Users/m4dchaos/Desktop/Νέο Έγγραφο κειμένου (3).txt");
            for(String line : Files.readAllLines(path, StandardCharsets.UTF_8).toArray(new String[0])) {
                String[] words = line.split(" ");
                String firstname = words[0];
                String lastname = words[1];
                System.out.println(firstname + " " + lastname);
            }
        } catch (IOException e){
            System.out.println("Error while reading to file");
        }
    }

}
