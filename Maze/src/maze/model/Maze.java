/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.model;

import java.util.*;
import maze.algorithms.MazeStep;

public class Maze {
    private final int width, height;
    private final Cell[][] grid;
    private long generationTime;
    private String algorithmUsed;
    private List<MazeStep> generationSteps = new ArrayList<>();
    
    public Maze(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new Cell[height][width];
        initializeGrid();
    }
    
    private void initializeGrid() {
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                grid[row][col] = new Cell(row, col);
            }
        }
    }
    
    public Cell getCell(int row, int col) {
        if (row >= 0 && row < height && col >= 0 && col < width) {
            return grid[row][col];
        }
        return null;
    }
    
    public List<Cell> getNeighbors(Cell cell) {
        List<Cell> neighbors = new ArrayList<>();
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        
        for (int[] dir : directions) {
            Cell neighbor = getCell(cell.row + dir[0], cell.col + dir[1]);
            if (neighbor != null) {
                neighbors.add(neighbor);
            }
        }
        return neighbors;
    }
    
    public List<Cell> getUnvisitedNeighbors(Cell cell) {
        List<Cell> neighbors = getNeighbors(cell);
        neighbors.removeIf(c -> c.visited);
        return neighbors;
    }
    
    // Animation methods
    public void addGenerationStep(MazeStep step) {
        generationSteps.add(step);
    }
    
    public List<MazeStep> getGenerationSteps() {
        return generationSteps;
    }
    
    public void clearGenerationSteps() {
        generationSteps.clear();
    }
    
    // Getters and setters
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Cell[][] getGrid() { return grid; }
    public long getGenerationTime() { return generationTime; }
    public void setGenerationTime(long time) { this.generationTime = time; }
    public String getAlgorithmUsed() { return algorithmUsed; }
    public void setAlgorithmUsed(String algorithm) { this.algorithmUsed = algorithm; }
}