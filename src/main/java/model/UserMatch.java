package model;

public class UserMatch {
	private String id;
    private double matchMetric;

    public UserMatch(String id, double matchMetric) {
        this.id = id;
        this.matchMetric = matchMetric;
    }

    public String getId() { return id; }
    public double getMatchMetric() { return matchMetric; }
}
