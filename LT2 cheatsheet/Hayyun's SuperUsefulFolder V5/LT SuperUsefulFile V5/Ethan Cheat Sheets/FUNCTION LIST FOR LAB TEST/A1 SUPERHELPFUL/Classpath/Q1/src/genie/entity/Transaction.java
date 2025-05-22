package genie.entity;

import genie.collection.Hashed;

import java.util.Arrays;

public class Transaction implements Hashed {

    private final TransactionType type;
    private final String[] data;
    private final String hash;

    public Transaction(TransactionType type, String hash, String[] data) {
        this.type = type;
        this.hash = hash;
        this.data = data;
    }

    public TransactionType getType() {
        return type;
    }

    public String[] getData() {
        return data;
    }

    public String getSrc() {
        return switch (type) {
            case WITHDRAW -> data[0];
            case TRANSFER -> data[0];
            default -> null;
        };
    }

    public String getDst() {
        return switch (type) {
            case DEPOSIT -> data[0];
            case TRANSFER -> data[1];
            default -> null;
        };
    }

    public long getValue() {
        return switch (type) {
            case WITHDRAW -> Long.parseLong(data[1]);
            case DEPOSIT -> Long.parseLong(data[1]);
            case TRANSFER -> Long.parseLong(data[2]);
        };
    }

    public String getHash() {
        return hash;
    }

    @Override
    public String toString() {
        return "Transaction{"
                + "type="
                + type
                + ", data="
                + Arrays.toString(data)
                + ", hash='"
                + hash
                + '\''
                + '}';
    }
}
