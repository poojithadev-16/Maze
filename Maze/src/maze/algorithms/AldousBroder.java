/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class AldousBroder implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        
        Random random = new Random();
        Cell current = maze.getCell(random.nextInt(maze.getHeight()), 
                                   random.nextInt(maze.getWidth()));
        current.visited = true;
        int visitedCount = 1;
        int totalCells = maze.getHeight() * maze.getWidth();
        
        while (visitedCount < totalCells) {
            List<Cell> neighbors = maze.getNeighbors(current);
            Cell next = neighbors.get(random.nextInt(neighbors.size()));
            
            if (!next.visited) {
                current.removeWall(next);
                next.visited = true;
                visitedCount++;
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
        return "Aldous-Broder Algorithm";
    }
}