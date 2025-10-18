package csp_coloring_algorithm.helper;

import java.util.*;

public class Printer {
    public static void printSolution(Map<Integer, Set<Integer>> domains, Map<Integer, Integer> assignment) {
        List<Integer> keys = new ArrayList<>(domains.keySet());
        Collections.sort(keys);
        StringBuilder sb = new StringBuilder();
        sb.append("SOLUTION: {");
        boolean first = true;
        for (int k : keys) {
            if (!first) sb.append(", ");
            first = false;
            Integer val = assignment.get(k);
            if (val == null) {
                Set<Integer> d = domains.get(k);
                val = d.isEmpty() ? null : d.iterator().next();
            }
            sb.append(k).append(": ").append(val);
        }
        sb.append("}");
        System.out.println(sb);
    }
}
