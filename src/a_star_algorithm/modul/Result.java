package a_star_algorithm.modul;

import java.util.List;

public record Result(
        Double cost,
        List<Integer> path,
        int expanded,
        int pushes,
        int maxFrontier,
        double runtimeS) {
}