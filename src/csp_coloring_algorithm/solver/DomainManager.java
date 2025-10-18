package csp_coloring_algorithm.solver;

import csp_coloring_algorithm.modul.Prune;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DomainManager {
    public final Map<Integer, Integer> assignment;
    public final Map<Integer, Set<Integer>> domains;
    private final List<Prune> trail = new ArrayList<>();

    public DomainManager(Map<Integer, Integer> assignment, Map<Integer, Set<Integer>> domains) {
        this.assignment = assignment;
        this.domains = domains;
    }

    public void pruneValue(int var, int value) {
        Set<Integer> dom = domains.get(var);
        if (dom != null && dom.remove(value)) {
            trail.add(new Prune(var, value));
        }
    }

    public void assignValue(int var, int val) {
        assignment.put(var, val);
        domains.get(var).removeIf(v -> v != val);
    }

    public void undoToCheckpoint(int checkpoint) {
        for (int i = trail.size() - 1; i >= checkpoint; i--) {
            Prune p = trail.get(i);
            domains.get(p.var()).add(p.value());
        }
        while (trail.size() > checkpoint) trail.removeLast();
    }

    public void undoAllTrail() {
        undoToCheckpoint(0);
    }

    public int trailSize() {
        return trail.size();
    }
}
