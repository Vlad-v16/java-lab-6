package io;

import model.Identifiable;
import repo.RecordRepository;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FileRecordLoader {

    public static <K, T extends Identifiable<K>> int loadInto(
            Path path,
            LineParser<T> parser,
            RecordRepository<K, T> repository) throws IOException {
        int dataRows = 0;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (header == null) {
                return 0;
            }
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                dataRows++;
                T record = parser.parse(line);
                repository.save(record);
            }
        }
        return dataRows;
    }
}