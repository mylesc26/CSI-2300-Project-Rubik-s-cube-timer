/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiks_cube_scrambler;

/**
 *
 * @author mylescollier
 */

import java.util.ArrayList;

public class Stopwatch 
{
    //Instance data for statistics window
    private double best;
    private double worst;
    private double average;
    private int solved;
    private boolean running;
    private long startTime;
    private ArrayList<Double> solveTimes = new ArrayList<>();
    
    //constructor for the current state of the window
    public Stopwatch()
    {
        this.best = 0.00;
        this.worst = 0.00;
        this.average = 0.00;
        this.solved = 0;
        this.running = false;       
    }
    
    //method for the stopwatch start
    public void start()
    {
        startTime = System.nanoTime();
        running = true;
    }
    
    //method for the stopwatch stop
    public void stop()
    {
        if(running)
        {
            long endTime = System.nanoTime();
            long elapsedTime = endTime - startTime;
            double solveTime = elapsedTime / 1_000_000_000.0;
            solveTimes.add(solveTime);
            solved++;
            calculateAverage();
            
            if (solved == 1) 
            {
                best = solveTime;
            }
            
            if (solveTime < best)
            {
                best = solveTime;
            }
            
            if (solveTime > worst)
            {
                worst = solveTime;
            }
            
            running = false;
        }
    }
    
    //method for calculating the average of the last five solves
    public void calculateAverage() 
    {
        if (solveTimes.size() >= 5) 
        {
            double total = 0;
            int startIndex = solveTimes.size() - 5;

            for (int i = startIndex; i < solveTimes.size(); i++) 
            {
                total += solveTimes.get(i);
            }

            average = total / 5;
        }
    }
    
    
    //method for clearing all of the start times
    public void clear()
    {
        solveTimes.clear();
        best = 0.00;
        worst = 0.00;
        average = 0.00;
        solved = 0;
        running = false;
    }

    //timer functionality
    public double getCurrentTime() 
    {
        if (running) 
        {
            return (System.nanoTime() - startTime) / 1_000_000_000.0;
        }

        if (solveTimes.isEmpty()) 
        {
            return 0.0;
        }

        return solveTimes.get(solveTimes.size() - 1);
    }
    
    // getter methods for the instance data    
    public double getBest()
    {
        return best;
    }
    
    public double getWorst()
    {
        return worst;
    }
    
    public double getAverage()
    {
        return average;
    }
    
    public int getSolved()
    {
        return solved;
    }
    
    public boolean isRunning() 
    {
        return running;
    }
}
