package controller_task1;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import UTILITIES.ExcelReader;
import model.MatchResponse;
import model.transaction;
import model.user;
import service_task1.MatchService;

@RestController
@RequestMapping("/api/match")
public class MatchController {
	 private final MatchService service = new MatchService();

	    @GetMapping("/{transactionId}")
	    public MatchResponse match(@PathVariable String transactionId) throws Exception {

	        List<transaction> txns = ExcelReader.readTransactions("transactions.xlsx");
	        List<user> users = ExcelReader.readUsers("users.xlsx");

	        transaction txn = txns.stream()
	                .filter(t -> t.getId().equals(transactionId))
	                .findFirst()
	                .orElseThrow();

	        return service.match(txn, users);
	    }
}
