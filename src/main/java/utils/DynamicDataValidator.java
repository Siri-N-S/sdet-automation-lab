package utils;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DynamicDataValidator {

    /**
     * Dynamically validates expected vs. actual field values from any UI/API/DB table
     * without hardcoding row or column indices.
     */
    public static Map<String, Boolean> validateRecords(
            List> expectedRows,
            List> actualRows,
            String primaryKey) {

        Map<String, Boolean> results = new LinkedHashMap<>();

        for (Map<String, String> expected : expectedRows) {
            String keyVal = expected.get(primaryKey);
            boolean matched = actualRows.stream()
                    .anyMatch(actual -> expected.equals(actual));
            results.put(keyVal, matched);
        }
        return results;
    }
}
