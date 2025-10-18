package csp_coloring_algorithm.helper;

import csp_coloring_algorithm.modul.ParsedGraph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Parser {
    public static ParsedGraph parseFile(String filename) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(filename));
        int colors = -1;
        Map<Integer, Set<Integer>> tmpAdj = new HashMap<>();
        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            if (colors == -1) {
                if (!line.startsWith("colors=")) {
                    throw new IllegalArgumentException("missing colors=");
                }
                String num = line.substring("colors=".length()).trim();
                try {
                    colors = Integer.parseInt(num);
                    if (colors < 1) throw new NumberFormatException();
                } catch (NumberFormatException ex) {
                    throw new IllegalArgumentException("invalid colors");
                }
            } else {
                String[] parts = line.split(",");
                if (parts.length != 2) continue;
                try {
                    int u = Integer.parseInt(parts[0].trim());
                    int v = Integer.parseInt(parts[1].trim());

                    if (u == v) throw new IllegalArgumentException("self-loop");
                    tmpAdj.computeIfAbsent(u, __ -> new HashSet<>()).add(v);
                    tmpAdj.computeIfAbsent(v, __ -> new HashSet<>()).add(u);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        if (colors == -1) throw new IllegalArgumentException("no colors line");


        Map<Integer, Set<Integer>> adj = new HashMap<>();
        Map<Integer, Set<Integer>> domains = new HashMap<>();

        for (Map.Entry<Integer, Set<Integer>> e : tmpAdj.entrySet()) {
            int node = e.getKey();
            adj.put(node, new HashSet<>(e.getValue()));
        }

        // If no edges provided, tmpAdj may be empty. Then there are no variables.
        // The problem statement expects variables = vertices present in any edge.
        // If none, it's trivially solvable (no variables); we'll print empty mapping.
        // Initialize domains for all variables seen in adj
        for (int v : adj.keySet()) {
            Set<Integer> dom = new LinkedHashSet<>();
            for (int color = 1; color <= colors; color++) dom.add(color);
            domains.put(v, dom);
        }
        return new ParsedGraph(adj, colors, domains);
    }
}
