/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze;

import maze.model.Maze;
import maze.algorithms.*;
import java.util.*;

public class MazeBenchmark {
    
    public static void main(String[] args) {
        int[] sizes = {10, 20, 50, 100};
        MazeAlgorithm[] algorithms = {
            new RecursiveBacktracker(),
            new PrimsAlgorithm(),
            new KruskalsAlgorithm(),
            new AldousBroder()
        };
        
        System.out.println("Maze Generation Algorithm Benchmark");
        System.out.println("===================================");
        
        for (int size : sizes) {
            System.out.println("\nTesting size: " + size + "x" + size);
            System.out.println("-".repeat(50));
            
            for (MazeAlgorithm algorithm : algorithms) {
                long totalTime = 0;
                int runs = 5;
                
                for (int i = 0; i < runs; i++) {
                    Maze maze = new Maze(size, size);
                    long startTime = System.nanoTime();
                    algorithm.generateMaze(maze);
                    long endTime = System.nanoTime();
                    totalTime += (endTime - startTime);
                }
                
                double avgTime = (totalTime / runs) / 1_000_000.0;
                System.out.printf("%-20s: %.2f ms%n", 
                    algorithm.getAlgorithmName(), avgTime);
            }
        }
    }
}