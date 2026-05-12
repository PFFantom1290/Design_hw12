package com.auk.graph;

import java.util.*;

public class DirectedGraph implements IGraph {
    private final Map<String, List> adjList = new HashMap<>();

    @Override
    public void addEdge(String source, String destination) {
        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.putIfAbsent(destination, new ArrayList<>());
        adjList.get(source).add(destination);
    }

    @Override
    public Set<String> getVertices() {
        return adjList.keySet();
    }

    @Override
    public List<String> getNeighbors(String vertex) {
        return adjList.get(vertex);
    }
}