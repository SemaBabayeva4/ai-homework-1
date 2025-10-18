package csp_coloring_algorithm.solver;

import csp_coloring_algorithm.CSPColoring;
import csp_coloring_algorithm.modul.Prune;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class DomainManager {
    private final CSPColoring csp;
    private final List<Prune> trail = new ArrayList<>();

    public DomainManager(CSPColoring csp) {
        this.csp = csp;
    }

    public void pruneValue(int var, int value) {
        Set<Integer> dom = csp.domains.get(var);
        if (dom != null && dom.remove(value)) {
            trail.add(new Prune(var, value));
        }
    }

    public void assignValue(int var, int val) {
        csp.assignment.put(var, val);
        csp.domains.get(var).removeIf(v -> v != val);
    }

    public void undoToCheckpoint(int checkpoint) {
        for (int i = trail.size() - 1; i >= checkpoint; i--) {
            Prune p = trail.get(i);
            csp.domains.get(p.var()).add(p.value());
        }
        while (trail.size() > checkpoint) trail.remove(trail.size() - 1);
    }

    public void undoAllTrail() {
        undoToCheckpoint(0);
    }

    public int trailSize() {
        return trail.size();
    }
}
