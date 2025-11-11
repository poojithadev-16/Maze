/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.visualization;

import maze.model.Maze;
import maze.model.Cell;
import maze.algorithms.MazeStep;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AnimatedMazePanel extends JPanel {
    private Maze maze;
    private int cellSize = 20;
    private List<MazeStep> steps;
    private int currentStep = 0;
    private Timer animationTimer;
    private boolean isAnimating = false;
    
    private final Color VISITED_COLOR = new Color(173, 216, 230);
    private final Color CURRENT_COLOR = new Color(144, 238, 144);
    private final Color BACKTRACK_COLOR = new Color(255, 182, 193);
    private final Color FRONTIER_COLOR = new Color(255, 255, 150);
    
    public AnimatedMazePanel() {
        setBackground(Color.WHITE);
    }
    
    public void setMaze(Maze maze) {
        this.maze = maze;
        this.steps = maze.getGenerationSteps();
        this.currentStep = 0;
        this.isAnimating = false;
        repaint();
    }
    
    public void startAnimation() {
        if (steps == null || steps.isEmpty()) return;
        
        if (animationTimer != null) {
            animationTimer.stop();
        }
        
        currentStep = 0;
        isAnimating = true;
        
        animationTimer = new Timer(50, e -> {
            if (currentStep < steps.size()) {
                repaint();
                currentStep++;
            } else {
                animationTimer.stop();
                isAnimating = false;
            }
        });
        
        animationTimer.start();
    }
    
    public void stopAnimation() {
        if (animationTimer != null) {
            animationTimer.stop();
            isAnimating = false;
        }
    }
    
    public void setAnimationSpeed(int delayMs) {
        if (animationTimer != null) {
            animationTimer.setDelay(delayMs);
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (maze == null) return;
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                           RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawBaseMaze(g2d);
        
        if (isAnimating && steps != null) {
            drawAnimation(g2d);
        }
        
        drawStartEndPoints(g2d);
    }
    
    private void drawBaseMaze(Graphics2D g) {
        for (int row = 0; row < maze.getHeight(); row++) {
            for (int col = 0; col < maze.getWidth(); col++) {
                drawCellWalls(g, maze.getCell(row, col));
            }
        }
    }
    
    private void drawAnimation(Graphics2D g) {
        for (int i = 0; i < currentStep; i++) {
            MazeStep step = steps.get(i);
            int x = step.col * cellSize;
            int y = step.row * cellSize;
            
            switch (step.action) {
                case "visit":
                    g.setColor(VISITED_COLOR);
                    g.fillRect(x + 1, y + 1, cellSize - 2, cellSize - 2);
                    break;
                case "current":
                    g.setColor(CURRENT_COLOR);
                    g.fillRect(x + 1, y + 1, cellSize - 2, cellSize - 2);
                    break;
                case "backtrack":
                    g.setColor(BACKTRACK_COLOR);
                    g.fillRect(x + 1, y + 1, cellSize - 2, cellSize - 2);
                    break;
                case "frontier":
                    g.setColor(FRONTIER_COLOR);
                    g.fillRect(x + 1, y + 1, cellSize - 2, cellSize - 2);
                    break;
                case "remove-wall":
                    break;
            }
        }
    }
    
    private void drawCellWalls(Graphics2D g, Cell cell) {
        int x = cell.col * cellSize;
        int y = cell.row * cellSize;
        
        g.setColor(Color.BLACK);
        
        if (cell.northWall) {
            g.drawLine(x, y, x + cellSize, y);
        }
        if (cell.southWall) {
            g.drawLine(x, y + cellSize, x + cellSize, y + cellSize);
        }
        if (cell.eastWall) {
            g.drawLine(x + cellSize, y, x + cellSize, y + cellSize);
        }
        if (cell.westWall) {
            g.drawLine(x, y, x, y + cellSize);
        }
    }
    
    private void drawStartEndPoints(Graphics2D g) {
        g.setColor(Color.GREEN);
        g.fillRect(2, 2, cellSize - 4, cellSize - 4);
        
        g.setColor(Color.RED);
        g.fillRect((maze.getWidth() - 1) * cellSize + 2, 
                  (maze.getHeight() - 1) * cellSize + 2, 
                  cellSize - 4, cellSize - 4);
    }
    
    @Override
    public Dimension getPreferredSize() {
        if (maze != null) {
            return new Dimension(maze.getWidth() * cellSize + 1, 
                               maze.getHeight() * cellSize + 1);
        }
        return new Dimension(400, 400);
    }
}