package a_star_algorithm.helper;

import a_star_algorithm.modul.Edge;
import a_star_algorithm.modul.GraphData;
import a_star_algorithm.modul.PQNode;
import a_star_algorithm.modul.Result;

import java.util.*;
import java.util.function.BiFunction;

public class Calculator {
    public static Result astar(GraphData gd, int source, int goal,
                               BiFunction<Integer, Integer, Double> heuristic) {
        final double EPS = 1e-9;
        long t0 = System.nanoTime();

        Map<Integer, Double> gCost = new HashMap<>();
        Map<Integer, Integer> parent = new HashMap<>();

        for (Integer node : gd.graph.keySet()) gCost.put(node, Double.POSITIVE_INFINITY);
        if (!gCost.containsKey(source)) {
            double runtime = (System.nanoTime() - t0) / 1e9;
            return new Result(null, null, 0, 0, 0, runtime);
        }
        gCost.put(source, 0.0);

        Comparator<PQNode> cmp = (a, b) -> {
            int c = Double.compare(a.f(), b.f());
            if (c != 0) return c;
            if (a.tie() != b.tie()) return Integer.compare(a.tie(), b.tie());
            return Double.compare(a.g(), b.g());
        };
        PriorityQueue<PQNode> heap = new PriorityQueue<>(cmp);

        double f0 = gCost.get(source) + heuristic.apply(source, goal);
        heap.add(new PQNode(f0, source, 0.0, source));
        int pushes = 1;
        int expanded = 0;
        int maxFrontier = heap.size();

        while (!heap.isEmpty()) {
            PQNode top = heap.poll();
            if (top == null) break;
            double bestG = gCost.getOrDefault(top.id(), Double.POSITIVE_INFINITY);
            if (Math.abs(top.g() - bestG) > EPS) {
                continue;
            }
            expanded++;
            if (top.id() == goal) {
                double runtime = (System.nanoTime() - t0) / 1e9;
                List<Integer> path = reconstructPath(parent, source, goal);
                return new Result(gCost.get(goal), path, expanded, pushes, maxFrontier, runtime);
            }
            List<Edge> neighbors = gd.graph.getOrDefault(top.id(), Collections.emptyList());
            for (Edge e : neighbors) {
                int nb = e.to();
                double tentative = gCost.get(top.id()) + e.weight();
                if (tentative + EPS < gCost.getOrDefault(nb, Double.POSITIVE_INFINITY)) {
                    gCost.put(nb, tentative);
                    parent.put(nb, top.id());
                    double fnb = tentative + heuristic.apply(nb, goal);
                    heap.add(new PQNode(fnb, nb, tentative, nb));
                    pushes++;
                }
            }
            if (heap.size() > maxFrontier) maxFrontier = heap.size();
        }

        double runtime = (System.nanoTime() - t0) / 1e9;
        return new Result(null, null, expanded, pushes, maxFrontier, runtime);
    }

    private static List<Integer> reconstructPath(Map<Integer, Integer> parent, int s, int d) {
        if (s == d) return Collections.singletonList(s);
        if (!parent.containsKey(d)) return null;
        LinkedList<Integer> path = new LinkedList<>();
        int cur = d;
        path.addFirst(cur);
        while (cur != s) {
            Integer p = parent.get(cur);
            if (p == null) return null;
            cur = p;
            path.addFirst(cur);
        }
        return path;
    }
}
