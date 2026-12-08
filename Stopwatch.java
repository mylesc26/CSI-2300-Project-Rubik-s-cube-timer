*/
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiks_cube_scrambler;

/**
 * Handles the stopwatch functionality and tracks solve statistics.
 * Stores solve times and calculates the best, worst, and average times.
 *
 * @author mylescollier
 */

import java.util.ArrayList;

public class Stopwatch 
{
    // Instance variables used to store stopwatch statistics and its current state.
    private double best;
    private double worst;
    private double average;
    private int solved;
    private boolean running;
    private long startTime;

    // ArrayList that stores the time, in seconds, for every completed solve.
    private ArrayList<Double> solveTimes = new ArrayList<>();
    
    // Initializes all statistics and sets the stopwatch to its stopped state.
    public Stopwatch()
    {
        this.best = 0.00;
        this.worst = 0.00;
        this.average = 0.00;
        this.solved = 0;
        this.running = false;       
    }
    
    // Starts the stopwatch by recording the current system time.
    public void start()
    {
        startTime = System.nanoTime();
        running = true;
    }
    
    // Stops the stopwatch and records the completed solve time.
    public void stop()
    {
        // Only records a solve if the stopwatch is currently running.
        if(running)
        {
            // Calculates the elapsed time using the difference between the start and end times.
            long endTime = System.nanoTime();
            long elapsedTime = endTime - startTime;

            // Converts nanoseconds into seconds.
            double solveTime = elapsedTime / 1_000_000_000.0;

            // Stores the solve time and increases the completed solve count.
            solveTimes.add(solveTime);
            solved++;

            // Updates the average using the five most recent solves.
            calculateAverage();
            
            // Sets the first completed solve as the initial best time.
            if (solved == 1) 
            {
                best = solveTime;
            }
            
            // Updates the best time if the current solve is faster.
            if (solveTime < best)
            {
                best = solveTime;
            }
            
            // Updates the worst time if the current solve is slower.
            if (solveTime > worst)
            {
                worst = solveTime;
            }
            
            // Changes the stopwatch state to stopped.
            running = false;
        }
    }
    
    // Calculates the average of the five most recent solve times.
    public void calculateAverage() 
    {
        // An average is calculated only after at least five solves are recorded.
        if (solveTimes.size() >= 5) 
        {
            double total = 0;

            // Determines the index where the most recent five solves begin.
            int startIndex = solveTimes.size() - 5;

            // Adds the five most recent solve times together.
            for (int i = startIndex; i < solveTimes.size(); i++) 
            {
                total += solveTimes.get(i);
            }

            // Divides the total by five to calculate the average.
            average = total / 5;
        }
    }
    
    // Clears all recorded solve times and resets the stopwatch statistics.
    public void clear()
    {
        solveTimes.clear();
        best = 0.00;
        worst = 0.00;
        average = 0.00;
        solved = 0;
        running = false;
    }

    // Returns the current stopwatch time or the most recently completed solve time.
    public double getCurrentTime() 
    {
        // If the stopwatch is running, calculates the elapsed time since it started.
        if (running) 
        {
            return (System.nanoTime() - startTime) / 1_000_000_000.0;
        }

        // Returns zero if no solves have been completed.
        if (solveTimes.isEmpty()) 
        {
            return 0.0;
        }

        // Returns the most recently recorded solve time.
        return solveTimes.get(solveTimes.size() - 1);
    }
    
    // Returns the fastest completed solve time.
    public double getBest()
    {
        return best;
    }
    
    // Returns the slowest completed solve time.
    public double getWorst()
    {
        return worst;
    }
    
    // Returns the average of the five most recent solves.
    public double getAverage()
    {
        return average;
    }
    
    // Returns the total number of completed solves.
    public int getSolved()
    {
        return solved;
    }
    
    // Returns whether the stopwatch is currently running.
    public boolean isRunning() 
    {
        return running;
    }
}
