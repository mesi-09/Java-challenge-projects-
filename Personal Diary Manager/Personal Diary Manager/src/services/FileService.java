
package services;


import java.io.IOException;
import java.nio.file.*;

public class FileService {

    private static final Path ROOT = Path.of("DiaryEntries");

    public static void saveEntry(String title, String content) throws IOException {
        if (!Files.exists(ROOT)) Files.createDirectories(ROOT);
        Files.writeString(ROOT.resolve(title + ".html"), content);
    }
}
