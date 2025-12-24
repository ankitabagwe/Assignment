package model;

import java.util.List;

public class MatchResponse {

	private List<UserMatch> users;
    private int totalNumberOfMatches;

    public MatchResponse(List<UserMatch> users) {
        this.users = users;
        this.totalNumberOfMatches = users.size();
    }

    public List<UserMatch> getUsers() { return users; }
    public int getTotalNumberOfMatches() { return totalNumberOfMatches; }
    
}
