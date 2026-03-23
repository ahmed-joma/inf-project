package searchengine;

import it.unipv.datastructures.linkedlist.ListElement;

public class PostingElement extends ListElement {
    
    // docId is stored as key in the parent ListElement
    private int termFrequency;

    public PostingElement(int docId) {
        super(docId);
        this.termFrequency = 1; // initial occurrence
    }

    public void incrementTF() {
        this.termFrequency++;
    }

    public int getTF() {
        return termFrequency;
    }
}
