/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maze.visualization;

import maze.model.Maze;
import maze.algorithms.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MazeVisualizer extends JFrame {
    private MazePanel mazePanel;
    private JComboBox<String> algorithmComboBox;
    private JSpinner widthSpinner, heightSpinner;
    private JButton generateButton;
    private JTextArea statsArea;
    private JLabel timeLabel;
    
    private MazeAlgorithm[] algorithms = {
        new RecursiveBacktracker(),
        new PrimsAlgorithm(),
        new KruskalsAlgorithm(),
        new AldousBroder()
    };
    
    public MazeVisualizer() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Maze Generation Algorithms Comparison");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JPanel controlPanel = new JPanel(new FlowLayout());
        
        controlPanel.add(new JLabel("Algorithm:"));
        algorithmComboBox = new JComboBox<>();
        for (MazeAlgorithm algo : algorithms) {
            algorithmComboBox.addItem(algo.getAlgorithmName());
        }
        controlPanel.add(algorithmComboBox);
        
        controlPanel.add(new JLabel("Width:"));
        widthSpinner = new JSpinner(new SpinnerNumberModel(20, 5, 100, 5));
        controlPanel.add(widthSpinner);
        
        controlPanel.add(new JLabel("Height:"));
        heightSpinner = new JSpinner(new SpinnerNumberModel(20, 5, 100, 5));
        controlPanel.add(heightSpinner);
        
        generateButton = new JButton("Generate Maze");
        generateButton.addActionListener(this::generateMaze);
        controlPanel.add(generateButton);
        
        timeLabel = new JLabel("Generation Time: ");
        controlPanel.add(timeLabel);
        
        add(controlPanel, BorderLayout.NORTH);
        
        mazePanel = new MazePanel();
        add(new JScrollPane(mazePanel), BorderLayout.CENTER);
        
        statsArea = new JTextArea(10, 30);
        statsArea.setEditable(false);
        add(new JScrollPane(statsArea), BorderLayout.EAST);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void generateMaze(ActionEvent e) {
        int width = (Integer) widthSpinner.getValue();
        int height = (Integer) heightSpinner.getValue();
        int algorithmIndex = algorithmComboBox.getSelectedIndex();
        
        Maze maze = new Maze(width, height);
        MazeAlgorithm algorithm = algorithms[algorithmIndex];
        
        algorithm.generateMaze(maze);
        mazePanel.setMaze(maze);
        
        double timeMs = maze.getGenerationTime() / 1_000_000.0;
        timeLabel.setText(String.format("Generation Time: %.2f ms", timeMs));
        
        updateStatistics(maze);
    }
    
    private void updateStatistics(Maze maze) {
        StringBuilder stats = new StringBuilder();
        stats.append("=== Maze Statistics ===\n");
        stats.append("Algorithm: ").append(maze.getAlgorithmUsed()).append("\n");
        stats.append("Size: ").append(maze.getWidth()).append("x").append(maze.getHeight()).append("\n");
        stats.append("Cells: ").append(maze.getWidth() * maze.getHeight()).append("\n");
        stats.append(String.format("Time: %.2f ms\n", maze.getGenerationTime() / 1_000_000.0));
        
        statsArea.setText(stats.toString());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MazeVisualizer();
        });
    }
}