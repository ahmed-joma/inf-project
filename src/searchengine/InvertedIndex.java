package searchengine;

import it.unipv.datastructures.hashtable.HashTable;
import it.unipv.datastructures.linkedlist.ListElement;

import java.util.List;

public class InvertedIndex {

    private HashTable dictionary;
    private int totalDocuments;

    public InvertedIndex() {
        this.dictionary = new HashTable();
        this.totalDocuments = 0;
    }

    public void addDocument(int docId, String content) {
        if (content == null || content.trim().isEmpty()) return;

        TextProcessor textProcessor = new TextProcessor();
        List<String> words = textProcessor.processText(content);
        if (words.isEmpty()) return;

        totalDocuments++;

        for (String word : words) {
            int hashKey = Math.abs(word.hashCode());
            
            // Search if term already exists in dictionary
            ListElement element = dictionary.search(hashKey);
            TermElement termElement;
            
            if (element == null) {
                // New term
                termElement = new TermElement(word);
                dictionary.insert(termElement);
            } else {
                // We might have collisions, but in this simplified version we assume no collisions for same hash
                termElement = (TermElement) element;
            }

            // Search if current document already exists in the posting list for this term
            ListElement postingListElem = termElement.getPostingList().search(docId);
            
            if (postingListElem == null) {
                // New document for this term
                PostingElement newPosting = new PostingElement(docId);
                termElement.getPostingList().insert(newPosting);
            } else {
                // Document already exists, just increment Term Frequency
                ((PostingElement) postingListElem).incrementTF();
            }
        }
    }

    public TermElement getTermElement(String term) {
        int hashKey = Math.abs(term.hashCode());
        ListElement element = dictionary.search(hashKey);
        
        if (element != null && element instanceof TermElement) {
            TermElement termElement = (TermElement) element;
            if (termElement.getTerm().equals(term)) {
                return termElement;
            }
        }
        return null;
    }

    public int getTotalDocuments() {
        return totalDocuments;
    }
}
