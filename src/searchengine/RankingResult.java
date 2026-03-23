package searchengine;

public class RankingResult implements Comparable<RankingResult> {
    private Document document;
    private double score;

    public RankingResult(Document document, double score) {
        this.document = document;
        this.score = score;
    }

    public Document getDocument() { return document; }
    public double getScore() { return score; }

    @Override
    public int compareTo(RankingResult other) {
        // Sort descending by score
        return Double.compare(other.score, this.score);
    }

    @Override
    public String toString() {
        return "Doc: " + document.getTitle() + " (Score: " + String.format("%.4f", score) + ")";
    }
}
