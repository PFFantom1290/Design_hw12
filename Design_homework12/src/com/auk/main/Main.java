package com.auk.main;

import com.auk.graph.DirectedGraph;
import com.auk.graph.IGraph;
import com.auk.logic.TopologicalSorter;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        IGraph courseGraph = new DirectedGraph();
        String inputFile = "input.txt";
        String outputFile = "output.txt";

        // Read the courses from the file
        try (Scanner scanner = new Scanner(new File(inputFile))) {
            while (scanner.hasNext()) {
                String prereq = scanner.next();
                String nextCourse = scanner.next();
                courseGraph.addEdge(prereq, nextCourse);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find input file: " + inputFile);
            return;
        }

        // Run the sorting logic
        TopologicalSorter sorter = new TopologicalSorter();
        List<String> sortedCourses = sorter.sort(courseGraph);

        // Write the result to the output file
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            writer.println("Recommended Course Sequence:");
            for (String course : sortedCourses) {
                writer.println(course);
            }
            System.out.println("Sequence successfully written to " + outputFile);
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}