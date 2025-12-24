package UTILITIES;

import java.util.List;

public class VectorSimilarity {
	public static double cosine(List<Double> a, List<Double> b) {
        double dot = 0, magA = 0, magB = 0;

        for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
            dot += a.get(i) * b.get(i);
            magA += a.get(i) * a.get(i);
            magB += b.get(i) * b.get(i);
        }
        return dot / (Math.sqrt(magA) * Math.sqrt(magB));
    }
}
