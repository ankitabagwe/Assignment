package UTILITIES;

public class NameExtractor {
	 public static String extract(String description) {
	        description = description.toLowerCase();

	        if (description.contains("transfer from")) {
	            return description.split("transfer from")[1]
	                    .split("for deel")[0].trim();
	        }
	        if (description.contains("from")) {
	            return description.split("from")[1]
	                    .split("for deel")[0].trim();
	        }
	        return "";
	    }
}
