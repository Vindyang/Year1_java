package genie.processing;

import genie.collection.HashMap;
import genie.entity.Transaction;

import org.apache.logging.log4j.*;

import uniswap.data.DataSource;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ProcessorOne {

    private static final Logger logger = LogManager.getLogger(ProcessorOne.class);

    private final Map<String, Transaction> transactionMap;
    private final List<Transaction> transactions;

    public ProcessorOne() {
        transactionMap = new HashMap<>();
        transactions = new ArrayList<>();
    }

    public void processTransactions() {
        logger.info("ProcessorOne processing transactions...");
        DataSource dataSource = new DataSource();
        dataSource.putTransactions(transactions);
        for (int i = 0; i < transactions.size(); i++) {
            Transaction transaction = transactions.get(i);
            String key = transaction.getHash();
            if (transactionMap.containsKey(key)) {
                logger.warn("Duplicate transaction found: " + key);
            } else {
                transactionMap.put(key, transaction);
                logger.info("Transaction added: " + key);
            }
        }
    }

    public Map<String, Transaction> getTransactionMap() {
        return transactionMap;
    }
}
