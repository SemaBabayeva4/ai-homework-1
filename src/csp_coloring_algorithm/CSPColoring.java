package csp_coloring_algorithm;

import csp_coloring_algorithm.helper.Parser;
import csp_coloring_algorithm.helper.Printer;
import csp_coloring_algorithm.solver.CSPBacktracker;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CSPColoring {
    public final Map<Integer, Set<Integer>> adj = new HashMap<>();
    public final Map<Integer, Set<Integer>> domains = new HashMap<>();
    public final Map<Integer, Integer> assignment = new HashMap<>();
    public int k;

    public static void main(String[] args) {
        System.out.println("=== CSP Coloring Debug Start ===");

        String[] files = {
                "csp_files/example1.txt",
                "csp_files/example2.txt"
        };

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);
            CSPColoring solver;

            try {
                solver = Parser.parseFile(filename);
                System.out.println("Parsed successfully!");
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Parsing failed: " + e.getMessage());
                continue;
            }

            System.out.println("Adjacency: " + solver.adj);
            System.out.println("Domains: " + solver.domains);

            boolean ok = new CSPBacktracker(solver).solve();

            if (!ok) {
                System.out.println("failure");
            } else {
                Printer.printSolution(solver.domains, solver.assignment);
            }
        }

        System.out.println("\n=== CSP Coloring Debug End ===");
    }
}