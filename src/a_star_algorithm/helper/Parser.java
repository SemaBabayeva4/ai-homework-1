package a_star_algorithm.helper;

import a_star_algorithm.modul.Edge;
import a_star_algorithm.modul.GraphData;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Parser {
    public static GraphData parseFile(String path) throws IOException {
        GraphData gd = new GraphData();
        List<String> lines = Files.readAllLines(Paths.get(path));
        for (String raw : lines) {
            String line = raw.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;
            String[] parts = line.split("\\s*,\\s*");
            if (parts.length == 0) continue;

            if (parts.length == 2) {

                if (parts[0].equalsIgnoreCase("S")) {
                    int sid = Integer.parseInt(parts[1]);
                    gd.source = sid;

                    gd.graph.putIfAbsent(sid, new ArrayList<>());
                } else if (parts[0].equalsIgnoreCase("D")) {
                    int did = Integer.parseInt(parts[1]);
                    gd.goal = did;
                    gd.graph.putIfAbsent(did, new ArrayList<>());
                } else {
                    int id = Integer.parseInt(parts[0]);
                    int cell = Integer.parseInt(parts[1]);
                    int x = cell / 10;
                    int y = cell % 10;
                    gd.coordinates.put(id, new int[]{x, y});
                    gd.graph.putIfAbsent(id, new ArrayList<>());
                }
            } else if (parts.length == 3) {

                int u = Integer.parseInt(parts[0]);
                int v = Integer.parseInt(parts[1]);
                double w = Double.parseDouble(parts[2]);
                gd.graph.putIfAbsent(u, new ArrayList<>());
                gd.graph.putIfAbsent(v, new ArrayList<>());
                gd.graph.get(u).add(new Edge(v, w));
                gd.graph.get(v).add(new Edge(u, w));
            }
        }
        return gd;
    }
}
