    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class RecursiveBacktracker implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        
        Stack<Cell> stack = new Stack<>();
        Random random = new Random();
        
        Cell start = maze.getCell(0, 0);
        start.visited = true;
        stack.push(start);
        
        while (!stack.isEmpty()) {
            Cell current = stack.peek();
            List<Cell> neighbors = maze.getUnvisitedNeighbors(current);
            
            if (neighbors.isEmpty()) {
                stack.pop();
            } else {
                Cell next = neighbors.get(random.nextInt(neighbors.size()));
                current.removeWall(next);
                next.visited = true;
                stack.push(next);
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
        return "Recursive Backtracker";
    }
}