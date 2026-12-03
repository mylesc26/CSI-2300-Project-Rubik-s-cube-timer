/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiks_cube_scrambler;

/**
 *
 * @author mylescollier
 */
public class Data 
{
    //Instance data for statistics window
    private double best;
    private double worst;
    private double average;
    private int solved;
    
    //constructor for the current state of the window
    public Data ()
    {
        this.best = 0.00;
        this.worst = 0.00;
        this.average = 0.00;
        this.solved = 0;   
        
    }
    
    /* methods for calculating best, worst, average, and solved
    I am waiting on the full implementation of my database class
    before I can begin to build out these methods*/
    
    // getter methods for the instance data    
    public double Getbest()
    {
        return best;
    }
    
    public double Getworst()
    {
        return worst;
    }
    
    public double Getaverage()
    {
        return average;
    }
    
    public int Getsolved()
    {
        return solved;
    }

}
