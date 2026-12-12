package gr.aueb.cf.ch9;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class NioReadWrite {
    static void main() {
        Path source = Path.of("C:/Users/m4dchaos/Desktop/ΤΕΑΠ ΤΕΑΔ 2021 τελικό_061029_730c0038-3db0-4188-aac1-dc2e873fca00_b6db3637-cffd-4699-a1f7-142cbe1ae39d.pdf");
        Path target = Path.of("C:/Users/m4dchaos/Desktop/ΤΕΑΠ ΤΕΑΔ 2021 τελικό.pdf");
        try {
            binaryReadWrite(source,target);
        } catch (IOException e) {
            System.out.println("Error while writing to file");
        }



    }

    public static void textWriter(Path path) throws IOException {
        Files.createDirectories(path.getParent());
        Files.writeString(path, "Hello World", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static void textReader(Path path) throws IOException {
        String content = Files.readString(path, StandardCharsets.UTF_8);
        System.out.println(content);
    }

    public static void binaryReadWrite(Path source, Path target)  throws IOException {
        try(var sourceStream = Files.newInputStream(source);
            var targetStream = Files.newOutputStream(target)){
        sourceStream.transferTo(targetStream);
    } catch (IOException e) {
        System.out.println("Error while writing to file");}
    }
}

