package a_star_algorithm;

import a_star_algorithm.helper.Parser;
import a_star_algorithm.helper.Printer;
import a_star_algorithm.helper.Validator;
import a_star_algorithm.modul.GraphData;
import a_star_algorithm.modul.Result;

import java.io.IOException;

import static a_star_algorithm.helper.Calculator.astar;
import static a_star_algorithm.helper.Heuristics.*;

public class AStarSearch {
    public static void main(String[] args) {
        try {
            String[] files = {
                    "src/a_star_algorithm/a_star_files/astar_medium.txt",
                    "src/a_star_algorithm/a_star_files/astar_small.txt"
            };
            for (String file : files) {
                System.out.println("======================================");
                System.out.println("Processing file: " + file);
                System.out.println("======================================");
                GraphData gd = Parser.parseFile(file);

                if (gd.source == null || gd.goal == null) {
                    System.err.println("Source or Destination missing in file: " + file);
                    continue;
                }
                Validator.checkHeuristicValidity(gd);

                Result rU = astar(gd, gd.source, gd.goal, (n, g) -> hZero());
                Printer.printResult("UCS", rU);

                Result rE = astar(gd, gd.source, gd.goal, (n, g) -> hEuclidean(n, g, gd));
                Printer.printResult("A* Euclidean", rE);

                Result rM = astar(gd, gd.source, gd.goal, (n, g) -> hManhattan(n, g, gd));
                Printer.printResult("A* Manhattan", rM);

                Printer.printAnalysis(rU, rE, rM);
            }
        } catch (IOException ex) {
            System.err.println("Error reading file: " + ex.getMessage());
        }
    }
}
