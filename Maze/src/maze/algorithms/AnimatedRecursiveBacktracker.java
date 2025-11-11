/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import maze.model.Cell;
import java.util.*;

public class AnimatedRecursiveBacktracker implements MazeAlgorithm {
    private List<MazeStep> steps = new ArrayList<>();
    
    @Override
    public void generateMaze(Maze maze) {
        long startTime = System.nanoTime();
        maze.clearGenerationSteps();
        steps.clear();
        
        Stack<Cell> stack = new Stack<>();
        Random random = new Random();
        
        Cell start = maze.getCell(0, 0);
        start.visited = true;
        stack.push(start);
        
        maze.addGenerationStep(new MazeStep(start.row, start.col, "visit", "start"));
        
        while (!stack.isEmpty()) {
            Cell current = stack.peek();
            
            maze.addGenerationStep(new MazeStep(current.row, current.col, "current", ""));
            
            List<Cell> neighbors = maze.getUnvisitedNeighbors(current);
            
            if (neighbors.isEmpty()) {
                Cell backtracked = stack.pop();
                maze.addGenerationStep(new MazeStep(backtracked.row, backtracked.col, "backtrack", ""));
            } else {
                Cell next = neighbors.get(random.nextInt(neighbors.size()));
                
                maze.addGenerationStep(new MazeStep(current.row, current.col, "remove-wall", 
                    next.row + "," + next.col));
                
                current.removeWall(next);
                next.visited = true;
                stack.push(next);
                
                maze.addGenerationStep(new MazeStep(next.row, next.col, "visit", ""));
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
        return "Animated Recursive Backtracker";
    }
}