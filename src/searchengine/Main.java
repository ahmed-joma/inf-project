package searchengine;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Starting Search Engine...");

        // 1. Crawl documents
        Crawler crawler = new Crawler();
        String corpusPath = "corpus"; // Ensure this directory exists relative to the project root
        System.out.println("Crawling documents from /" + corpusPath + "...");
        List<Document> documents = crawler.crawl(corpusPath);
        
        if (documents.isEmpty()) {
            System.err.println("No documents found in the corpus directory. Please add .txt files to /" + corpusPath);
            return;
        }

        Map<Integer, Document> documentMap = new HashMap<>();
        for (Document doc : documents) {
            documentMap.put(doc.getId(), doc);
        }
        System.out.println("Crawled " + documents.size() + " documents.");

        // 2. Build Inverted Index
        System.out.println("Building Inverted Index...");
        InvertedIndex index = new InvertedIndex();
        TextProcessor textProcessor = new TextProcessor();

        for (Document doc : documents) {
            List<String> words = textProcessor.processText(doc.getContent());
            doc.setLength(words.size());
            index.addDocument(doc.getId(), doc.getContent());
        }
        System.out.println("Index built with " + index.getTotalDocuments() + " documents.");

        // 3. Initialize Search and Ranking Managers
        SearchEngine searchEngine = new SearchEngine(index);
        RankingManager rankingManager = new RankingManager(index);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nEnter search query (or 'quit' to exit): ");
            String query = scanner.nextLine();

            if (query.trim().equalsIgnoreCase("quit")) {
                break;
            }

            // 4. Retrieve documents using Boolean Search
            List<Integer> retrievedDocIds = searchEngine.booleanSearch(query);

            if (retrievedDocIds.isEmpty()) {
                System.out.println("No documents found matching the query.");
                continue;
            }

            // 5. Rank documents using TF-IDF
            List<RankingResult> rankedResults = rankingManager.calculateTFIDF(query, retrievedDocIds, documentMap);

            System.out.println("\nTop Results for '" + query + "':");
            for (int i = 0; i < rankedResults.size(); i++) {
                System.out.println((i + 1) + ". " + rankedResults.get(i).toString());
            }
        }

        scanner.close();
        System.out.println("Search Engine terminated.");
    }
}
