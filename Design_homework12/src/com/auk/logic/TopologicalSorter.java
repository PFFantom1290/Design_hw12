package com.auk.logic;

import com.auk.graph.IGraph;
import java.util.*;

public class TopologicalSorter {
    public List sort(IGraph graph) {
        List result = new ArrayList<>();
        Set visited = new HashSet<>();

        for (String vertex : graph.getVertices()) {
            if (!visited.contains(vertex)) {
                dfs(vertex, visited, result, graph);
            }
        }

        // The order is reversed because DFS finishes deeper nodes first
        Collections.reverse(result);
        return result;
    }

    private void dfs(String current, Set<String> visited, List<String> result, IGraph graph) {
        visited.add(current);

        for (String neighbor : graph.getNeighbors(current)) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, visited, result, graph);
            }
        }

        result.add(current);
    }
}