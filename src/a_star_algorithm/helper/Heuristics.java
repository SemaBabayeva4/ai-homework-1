package a_star_algorithm.helper;

import a_star_algorithm.modul.GraphData;

public class Heuristics {
    public static double hZero() {
        return 0.0;
    }

    public static double euclideanDist(int[] a, int[] b) {
        double dx = a[0] - b[0];
        double dy = a[1] - b[1];
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static double hEuclidean(int node, int goal, GraphData gd) {
        int[] an = gd.coordinates.get(node);
        int[] ag = gd.coordinates.get(goal);
        if (an == null || ag == null) return 0.0;
        return euclideanDist(an, ag);
    }

    public static double hManhattan(int node, int goal, GraphData gd) {
        int[] an = gd.coordinates.get(node);
        int[] ag = gd.coordinates.get(goal);
        if (an == null || ag == null) return 0.0;
        return Math.abs(an[0] - ag[0]) + Math.abs(an[1] - ag[1]);
    }
}
