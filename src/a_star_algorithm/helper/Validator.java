package a_star_algorithm.helper;

import a_star_algorithm.modul.Edge;
import a_star_algorithm.modul.GraphData;

import java.util.List;
import java.util.Map;

public class Validator {
    public static void checkHeuristicValidity(GraphData gd) {
        boolean euclidOK = true;
        boolean manhOK = true;
        for (Map.Entry<Integer, List<Edge>> ent : gd.graph.entrySet()) {
            int u = ent.getKey();
            for (Edge e : ent.getValue()) {
                int v = e.to();
                double w = e.weight();
                int[] cu = gd.coordinates.get(u);
                int[] cv = gd.coordinates.get(v);
                if (cu == null || cv == null) continue;
                double eu = Heuristics.euclideanDist(cu, cv);
                double man = Math.abs(cu[0] - cv[0]) + Math.abs(cu[1] - cv[1]);
                if (w + 1e-9 < eu) euclidOK = false;
                if (w + 1e-9 < man) manhOK = false;
            }
        }
        System.out.println("Heuristic validity check:");
        System.out.println("  Euclidean admissible (w(u,v) >= euclidean(u,v) for all edges)? " + (euclidOK ? "YES" : "NO"));
        System.out.println("  Manhattan admissible (w(u,v) >= manhattan(u,v) for all edges)? " + (manhOK ? "YES" : "NO"));
        System.out.println();
    }
}
