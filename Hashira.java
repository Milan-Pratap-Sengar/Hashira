import java.util.*;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        // ------------ Test Case 1 ------------
        String json1 = "{"
                + "\"keys\": {\"n\": 4, \"k\": 3},"
                + "\"1\": {\"base\": \"10\", \"value\": \"4\"},"
                + "\"2\": {\"base\": \"2\", \"value\": \"111\"},"
                + "\"3\": {\"base\": \"10\", \"value\": \"12\"},"
                + "\"6\": {\"base\": \"4\", \"value\": \"213\"}"
                + "}";

        // ------------ Test Case 2 ------------
        String json2 = "{"
                + "\"keys\": {\"n\": 10, \"k\": 7},"
                + "\"1\": {\"base\": \"6\", \"value\": \"13444211440455345511\"},"
                + "\"2\": {\"base\": \"15\", \"value\": \"aed7015a346d635\"},"
                + "\"3\": {\"base\": \"15\", \"value\": \"6aeeb69631c227c\"},"
                + "\"4\": {\"base\": \"16\", \"value\": \"e1b5e05623d881f\"},"
                + "\"5\": {\"base\": \"8\", \"value\": \"316034514573652620673\"},"
                + "\"6\": {\"base\": \"3\", \"value\": \"2122212201122002221120200210011020220200\"},"
                + "\"7\": {\"base\": \"3\", \"value\": \"20120221122211000100210021102001201112121\"},"
                + "\"8\": {\"base\": \"6\", \"value\": \"20220554335330240002224253\"},"
                + "\"9\": {\"base\": \"12\", \"value\": \"45153788322a1255483\"},"
                + "\"10\": {\"base\": \"7\", \"value\": \"1101613130313526312514143\"}"
                + "}";

        System.out.println("Output for Test Case 1:");
        processJson(json1);

        System.out.println("\nOutput for Test Case 2:");
        processJson(json2);
    }

    public static void processJson(String jsonData) {
        // Remove whitespace
        jsonData = jsonData.replaceAll("\\s+", "");

        // Extract n and k
        int n = Integer.parseInt(getValue(jsonData, "\"n\":"));
        int k = Integer.parseInt(getValue(jsonData, "\"k\":"));
        int m = k - 1;

        List<Double> roots = new ArrayList<>();

        // Extract all roots by their number keys
        for (int i = 1; i <= n; i++) {
            String key = "\"" + i + "\":";
            int idx = jsonData.indexOf(key);
            if (idx == -1) continue;

            // extract base and value substrings
            String base = getValue(jsonData, "\"base\":", idx);
            String value = getValue(jsonData, "\"value\":", idx);

            try {
                int baseNum = Integer.parseInt(base);
                BigInteger bigVal = new BigInteger(value, baseNum);
                double numericValue = bigVal.doubleValue();
                double root = Math.log10(numericValue) / Math.log10(baseNum);
                roots.add(root);
            } catch (Exception e) {
                System.out.println("Error parsing key " + i + ": " + e.getMessage());
            }
        }

        double constant = 1;
        for (int i = 0; i < m && i < roots.size(); i++) {
            constant *= roots.get(i);
        }
        constant *= Math.pow(-1, m);

        System.out.println("Constant term (c): " + constant);
    }

    private static String getValue(String json, String key) {
        return getValue(json, key, 0);
    }

    private static String getValue(String json, String key, int startIdx) {
        int keyIndex = json.indexOf(key, startIdx);
        if (keyIndex == -1) return "0";

        int colonIndex = json.indexOf(":", keyIndex);
        int commaIndex = json.indexOf(",", colonIndex);
        int braceIndex = json.indexOf("}", colonIndex);

        int endIndex;
        if (commaIndex == -1 && braceIndex == -1) return "0";
        else if (commaIndex == -1) endIndex = braceIndex;
        else if (braceIndex == -1) endIndex = commaIndex;
        else endIndex = Math.min(commaIndex, braceIndex);

        String val = json.substring(colonIndex + 1, endIndex);
        val = val.replaceAll("[^0-9a-zA-Z]", "");
        return val;
    }
}