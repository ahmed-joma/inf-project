package searchengine;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Crawler {
    
    public List<Document> crawl(String directoryPath) {
        List<Document> documents = new ArrayList<>();
        File dir = new File(directoryPath);
        
        if (!dir.exists() || !dir.isDirectory()) {
            System.err.println("Invalid directory: " + directoryPath);
            return documents;
        }

        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));
        if (files == null) return documents;

        int docId = 1;
        for (File file : files) {
            try {
                String content = new String(Files.readAllBytes(file.toPath()));
                documents.add(new Document(docId++, file.getName(), content));
            } catch (IOException e) {
                System.err.println("Error reading file: " + file.getName());
            }
        }
        return documents;
    }
}
