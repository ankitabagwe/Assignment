package model;

import java.util.List;

public class SemanticSearchResponse {
	private List<TransactionResult> transactions;
    private int totalNumberOfTokensUsed;

    public SemanticSearchResponse(List<TransactionResult> transactions, int tokens) {
        this.transactions = transactions;
        this.totalNumberOfTokensUsed = tokens;
    }

    public List<TransactionResult> getTransactions() { return transactions; }
    public int getTotalNumberOfTokensUsed() { return totalNumberOfTokensUsed; }
}
