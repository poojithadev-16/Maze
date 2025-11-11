/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.visualization;

import maze.model.Maze;
import maze.model.Cell;
import javax.swing.*;
import java.awt.*;

public class MazePanel extends JPanel {
    private Maze maze;
    private int cellSize = 20;
    
    public MazePanel() {
        setBackground(Color.WHITE);
    }
    
    public void setMaze(Maze maze) {
        this.maze = maze;
        repaint();
    }
    
    public void setCellSize(int size) {
        this.cellSize = size;
        repaint();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        if (maze == null) return;
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                           RenderingHints.VALUE_ANTIALIAS_ON);
        
        for (int row = 0; row < maze.getHeight(); row++) {
            for (int col = 0; col < maze.getWidth(); col++) {
                drawCell(g2d, maze.getCell(row, col));
            }
        }
        
        g2d.setColor(Color.GREEN);
        g2d.fillRect(2, 2, cellSize - 4, cellSize - 4);
        
        g2d.setColor(Color.RED);
        g2d.fillRect((maze.getWidth() - 1) * cellSize + 2, 
                    (maze.getHeight() - 1) * cellSize + 2, 
                    cellSize - 4, cellSize - 4);
    }
    
    private void drawCell(Graphics2D g, Cell cell) {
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
    
    @Override
    public Dimension getPreferredSize() {
        if (maze != null) {
            return new Dimension(maze.getWidth() * cellSize + 1, 
                               maze.getHeight() * cellSize + 1);
        }
        return new Dimension(400, 400);
    }
}