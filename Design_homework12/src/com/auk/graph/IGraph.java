package com.auk.graph;

import java.util.List;
import java.util.Set;

public interface IGraph {
    void addEdge(String source, String destination);
    Set<String> getVertices(); // Added <String>
    List<String> getNeighbors(String vertex); // Added <String>
}