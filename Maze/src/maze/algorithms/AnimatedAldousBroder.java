/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class AnimatedAldousBroder implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        maze.clearGenerationSteps();
        steps.clear();
        
        Random random = new Random();
        Cell current = maze.getCell(random.nextInt(maze.getHeight()), 
                                   random.nextInt(maze.getWidth()));
        current.visited = true;
        maze.addGenerationStep(new MazeStep(current.row, current.col, "visit", "start"));
        
        int visitedCount = 1;
        int totalCells = maze.getHeight() * maze.getWidth();
        
        while (visitedCount < totalCells) {
            maze.addGenerationStep(new MazeStep(current.row, current.col, "current", ""));
            
            List<Cell> neighbors = maze.getNeighbors(current);
            Cell next = neighbors.get(random.nextInt(neighbors.size()));
            
            if (!next.visited) {
                maze.addGenerationStep(new MazeStep(current.row, current.col, "remove-wall", 
                    next.row + "," + next.col));
                
                current.removeWall(next);
                next.visited = true;
                visitedCount++;
                
                maze.addGenerationStep(new MazeStep(next.row, next.col, "visit", ""));
            } else {
                maze.addGenerationStep(new MazeStep(next.row, next.col, "move", "already-visited"));
            }
            
            current = next;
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
        return "Animated Aldous-Broder Algorithm";
    }
}