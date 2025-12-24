package UTILITIES;

public class NameNormalizer {
	 public static String normalize(String name) {
	        return name.toLowerCase()
	                .replaceAll("[^a-z ]", "")
	                .replaceAll("\\s+", " ")
	                .trim();
	    }
}
