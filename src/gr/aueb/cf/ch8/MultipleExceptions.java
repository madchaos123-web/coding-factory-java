package gr.aueb.cf.ch8;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class MultipleExceptions {
    static void main() {

        File file = new File("C:\\Users\\user\\Desktop\\test.txt");
        char ch = ' ';

        try(Scanner input = new Scanner(file)) {
            ch = (char) System.in.read();

        }catch (FileNotFoundException fnfe){
            System.out.println("File not found");
        }catch (IOException ioee) {
            System.out.println("I/O Error");
        }
    }
}
