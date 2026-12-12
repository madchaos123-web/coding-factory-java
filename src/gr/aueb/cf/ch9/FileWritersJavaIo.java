package gr.aueb.cf.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class FileWritersJavaIo {

    static void main() {

    }

    public static void writeFile(File file) {
        try (FileWriter fw = new FileWriter(file,StandardCharsets.UTF_8, true)) {
            fw.write("Hello World");
            fw.flush();

        }catch (IOException e){
            System.out.println("Error while writing to file" + e.getMessage());
        }
    }

    public static void bufferedWriter(File file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file,StandardCharsets.UTF_8, true))){
            bw.write("hello world");
            bw.flush();
        }catch (IOException e){
            System.out.println("Error while writing to file" + e.getMessage());
        }
    }

    public static void printWriter(File file) {
        try (PrintWriter pw = new PrintWriter(file, StandardCharsets.UTF_8)) {
            pw.printf("Hello World");
            pw.flush();
        } catch (IOException e){
            System.out.println("Error while writing to file" + e.getMessage());
        }
    }
    public static void printStream(File file) {
        try (PrintStream ps = new PrintStream(file, StandardCharsets.UTF_8)){
            ps.println("Hello World");
            ps.flush();

        }catch (IOException e){
            System.out.println("Error while writing to file" + e.getMessage());
        }
    }
}
