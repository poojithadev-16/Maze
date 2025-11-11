/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.model;

public class Cell {
    public final int row, col;
    public boolean northWall = true;
    public boolean southWall = true;
    public boolean eastWall = true;
    public boolean westWall = true;
    public boolean visited = false;
    
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }
    
    public void removeWall(Cell other) {
        if (row == other.row) {
            if (col == other.col - 1) {
                eastWall = false;
                other.westWall = false;
            } else if (col == other.col + 1) {
                westWall = false;
                other.eastWall = false;
            }
        } else if (col == other.col) {
            if (row == other.row - 1) {
                southWall = false;
                other.northWall = false;
            } else if (row == other.row + 1) {
                northWall = false;
                other.southWall = false;
            }
        }
    }
}