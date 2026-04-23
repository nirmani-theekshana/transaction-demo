// Location: src/main/java/backend/service/LockCheckService.java
package backend.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class LockCheckService {

    private final JdbcTemplate jdbcTemplate;

    public LockCheckService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<String> getLockedTables() {
        List<String> lockedTables = new ArrayList<>();

        // syslocks is in sysmaster database
        // Use full path: sysmaster:syslocks
        try {
            String sql =
                "SELECT DISTINCT tabname " +
                "FROM sysmaster:syslocks " +
                "WHERE tabname IN " +
                "('student'," +
                " 'academic_info'," +
                " 'subject_selection') " +
                "AND type IN ('X','IX','XS','S','IS')";

            List<Map<String, Object>> rows =
                jdbcTemplate.queryForList(sql);

            for (Map<String, Object> row : rows) {
                Object tableName = row.get("tabname");
                if (tableName != null) {
                    String name = tableName.toString().trim();
                    if (!lockedTables.contains(name)) {
                        lockedTables.add(name);
                    }
                }
            }

            if (!lockedTables.isEmpty()) {
                System.out.println(
                    "Locked tables found: " + lockedTables);
                return lockedTables;
            }

        } catch (Exception e) {
            System.out.println(
                "sysmaster:syslocks error: " + e.getMessage());
        }

        // Fallback — try sysmaster.informix.syslocks
        try {
            String sql =
                "SELECT DISTINCT tabname " +
                "FROM sysmaster.informix.syslocks " +
                "WHERE tabname IN " +
                "('student'," +
                " 'academic_info'," +
                " 'subject_selection') " +
                "AND type IN ('X','IX','XS','S','IS')";

            List<Map<String, Object>> rows =
                jdbcTemplate.queryForList(sql);

            for (Map<String, Object> row : rows) {
                Object tableName = row.get("tabname");
                if (tableName != null) {
                    String name = tableName.toString().trim();
                    if (!lockedTables.contains(name)) {
                        lockedTables.add(name);
                    }
                }
            }

            if (!lockedTables.isEmpty()) {
                System.out.println(
                    "Fallback locked tables: " + lockedTables);
            }

        } catch (Exception e) {
            System.out.println(
                "Fallback error: " + e.getMessage());
        }

        return lockedTables;
    }

    public String buildLockMessage(List<String> lockedTables) {
        if (lockedTables.isEmpty()) return null;

        StringBuilder msg = new StringBuilder(
            "Table" +
            (lockedTables.size() > 1 ? "s" : "") +
            " currently locked by administrator: "
        );
        for (int i = 0; i < lockedTables.size(); i++) {
            msg.append("[")
               .append(lockedTables.get(i))
               .append("]");
            if (i < lockedTables.size() - 1)
                msg.append(", ");
        }
        msg.append(". Please try again later.");
        return msg.toString();
    }
}