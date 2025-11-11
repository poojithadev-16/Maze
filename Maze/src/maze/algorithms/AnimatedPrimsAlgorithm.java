/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class AnimatedPrimsAlgorithm implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        maze.clearGenerationSteps();
        steps.clear();
        
        Random random = new Random();
        List<Cell> frontier = new ArrayList<>();
        
        Cell start = maze.getCell(random.nextInt(maze.getHeight()), 
                                 random.nextInt(maze.getWidth()));
        start.visited = true;
        maze.addGenerationStep(new MazeStep(start.row, start.col, "visit", "start"));
        
        addFrontier(maze, start, frontier);
        
        while (!frontier.isEmpty()) {
            Cell current = frontier.remove(random.nextInt(frontier.size()));
            
            maze.addGenerationStep(new MazeStep(current.row, current.col, "current", "frontier"));
            
            List<Cell> visitedNeighbors = getVisitedNeighbors(maze, current);
            
            if (!visitedNeighbors.isEmpty()) {
                Cell neighbor = visitedNeighbors.get(random.nextInt(visitedNeighbors.size()));
                
                maze.addGenerationStep(new MazeStep(current.row, current.col, "remove-wall", 
                    neighbor.row + "," + neighbor.col));
                
                current.removeWall(neighbor);
                current.visited = true;
                
                maze.addGenerationStep(new MazeStep(current.row, current.col, "visit", ""));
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
                maze.addGenerationStep(new MazeStep(neighbor.row, neighbor.col, "frontier", ""));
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
        return "Animated Prim's Algorithm";
    }
}