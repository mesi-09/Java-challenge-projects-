
package services;


import models.DiaryEntry;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

public class DiaryService {

    private static final Path ROOT = Path.of("DiaryEntries");

    public static List<DiaryEntry> loadAll() {
        try {
            if (!Files.exists(ROOT)) return List.of();

            return Files.list(ROOT)
                    .map(p -> new DiaryEntry(p.getFileName().toString(), p.toString()))
                    .collect(Collectors.toList());

        } catch (IOException e) {
            return List.of();
        }
    }

    public static List<String> search(String keyword) {
        return loadAll().stream()
                .map(DiaryEntry::toString)
                .filter(t -> t.toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}

