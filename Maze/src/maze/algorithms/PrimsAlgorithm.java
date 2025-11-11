/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class PrimsAlgorithm implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        
        Random random = new Random();
        List<Cell> frontier = new ArrayList<>();
        
        Cell start = maze.getCell(random.nextInt(maze.getHeight()), 
                                 random.nextInt(maze.getWidth()));
        start.visited = true;
        addFrontier(maze, start, frontier);
        
        while (!frontier.isEmpty()) {
            Cell current = frontier.remove(random.nextInt(frontier.size()));
            List<Cell> visitedNeighbors = getVisitedNeighbors(maze, current);
            
            if (!visitedNeighbors.isEmpty()) {
                Cell neighbor = visitedNeighbors.get(random.nextInt(visitedNeighbors.size()));
                current.removeWall(neighbor);
                current.visited = true;
            }
            
            addFrontier(maze, current, frontier);
        }
        
        long endTime = System.nanoTime();
        maze.setGenerationTime(endTime - startTime);
        maze.setAlgorithmUsed(getAlgorithmName());
    }
    
    private void addFrontier(Maze maze, Cell cell, List<Cell> frontier) {
        for (Cell neighbor : maze.getNeighbors(cell)) {
            if (!neighbor.visited && !frontier.contains(neighbor)) {
                frontier.add(neighbor);
            }
        }
    }
    
    private List<Cell> getVisitedNeighbors(Maze maze, Cell cell) {
        List<Cell> neighbors = maze.getNeighbors(cell);
        neighbors.removeIf(c -> !c.visited);
        return neighbors;
    }
    
    @Override
    public List<MazeStep> getGenerationSteps() {
        return steps;
    }
    
    @Override
    public String getAlgorithmName() {
        return "Prim's Algorithm";
    }
}