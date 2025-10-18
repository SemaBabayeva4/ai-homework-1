package csp_coloring_algorithm.solver;

import csp_coloring_algorithm.CSPColoring;
import csp_coloring_algorithm.modul.Arc;

import java.util.*;

public class CSPBacktracker {
    private final CSPColoring csp;
    private final DomainManager domainManager;
    private final AC3 ac3;

    public CSPBacktracker(CSPColoring csp) {
        this.csp = csp;
        this.domainManager = new DomainManager(csp);
        this.ac3 = new AC3(csp, domainManager);
    }

    public boolean solve() {
        Deque<Arc> q = new ArrayDeque<>();
        for (int x : csp.adj.keySet()) {
            for (int y : csp.adj.get(x)) q.add(new Arc(x, y));
        }
        if (!ac3.enforceConsistency(q)) {
            domainManager.undoAllTrail();
            return false;
        }
        return backtrack();
    }

    private boolean backtrack() {
        if (csp.assignment.size() == csp.domains.size()) return true;

        Integer var = selectMRV();
        if (var == null) return false;
        int checkpoint = domainManager.trailSize();

        for (int val : orderLCV(var)) {
            if (!csp.domains.get(var).contains(val)) continue;
            domainManager.assignValue(var, val);

            Deque<Arc> q = new ArrayDeque<>();
            for (int nb : csp.adj.getOrDefault(var, Collections.emptySet()))
                q.add(new Arc(nb, var));

            if (ac3.enforceConsistency(q) && backtrack())
                return true;

            domainManager.undoToCheckpoint(checkpoint);
            csp.assignment.remove(var);
        }

        return false;
    }

    private Integer selectMRV() {
        Integer bestVar = null;
        int bestSize = Integer.MAX_VALUE;
        for (int v : csp.domains.keySet()) {
            if (csp.assignment.containsKey(v)) continue;
            int size = csp.domains.get(v).size();
            if (size < bestSize) {
                bestSize = size;
                bestVar = v;
            }
        }
        return bestVar;
    }

    private List<Integer> orderLCV(int var) {
        List<Integer> vals = new ArrayList<>(csp.domains.get(var));
        vals.sort(Comparator.comparingInt(val ->
                (int) csp.adj.getOrDefault(var, Set.of()).stream()
                        .filter(nb -> csp.domains.get(nb).contains(val))
                        .count()));
        return vals;
    }
}
