package csp_coloring_algorithm.solver;

import csp_coloring_algorithm.modul.Arc;

import java.util.*;

public class CSPBacktracker {
    public final Map<Integer, Integer> assignment = new HashMap<>();
    public final Map<Integer, Set<Integer>> adj = new HashMap<>();
    public final Map<Integer, Set<Integer>> domains = new HashMap<>();
    private final DomainManager domainManager;
    private final AC3 ac3;

    public CSPBacktracker(Map<Integer, Integer> assignment,
                          Map<Integer, Set<Integer>> adj,
                          Map<Integer, Set<Integer>> domain) {
        this.domainManager = new DomainManager(assignment, domain);
        this.ac3 = new AC3(adj, domains, domainManager);
    }

    public boolean solve() {
        Deque<Arc> q = new ArrayDeque<>();
        for (int x : adj.keySet()) {
            for (int y : adj.get(x)) q.add(new Arc(x, y));
        }
        if (!ac3.enforceConsistency(q)) {
            domainManager.undoAllTrail();
            return false;
        }
        return backtrack();
    }

    private boolean backtrack() {
        if (assignment.size() == domains.size()) return true;

        Integer var = selectMRV();
        if (var == null) return false;
        int checkpoint = domainManager.trailSize();

        for (int val : orderLCV(var)) {
            if (!domains.get(var).contains(val)) continue;
            domainManager.assignValue(var, val);

            Deque<Arc> q = new ArrayDeque<>();
            for (int nb : adj.getOrDefault(var, Collections.emptySet()))
                q.add(new Arc(nb, var));

            if (ac3.enforceConsistency(q) && backtrack())
                return true;

            domainManager.undoToCheckpoint(checkpoint);
            assignment.remove(var);
        }

        return false;
    }

    private Integer selectMRV() {
        Integer bestVar = null;
        int bestSize = Integer.MAX_VALUE;
        for (int v : domains.keySet()) {
            if (assignment.containsKey(v)) continue;
            int size = domains.get(v).size();
            if (size < bestSize) {
                bestSize = size;
                bestVar = v;
            }
        }
        return bestVar;
    }

    private List<Integer> orderLCV(int var) {
        List<Integer> vals = new ArrayList<>(domains.get(var));
        vals.sort(Comparator.comparingInt(val ->
                (int) adj.getOrDefault(var, Set.of()).stream()
                        .filter(nb -> domains.get(nb).contains(val))
                        .count()));
        return vals;
    }
}
