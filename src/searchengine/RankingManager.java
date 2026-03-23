package searchengine;

import it.unipv.datastructures.linkedlist.ListElement;
import java.util.*;

public class RankingManager {

    private InvertedIndex index;

    public RankingManager(InvertedIndex index) {
        this.index = index;
    }

    public List<RankingResult> calculateTFIDF(String query, List<Integer> retrievedDocs, Map<Integer, Document> documentMap) {
        List<RankingResult> rankedResults = new ArrayList<>();
        
        if (retrievedDocs == null || retrievedDocs.isEmpty()) {
            return rankedResults;
        }

        int N = index.getTotalDocuments();
        Map<Integer, Double> docScores = new HashMap<>();
        for (Integer docId : retrievedDocs) {
            docScores.put(docId, 0.0);
        }

        String[] parts;
        if (query.contains(" AND ")) {
            parts = query.split(" AND ");
        } else if (query.contains(" OR ")) {
            parts = query.split(" OR ");
        } else {
            parts = new String[]{query.trim()};
        }

        for (String termStr : parts) {
            String term = termStr.trim().toLowerCase();
            TermElement termElement = index.getTermElement(term);
            if (termElement == null) continue;

            int df = 0;
            ListElement curr = termElement.getPostingList().getHead();
            while (curr != null) {
                df++;
                curr = curr.getNext();
            }

            if (df == 0) continue;

            double idf = Math.log10((double) N / df);

            curr = termElement.getPostingList().getHead();
            while (curr != null) {
                int docId = curr.getKey();
                if (docScores.containsKey(docId)) {
                    PostingElement pe = (PostingElement) curr;
                    Document doc = documentMap.get(docId);
                    if (doc != null && doc.getLength() > 0) {
                        double tf = (double) pe.getTF() / doc.getLength();
                        double tfIdf = tf * idf;
                        docScores.put(docId, docScores.get(docId) + tfIdf);
                    }
                }
                curr = curr.getNext();
            }
        }

        for (Map.Entry<Integer, Double> entry : docScores.entrySet()) {
            Document doc = documentMap.get(entry.getKey());
            if (doc != null) {
                rankedResults.add(new RankingResult(doc, entry.getValue()));
            }
        }

        Collections.sort(rankedResults);
        return rankedResults;
    }
}
