package com.example.imports;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class CsvProfileImporter implements ProfileImporter {
    private final NaiveCsvReader csvReader;
    private final ProfileService profileService;
    public CsvProfileImporter(NaiveCsvReader csvReader, ProfileService profileService) {
        this.csvReader = Objects.requireNonNull(csvReader, "csvReader");
        this.profileService = Objects.requireNonNull(profileService, "profileService");
    }
    public int importFrom(Path csvFile) {
        Objects.requireNonNull(csvFile, "csvFile");
        List<String[]> rows = csvReader.read(csvFile);
        int successCount = 0;
        for (int i = 0; i < rows.size(); i++) {
            String[] row = rows.get(i);
            if (row.length < 3 || row[0] == null || row[0].isEmpty() || row[1] == null || row[1].isEmpty()) {
                System.out.println("Skipped invalid row " + (i + 1) + ": missing id or email");
                continue;
            }
            String id = row[0].trim();
            String email = row[1].trim();
            String displayName = row[2] != null ? row[2].trim() : "";
            try {
                profileService.createProfile(id, email, displayName);
                successCount++;
            } catch (IllegalArgumentException e) {
                System.out.println("Skipped invalid row " + (i + 1) + ": " + e.getMessage());
            }
        }
        return successCount;
    }
}