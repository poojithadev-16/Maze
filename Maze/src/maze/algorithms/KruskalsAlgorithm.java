/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class KruskalsAlgorithm implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    private static class Edge {
        Cell cell1, cell2;
        
        Edge(Cell c1, Cell c2) {
            this.cell1 = c1;
            this.cell2 = c2;
        }
    }
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        
        List<Edge> edges = new ArrayList<>();
        Map<Cell, Set<Cell>> sets = new HashMap<>();
        Random random = new Random();
        
        for (int row = 0; row < maze.getHeight(); row++) {
            for (int col = 0; col < maze.getWidth(); col++) {
                Cell cell = maze.getCell(row, col);
                Set<Cell> set = new HashSet<>();
                set.add(cell);
                sets.put(cell, set);
                
                if (col < maze.getWidth() - 1) {
                    edges.add(new Edge(cell, maze.getCell(row, col + 1)));
                }
                if (row < maze.getHeight() - 1) {
                    edges.add(new Edge(cell, maze.getCell(row + 1, col)));
                }
            }
        }
        
        Collections.shuffle(edges, random);
        
        for (Edge edge : edges) {
            Set<Cell> set1 = sets.get(edge.cell1);
            Set<Cell> set2 = sets.get(edge.cell2);
            
            if (set1 != set2) {
                edge.cell1.removeWall(edge.cell2);
                
                set1.addAll(set2);
                for (Cell cell : set2) {
                    sets.put(cell, set1);
                }
            }
        }
        
        long endTime = System.nanoTime();
        maze.setGenerationTime(endTime - startTime);
        maze.setAlgorithmUsed(getAlgorithmName());
    }
    
    @Override
    public List<MazeStep> getGenerationSteps() {
        return steps;
    }
    
    @Override
    public String getAlgorithmName() {
        return "Kruskal's Algorithm";
    }
}