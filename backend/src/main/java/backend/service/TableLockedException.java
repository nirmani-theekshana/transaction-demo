// Location: src/main/java/com/example/transactiondemo/service/TableLockedException.java
package backend.service;

import java.util.List;

public class TableLockedException extends RuntimeException {

    private final List<String> lockedTables;

    public TableLockedException(String message, List<String> lockedTables) {
        super(message);
        this.lockedTables = lockedTables;
    }

    public List<String> getLockedTables() {
        return lockedTables;
    }
}