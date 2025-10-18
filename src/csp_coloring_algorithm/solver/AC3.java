package csp_coloring_algorithm.solver;

import csp_coloring_algorithm.modul.Arc;

import java.util.*;

public record AC3(Map<Integer, Set<Integer>> adj, Map<Integer, Set<Integer>> domains, DomainManager domainManager) {
    public boolean enforceConsistency(Deque<Arc> queue) {
        while (!queue.isEmpty()) {
            Arc arc = queue.removeFirst();
            if (revise(arc.x(), arc.y())) {
                if (domains.get(arc.x()).isEmpty()) return false;
                for (int xk : adj.getOrDefault(arc.x(), Set.of())) {
                    if (xk != arc.y()) queue.add(new Arc(xk, arc.x()));
                }
            }
        }
        return true;
    }

    private boolean revise(int xi, int xj) {
        boolean removedAny = false;
        Set<Integer> domXi = domains.get(xi);
        Set<Integer> domXj = domains.get(xj);
        List<Integer> toRemove = new ArrayList<>();
        for (int a : domXi) {
            boolean hasSupport = domXj.stream().anyMatch(b -> a != b);
            if (!hasSupport) toRemove.add(a);
        }
        for (int v : toRemove) {
            domainManager.pruneValue(xi, v);
            removedAny = true;
        }
        return removedAny;
    }
}
