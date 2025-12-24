package service_task2;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {
	 public List<Double> embed(String text) {
	        return text.chars()
	                .limit(10)
	                .mapToDouble(c -> c / 255.0)
	                .boxed()
	                .toList();
	    }

	    public int tokens(String text) {
	        return text.split("\\s+").length;
	    }
}
