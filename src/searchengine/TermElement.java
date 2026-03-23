package searchengine;

import it.unipv.datastructures.linkedlist.ListElement;
import it.unipv.datastructures.linkedlist.SortedLinkedList;

public class TermElement extends ListElement {
    
    private String term;
    private SortedLinkedList postingList;

    public TermElement(String term) {
        super(Math.abs(term.hashCode())); // Use hashcode as the integer key for HashTable
        this.term = term;
        this.postingList = new SortedLinkedList();
    }

    public String getTerm() {
        return term;
    }

    public SortedLinkedList getPostingList() {
        return postingList;
    }
}
