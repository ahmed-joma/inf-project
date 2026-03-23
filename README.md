# Mini Boolean Retrieval Information System

## Overview

This project implements a Mini Boolean Retrieval Information System, i.e., a simple search engine for a small collection of text documents.

The system:

- Builds a standard inverted index over a set of `.txt` files stored in the `corpus` folder.
- Applies basic linguistic preprocessing (normalization, tokenization, stop word removal).
- Supports Boolean queries (`AND` / `OR`) over terms.
- Ranks retrieved documents using the TF‑IDF weighting scheme.
- Provides a simple command-line interface for interactive querying.

---

## Project Structure

- `src/searchengine/`
  - `Main.java` – entry point of the application; handles indexing and interactive query loop.
  - `Crawler.java` – loads all `.txt` files from the `corpus` directory and creates `Document` objects.
  - `Document.java` – represents a document (id, name, content, length).
  - `TextProcessor.java` – performs linguistic preprocessing:
    - lowercase normalization
    - punctuation removal
    - stop word removal
  - `InvertedIndex.java` – builds and stores the inverted index:
    - dictionary using a hash table
    - posting lists for each term
  - `TermElement.java` – represents a term in the dictionary and its posting list.
  - `PostingElement.java` – represents a posting (document id + term frequency).
  - `SearchEngine.java` – performs Boolean retrieval over the inverted index (AND / OR, multi-term queries).
  - `RankingManager.java` – computes TF‑IDF scores and ranks retrieved documents.
  - `RankingResult.java` – stores a document and its final score.

- `src/it/unipv/datastructures/`
  - `linkedlist/` – `ListElement`, `LinkedList`, `SortedLinkedList` used for posting lists.
  - `hashtable/` – `HashTable` used as the dictionary for terms.
  - `tree/`, `btree/` – additional data structures provided in the project (not all are required by the core engine).

- `corpus/`
  - Set of `.txt` files (e.g., `doc1.txt`, `doc2.txt`, `doc3.txt`, `doc4.txt`) representing the document collection.

---

## Requirements

- Java Development Kit (JDK) 8 or later.

Check your installation:

```bash
java -version
javac -version
```

---

## How to Compile and Run

From the project root (where `src` and `corpus` are located):

1. Create an output directory (if it does not exist):

```bash
mkdir -p out
```

2. Compile all Java sources:

```bash
javac -d out $(find src -name "*.java")
```

3. Run the search engine:

```bash
java -cp out searchengine.Main
```

---

## Using the Search Engine

After starting the program, you will see prompts like:

```text
Starting Search Engine...
Crawling documents from /corpus...
Building Inverted Index...
Index built with N documents.

Enter search query (or 'quit' to exit):
```

Examples of queries:

- Single term:
  - `Java`
- Disjunctive query (OR):
  - `Java or Python`
  - `Java Python` (treated as OR between terms)
- Conjunctive query (AND):
  - `Java and Python`

The system prints a ranked list of matching documents, for example:

```text
Top Results for 'Java':
1. Doc: doc1.txt (Score: 0.0278)
2. Doc: doc3.txt (Score: 0.0114)
3. Doc: doc4.txt (Score: 0.0104)
```

Type `quit` to exit the program.

---

## Notes

- The corpus is a small collection of English text files about programming languages and AI.
- The system is designed as a teaching prototype for Boolean retrieval and TF‑IDF ranking on small datasets.

