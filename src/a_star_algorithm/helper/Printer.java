package a_star_algorithm.helper;

import a_star_algorithm.modul.Result;

import java.util.StringJoiner;

public class Printer {
    public static void printAnalysis(Result rU, Result rE, Result rM) {
        System.out.println("Analysis:");
        String costU = (rU.cost() == null ? "NO PATH" : String.valueOf(rU.cost()));
        String costE = (rE.cost() == null ? "NO PATH" : String.valueOf(rE.cost()));
        String costM = (rM.cost() == null ? "NO PATH" : String.valueOf(rM.cost()));
        System.out.println("  Costs: UCS=" + costU + ", Euclidean=" + costE + ", Manhattan=" + costM);
        System.out.println("  Efficiency (expanded): UCS=" + rU.expanded()
                + ", Euclidean=" + rE.expanded() + ", Manhattan=" + rM.expanded());
        System.out.println("  Efficiency (runtime s): UCS=" + String.format("%.6f", rU.runtimeS())
                + ", Euclidean=" + String.format("%.6f", rE.runtimeS())
                + ", Manhattan=" + String.format("%.6f", rM.runtimeS()));
        System.out.println();
    }

    public static void printResult(String mode, Result r) {
        System.out.println("MODE: " + mode);
        if (r.cost() == null) {
            System.out.println("Optimal cost: NO PATH");
        } else {
            double val = r.cost();
            if (Math.abs(val - Math.round(val)) < 1e-9) {
                System.out.println("Optimal cost: " + Math.round(val));
            } else {
                System.out.println("Optimal cost: " + val);
            }
        }
        if (r.path() != null) {
            StringJoiner sj = new StringJoiner(" -> ");
            for (Integer n : r.path()) sj.add(String.valueOf(n));
            System.out.println("Path: " + sj);
        }
        System.out.println("Expanded: " + r.expanded());
        System.out.println("Pushes: " + r.pushes());
        System.out.println("Max frontier: " + r.maxFrontier());
        System.out.printf("Runtime (s): %.6f%n", r.runtimeS());
        System.out.println();
    }
}
