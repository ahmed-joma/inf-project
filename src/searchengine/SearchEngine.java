package searchengine;

import it.unipv.datastructures.linkedlist.ListElement;
import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

    private InvertedIndex index;

    public SearchEngine(InvertedIndex index) {
        this.index = index;
    }

    public List<Integer> booleanSearch(String query) {
        List<Integer> resultDocs = new ArrayList<>();
        if (query == null || query.trim().isEmpty()) {
            return resultDocs;
        }

        // Normalize query to match indexing (lowercase)
        query = query.toLowerCase();

        String[] parts;
        boolean isAnd = false;

        if (query.contains(" AND ")) {
            parts = query.split(" AND ");
            isAnd = true;
        } else if (query.contains(" OR ")) {
            parts = query.split(" OR ");
            isAnd = false;
        } else {
            // Single term query
            parts = new String[]{query.trim()};
        }

        if (parts.length == 0) {
            return resultDocs;
        }

        List<it.unipv.datastructures.linkedlist.SortedLinkedList> postingLists = new ArrayList<>();
        for (String term : parts) {
            String normalizedTerm = term.trim().toLowerCase();
            TermElement termElem = index.getTermElement(normalizedTerm);
            if (termElem != null) {
                postingLists.add(termElem.getPostingList());
            } else if (isAnd) {
                // If AND query and one term is missing, result is empty
                return resultDocs;
            }
            // For OR, if a term is missing, we simply don't add its posting list
        }

        if (postingLists.isEmpty()) {
            return resultDocs;
        }

        it.unipv.datastructures.linkedlist.SortedLinkedList resultList = postingLists.get(0);
        for (int i = 1; i < postingLists.size(); i++) {
            if (isAnd) {
                resultList = intersect(resultList, postingLists.get(i));
            } else {
                resultList = union(resultList, postingLists.get(i));
            }
        }

        return convertToList(resultList);
    }

    /**
     * Intersects two SortedLinkedLists efficiently in O(N+M)
     * using the fact that both lists are sorted by docId ascending.
     */
    private it.unipv.datastructures.linkedlist.SortedLinkedList intersect(it.unipv.datastructures.linkedlist.SortedLinkedList l1, it.unipv.datastructures.linkedlist.SortedLinkedList l2) {
        it.unipv.datastructures.linkedlist.SortedLinkedList result = new it.unipv.datastructures.linkedlist.SortedLinkedList();
        if (l1 == null || l2 == null) return result;

        ListElement curr1 = l1.getHead();
        ListElement curr2 = l2.getHead();

        while (curr1 != null && curr2 != null) {
            if (curr1.getKey() == curr2.getKey()) {
                result.insert(new PostingElement(curr1.getKey()));
                curr1 = curr1.getNext();
                curr2 = curr2.getNext();
            } else if (curr1.getKey() < curr2.getKey()) {
                curr1 = curr1.getNext();
            } else {
                curr2 = curr2.getNext();
            }
        }

        return result;
    }

    /**
     * Unions two SortedLinkedLists.
     */
    private it.unipv.datastructures.linkedlist.SortedLinkedList union(it.unipv.datastructures.linkedlist.SortedLinkedList l1, it.unipv.datastructures.linkedlist.SortedLinkedList l2) {
        it.unipv.datastructures.linkedlist.SortedLinkedList result = new it.unipv.datastructures.linkedlist.SortedLinkedList();
        if (l1 == null && l2 == null) return result;
        
        ListElement curr1 = (l1 != null) ? l1.getHead() : null;
        ListElement curr2 = (l2 != null) ? l2.getHead() : null;

        while (curr1 != null && curr2 != null) {
            if (curr1.getKey() == curr2.getKey()) {
                result.insert(new PostingElement(curr1.getKey()));
                curr1 = curr1.getNext();
                curr2 = curr2.getNext();
            } else if (curr1.getKey() < curr2.getKey()) {
                result.insert(new PostingElement(curr1.getKey()));
                curr1 = curr1.getNext();
            } else {
                result.insert(new PostingElement(curr2.getKey()));
                curr2 = curr2.getNext();
            }
        }

        while (curr1 != null) {
            result.insert(new PostingElement(curr1.getKey()));
            curr1 = curr1.getNext();
        }

        while (curr2 != null) {
            result.insert(new PostingElement(curr2.getKey()));
            curr2 = curr2.getNext();
        }

        return result;
    }

    private List<Integer> convertToList(it.unipv.datastructures.linkedlist.SortedLinkedList list) {
        List<Integer> docIds = new ArrayList<>();
        if (list == null) return docIds;

        ListElement current = list.getHead();
        while (current != null) {
            docIds.add(current.getKey());
            current = current.getNext();
        }
        return docIds;
    }
}
