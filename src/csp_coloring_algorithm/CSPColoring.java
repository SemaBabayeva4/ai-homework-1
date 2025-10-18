package csp_coloring_algorithm;

import csp_coloring_algorithm.helper.Parser;
import csp_coloring_algorithm.helper.Printer;
import csp_coloring_algorithm.modul.ParsedGraph;
import csp_coloring_algorithm.solver.CSPBacktracker;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CSPColoring {
    public final Map<Integer, Integer> assignment = new HashMap<>();
    public Map<Integer, Set<Integer>> adj = new HashMap<>();
    public Map<Integer, Set<Integer>> domains = new HashMap<>();
    public int k;

    public CSPColoring() {
    }

    public CSPColoring(Map<Integer, Set<Integer>> adj, Map<Integer, Set<Integer>> domains, int k) {
        this.adj = adj;
        this.domains = domains;
        this.k = k;
    }

    public static void main(String[] args) {
        System.out.println("=== CSP Coloring Debug Start ===");

        String[] files = {
                "src/csp_coloring_algorithm/csp_files/csp_small.txt",
                "src/csp_coloring_algorithm/csp_files/csp_tight.txt"
        };

        for (String filename : files) {
            System.out.println("\nProcessing file: " + filename);
            CSPColoring solver;

            try {
                ParsedGraph graph = Parser.parseFile(filename);
                solver = new CSPColoring(graph.adj(), graph.domains(), graph.k());
                System.out.println("Parsed successfully!");
            } catch (IOException | IllegalArgumentException e) {
                System.out.println("Parsing failed: " + e.getMessage());
                System.out.println("failure");
                continue;
            }

            System.out.println("Adjacency: " + solver.adj);
            System.out.println("Domains: " + solver.domains);

            boolean ok = new CSPBacktracker(solver.assignment, solver.adj, solver.domains).solve();

            if (!ok) {
                System.out.println("failure");
            } else {
                Printer.printSolution(solver.domains, solver.assignment);
            }
        }

        System.out.println("\n=== CSP Coloring Debug End ===");
    }
}