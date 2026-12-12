package gr.aueb.cf.ch9;

import jdk.swing.interop.SwingInterOpUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Demostrates the usage of java.io package.
 */
public class FileReadersJavaIo {

    static void main() {
        File file = new File("C:/Users/m4dchaos/Desktop/ge.txt");
        try {
            fileReader(file);
        } catch (IOException e) {
            System.out.println("IOException");
        }


    }

    public static void fileReader(File file) throws IOException {
        try (FileReader fr = new FileReader(file, StandardCharsets.UTF_8)) {
            int ord = 0;

            while ((ord = fr.read()) != -1) {
                System.out.print((char) ord);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
            throw e;

        }

    }

    public static void bufferedReader(File file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file, StandardCharsets.UTF_8))) {
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
    public static void scannerReader(File file) {
        try (Scanner sc = new Scanner(file, StandardCharsets.UTF_8)) {
            while (sc.hasNext()) {
                String line = sc.nextLine();
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}

