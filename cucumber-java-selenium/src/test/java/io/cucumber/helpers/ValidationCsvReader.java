package io.cucumber.helpers;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;

public class ValidationCsvReader {

    public LinkedList<LinkedList<String>> read(String resourcePath)
            throws IOException {

        try (InputStream input = ValidationCsvReader.class
                .getClassLoader()
                .getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IOException("CSV resource not found: " + resourcePath);
            }

            LinkedList<LinkedList<String>> table = new LinkedList<>();

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(input, StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    if (!line.trim().isEmpty()) {
                        table.add(readRow(line));
                    }
                }
            }

            return table;
        }
    }

    private LinkedList<String> readRow(String line) {
        LinkedList<String> row = new LinkedList<>();

        String[] values = line.split(",", -1);
        for (String value : values) {
            row.add(value.trim());
        }

        return row;
    }
}
