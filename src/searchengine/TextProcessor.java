package searchengine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TextProcessor {
    
    // Simple stop words list
    private static final List<String> STOP_WORDS = Arrays.asList(
        "a", "an", "the", "and", "or", "but", "is", "are", "was", "were", "in", "on", "at", "to", "for", "of", "with"
    );

    public List<String> processText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new ArrayList<>();
        }

        // Tokenize and normalize
        String[] tokens = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ").split("\\s+");

        // Remove stop words and empty tokens
        return Arrays.stream(tokens)
                .filter(token -> !token.isEmpty() && !STOP_WORDS.contains(token))
                .collect(Collectors.toList());
    }
}
