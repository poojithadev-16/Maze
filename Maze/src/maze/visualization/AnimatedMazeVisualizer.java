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

public class AnimatedMazeVisualizer extends JFrame {
    private AnimatedMazePanel mazePanel;
    private JComboBox<String> algorithmComboBox;
    private JSpinner widthSpinner, heightSpinner;
    private JButton generateButton, startAnimationButton, stopAnimationButton;
    private JSlider speedSlider;
    private JTextArea statsArea;
    private JLabel timeLabel, statusLabel;
    
    private MazeAlgorithm[] algorithms = {
        new AnimatedRecursiveBacktracker(),
        new AnimatedPrimsAlgorithm(),
        new AnimatedAldousBroder()
    };
    
    public AnimatedMazeVisualizer() {
        initializeUI();
    }
    
    private void initializeUI() {
        setTitle("Animated Maze Generation Algorithms");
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
        widthSpinner = new JSpinner(new SpinnerNumberModel(15, 5, 50, 5));
        controlPanel.add(widthSpinner);
        
        controlPanel.add(new JLabel("Height:"));
        heightSpinner = new JSpinner(new SpinnerNumberModel(15, 5, 50, 5));
        controlPanel.add(heightSpinner);
        
        generateButton = new JButton("Generate Maze");
        generateButton.addActionListener(this::generateMaze);
        controlPanel.add(generateButton);
        
        startAnimationButton = new JButton("Start Animation");
        startAnimationButton.addActionListener(e -> startAnimation());
        startAnimationButton.setEnabled(false);
        controlPanel.add(startAnimationButton);
        
        stopAnimationButton = new JButton("Stop Animation");
        stopAnimationButton.addActionListener(e -> stopAnimation());
        stopAnimationButton.setEnabled(false);
        controlPanel.add(stopAnimationButton);
        
        controlPanel.add(new JLabel("Speed:"));
        speedSlider = new JSlider(10, 500, 50);
        speedSlider.setMajorTickSpacing(100);
        speedSlider.setPaintTicks(true);
        controlPanel.add(speedSlider);
        
        timeLabel = new JLabel("Ready to generate");
        controlPanel.add(timeLabel);
        
        add(controlPanel, BorderLayout.NORTH);
        
        statusLabel = new JLabel("Status: No maze generated");
        add(statusLabel, BorderLayout.SOUTH);
        
        mazePanel = new AnimatedMazePanel();
        add(new JScrollPane(mazePanel), BorderLayout.CENTER);
        
        statsArea = new JTextArea(8, 25);
        statsArea.setEditable(false);
        add(new JScrollPane(statsArea), BorderLayout.EAST);
        
        pack();
        setLocationRelativeTo(null);
        setSize(800, 600);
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
        timeLabel.setText(String.format("Time: %.2f ms", timeMs));
        statusLabel.setText("Status: Maze generated - ready to animate");
        
        startAnimationButton.setEnabled(true);
        stopAnimationButton.setEnabled(false);
        
        updateStatistics(maze);
    }
    
    private void startAnimation() {
        mazePanel.setAnimationSpeed(speedSlider.getValue());
        mazePanel.startAnimation();
        startAnimationButton.setEnabled(false);
        stopAnimationButton.setEnabled(true);
        statusLabel.setText("Status: Animation running...");
    }
    
    private void stopAnimation() {
        mazePanel.stopAnimation();
        startAnimationButton.setEnabled(true);
        stopAnimationButton.setEnabled(false);
        statusLabel.setText("Status: Animation stopped");
    }
    
    private void updateStatistics(Maze maze) {
        StringBuilder stats = new StringBuilder();
        stats.append("=== Maze Statistics ===\n");
        stats.append("Algorithm: ").append(maze.getAlgorithmUsed()).append("\n");
        stats.append("Size: ").append(maze.getWidth()).append("x").append(maze.getHeight()).append("\n");
        stats.append("Cells: ").append(maze.getWidth() * maze.getHeight()).append("\n");
        stats.append(String.format("Time: %.2f ms\n", maze.getGenerationTime() / 1_000_000.0));
        stats.append("Steps: ").append(maze.getGenerationSteps().size()).append("\n");
        
        statsArea.setText(stats.toString());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AnimatedMazeVisualizer();
        });
    }
}