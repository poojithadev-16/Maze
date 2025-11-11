/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

public class MazeStep {
    public final int row;
    public final int col;
    public final String action;
    public final String data;
    
    public MazeStep(int row, int col, String action, String data) {
        this.row = row;
        this.col = col;
        this.action = action;
        this.data = data;
    }
}
