/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.algorithms;

import maze.model.Maze;
import java.util.List;

public interface MazeAlgorithm {
    void generateMaze(Maze maze);
    String getAlgorithmName();
    List<MazeStep> getGenerationSteps();
}