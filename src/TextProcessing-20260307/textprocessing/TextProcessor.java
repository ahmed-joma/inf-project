import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TextProcessor {

    private Set<String> stopWords;

    public TextProcessor(Set<String> stopWords) {
        this.stopWords = stopWords != null ? stopWords : new HashSet<>();
    }

    public TextProcessor(List<String> stopWordsList) {
        this.stopWords = new HashSet<>(stopWordsList != null ? stopWordsList : new ArrayList<>());
    }

    /**
     * Tokenizes the input text into words.
     * Converts to lowercase and handles punctuation.
     */
    public List<String> tokenize(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new ArrayList<>();
        }
        text = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");
        String[] tokens = text.split("\\s+");
        List<String> result = new ArrayList<>();
        for (String t : tokens) {
            if (!t.isEmpty()) {
                result.add(t);
            }
        }
        return result;
    }

    /**
     * Normalizes a token by converting it to lowercase and removing punctuation.
     */
    public String normalize(String token) {
        if (token == null) {
            return "";
        }
        return token.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    /**
     * Checks if a token is a stop-word.
     */
    public boolean isStopWord(String token) {
        return stopWords.contains(token);
    }

    /**
     * A simple stub for a Porter Stemmer.
     * Removes common English suffixes like "ing", "ed", "ly", "es", "s".
     */
    public String stem(String token) {
        if (token == null || token.length() <= 2) {
            return token;
        }
        
        if (token.endsWith("ing")) {
            return token.substring(0, token.length() - 3);
        } else if (token.endsWith("ed")) {
            return token.substring(0, token.length() - 2);
        } else if (token.endsWith("ly")) {
            return token.substring(0, token.length() - 2);
        } else if (token.endsWith("es")) {
            return token.substring(0, token.length() - 2);
        } else if (token.endsWith("s") && !token.endsWith("ss")) {
            return token.substring(0, token.length() - 1);
        }
        
        return token;
    }

    /**
     * Full processing pipeline: Tokenize -> Normalize -> Stop-word removal -> Stemming
     */
    public List<String> processText(String text) {
        List<String> tokens = tokenize(text);
        List<String> processedTokens = new ArrayList<>();

        for (String token : tokens) {
            String normalized = normalize(token);
            if (!normalized.isEmpty() && !isStopWord(normalized)) {
                String stemmed = stem(normalized);
                processedTokens.add(stemmed);
            }
        }

        return processedTokens;
    }
}
