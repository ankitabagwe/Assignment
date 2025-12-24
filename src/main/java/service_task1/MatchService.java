package service_task1;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import UTILITIES.NameExtractor;
import UTILITIES.NameNormalizer;
import UTILITIES.StringSimilarity;
import model.MatchResponse;
import model.UserMatch;
import model.transaction;
import model.user;

@Service
public class MatchService {


	    public MatchResponse match(transaction txn, List<user> users) {

	        String txnName = NameNormalizer.normalize(
	                NameExtractor.extract(txn.getDescription())
	        );

	        List<UserMatch> matches = new ArrayList<>();

	        for (user user : users) {
	            String userName = NameNormalizer.normalize(user.getName());

	            double score;
	            if (txnName.equals(userName)) score = 1.0;
	            else if (userName.contains(txnName) || txnName.contains(userName)) score = 0.8;
	            else score = StringSimilarity.similarity(txnName, userName);

	            if (score >= 0.5) {
	                matches.add(new UserMatch(user.getId(), score));
	            }
	        }

	        matches.sort((a, b) ->
	                Double.compare(b.getMatchMetric(), a.getMatchMetric()));

	        return new MatchResponse(matches);
	    }

}
