package controller_task2;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import UTILITIES.ExcelReader;
import model.SemanticSearchResponse;
import model.transaction;
import service_task2.SemanticSearchService;

@RestController
@RequestMapping("/api/transactions")
public class SemanticSearchController {
	private final SemanticSearchService service = new SemanticSearchService();

    @GetMapping("/search")
    public SemanticSearchResponse search(@RequestParam String query) throws Exception {

        List<transaction> txns =
                ExcelReader.readTransactions("transactions.xlsx");

        return service.search(query, txns);
    }
}
