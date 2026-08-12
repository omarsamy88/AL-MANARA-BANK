public enum AccountStatus {
    ACTIVE("normal transactions are allowed.",true),
    FROZEN("transactions are not allowed.",false),
    CLOSED("the account has been closed and cannot be used for normal transactions.",false);
    private String message;
    private boolean transaction;

    AccountStatus(String message, boolean transaction) {
        this.message = message;
        this.transaction = transaction;
    }

    public String getMessage() {
        return message;
    }

    public boolean isTransaction() {
        return transaction;
    }
}
