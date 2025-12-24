package model;

import java.util.List;

public class TransactionResult {
	private String id;
    private List<Double> embedding;

    public TransactionResult(String id, List<Double> embedding) {
        this.id = id;
        this.embedding = embedding;
    }

    public String getId() { return id; }
    public List<Double> getEmbedding() { return embedding; }
}
