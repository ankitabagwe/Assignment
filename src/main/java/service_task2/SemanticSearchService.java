package service_task2;

import org.springframework.stereotype.Service;

import UTILITIES.VectorSimilarity;
import model.SemanticSearchResponse;
import model.TransactionResult;
import model.transaction;

import java.util.ArrayList;
import java.util.List;

@Service
public class SemanticSearchService {


	    private final EmbeddingService embeddingService = new EmbeddingService();

	    public SemanticSearchResponse search(String query, List<transaction> txns) {

	        List<Double> queryVec = embeddingService.embed(query);
	        int totalTokens = embeddingService.tokens(query);

	        List<TransactionResult> results = new ArrayList<>();

	        for (transaction txn : txns) {
	            List<Double> vec = embeddingService.embed(txn.getDescription());
	            totalTokens += embeddingService.tokens(txn.getDescription());

	            double score = VectorSimilarity.cosine(queryVec, vec);
	            if (score > 0.75) {
	                results.add(new TransactionResult(txn.getId(), vec));
	            }
	        }

	        return new SemanticSearchResponse(results, totalTokens);
	    }
	

}
