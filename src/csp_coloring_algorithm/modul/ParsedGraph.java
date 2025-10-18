package csp_coloring_algorithm.modul;

import java.util.Map;
import java.util.Set;

public record ParsedGraph(Map<Integer, Set<Integer>> adj, int k,  Map<Integer, Set<Integer>> domains) {}