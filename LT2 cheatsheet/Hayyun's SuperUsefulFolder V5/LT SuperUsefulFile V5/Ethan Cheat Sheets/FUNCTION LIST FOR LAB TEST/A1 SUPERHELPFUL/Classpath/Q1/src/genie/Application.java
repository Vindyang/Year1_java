package genie;

import genie.collection.HashMap;
import genie.collection.HashedMap;
import genie.constants.Wallets;
import genie.entity.Transaction;
import genie.entity.TransactionType;
import genie.processing.ProcessorOne;
import genie.processing.ProcessorTwo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.TreeMap;

public class Application {
    private static Logger logger = LogManager.getLogger(Application.class);

    public static void main(String[] args) {
        logger.info("Starting application...");

        ProcessorOne processor1 = new ProcessorOne();
        ProcessorTwo processor2 = new ProcessorTwo();

        processor1.processTransactions();
        processor2.processTransactions();

        Map<String, Transaction> transactionMap1 = processor1.getTransactionMap();
        HashMap<Transaction> transactionMap2 = processor2.getTransactionMap();

        HashedMap transactionMap = new HashedMap();

        for (String hash : transactionMap1.keySet()) {
            Transaction transaction = transactionMap1.get(hash);
            if (transactionMap.contains(hash)) {
                logger.warn("Duplicate transaction found: " + hash);
            } else {
                transactionMap.put(transaction);
                logger.info("Transaction added: " + hash);
            }
        }

        for (String hash : transactionMap2.keySet()) {
            Transaction transaction = transactionMap2.get(hash);
            if (transactionMap.contains(hash)) {
                logger.warn("Duplicate transaction found: " + hash);
            } else {
                transactionMap.put(transaction);
                logger.info("Transaction added: " + hash);
            }
        }

        Map<String, Long> balances = new TreeMap<>();
        balances.put(Wallets.get(0), 0xF_FFFF_FFFFL);
        balances.put(Wallets.get(1), 0xF_FFFF_FFFFL);
        balances.put(Wallets.get(2), 0xF_FFFF_FFFFL);
        balances.put(Wallets.get(3), 0xF_FFFF_FFFFL);
        balances.put(Wallets.get(4), 0xF_FFFF_FFFFL);
        balances.put(Wallets.get(5), 0xF_FFFF_FFFFL);

        for (String hash : transactionMap.keySet()) {
            Transaction transaction = (Transaction) transactionMap.get(hash);
            switch (transaction.getType()) {
                case TransactionType.DEPOSIT:
                    {
                        String wallet = transaction.getDst();
                        long amount = transaction.getValue();
                        if (balances.containsKey(wallet)) {
                            long balance = balances.get(wallet);
                            balances.put(wallet, balance + amount);
                            logger.info("Deposited " + amount + " to " + wallet);
                        } else {
                            logger.warn("Wallet not found: " + wallet);
                        }
                        break;
                    }
                case TransactionType.WITHDRAW:
                    {
                        String wallet = transaction.getSrc();
                        long amount = transaction.getValue();
                        if (balances.containsKey(wallet)) {
                            long balance = balances.get(wallet);
                            if (balance >= amount) {
                                balances.put(wallet, balance - amount);
                                logger.info("Withdrew " + amount + " from " + wallet);
                            } else {
                                logger.warn("Insufficient balance for withdrawal: " + wallet);
                            }
                        } else {
                            logger.warn("Wallet not found: " + wallet);
                        }
                        break;
                    }
                case TransactionType.TRANSFER:
                    {
                        String srcWallet = transaction.getSrc();
                        String dstWallet = transaction.getDst();
                        long amount = transaction.getValue();
                        if (balances.containsKey(srcWallet) && balances.containsKey(dstWallet)) {
                            long srcBalance = balances.get(srcWallet);
                            long dstBalance = balances.get(dstWallet);
                            if (srcBalance >= amount) {
                                balances.put(srcWallet, srcBalance - amount);
                                balances.put(dstWallet, dstBalance + amount);
                                logger.info(
                                        "Transferred "
                                                + amount
                                                + " from "
                                                + srcWallet
                                                + " to "
                                                + dstWallet);
                            } else {
                                logger.warn("Insufficient balance for transfer: " + srcWallet);
                            }
                        } else {
                            logger.warn(
                                    "One or both wallets not found: "
                                            + srcWallet
                                            + ", "
                                            + dstWallet);
                        }
                        break;
                    }
            }
        }

        int matchingCount = 0;

        System.out.println("Balances:");
        Map<String, Long> expectedBalances = new TreeMap<>();
        expectedBalances.put(Wallets.get(0), 0x11575CC362L);
        expectedBalances.put(Wallets.get(1), 0x10006068C4L);
        expectedBalances.put(Wallets.get(2), 0xFCE5DB601L);
        expectedBalances.put(Wallets.get(3), 0x10E7F00977L);
        expectedBalances.put(Wallets.get(4), 0xF180FF687L);
        expectedBalances.put(Wallets.get(5), 0x1031A249FDL);
        for (Map.Entry<String, Long> entry : expectedBalances.entrySet()) {
            String wallet = entry.getKey();
            long expectedBalance = entry.getValue();
            long actualBalance = balances.get(wallet);
            System.out.println(
                    "Expected balance for "
                            + wallet
                            + ": 0x"
                            + Long.toHexString(expectedBalance).toUpperCase());
            System.out.println(
                    "Actual balance for "
                            + wallet
                            + ": 0x"
                            + Long.toHexString(actualBalance).toUpperCase());
            if (expectedBalance == actualBalance) {
                matchingCount++;
                System.out.println("Balances match for " + wallet);
            }
            System.out.println();
        }

        System.out.println(
                "Total wallets with matching balances: "
                        + matchingCount
                        + " out of "
                        + balances.size());
        if (matchingCount == balances.size()) {
            System.out.println("All wallets have matching balances.");
        } else {
            System.out.println("Some wallets do not have matching balances.");
        }
    }
}
