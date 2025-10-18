package a_star_algorithm.modul;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GraphData {
    public final Map<Integer, List<Edge>> graph = new HashMap<>();
    public final Map<Integer, int[]> coordinates = new HashMap<>();
    public Integer source = null;
    public Integer goal = null;
}