/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiks_cube_scrambler;

/**
 *
 * @author mylescollier
 */

/**
 * Generates random Rubik's Cube scrambles. Each scramble contains 25 moves and
 * prevents consecutive moves from using the same face of the cube.
 *
 * @author mylescollier
 */

import java.util.Random;

public class Scramble    
{
    // All possible moves that can be selected when generating a scramble.
    // Each face has three possible moves: clockwise, counterclockwise, and double turn. 
    private static final String[] ScrambleMoves = {
        "U", "U'", "U2", "L", "L'", "L2",
        "R", "R'", "R2", "D", "D'", "D2",
        "B", "B'", "B2", "F", "F'", "F2"
    };
    
    // Array that stores the 25 moves in the generated scramble.
    String[] scramble = new String[25];
    
    // Generates a new scramble by randomly selecting 25 moves.
    public String generateScramble()
    {
        Random rand = new Random();
        
        // Loops through every position in the scramble array.
        for (int i = 0; i < scramble.length; i++) 
        {   
            String currentMove;
            
            // Selects a random move from the available moves.
            int randomIndex = rand.nextInt(ScrambleMoves.length);
            currentMove = ScrambleMoves[randomIndex];
            
            // Prevents two consecutive moves from using the same cube face.
            if (i > 0)
            {   
                // Compares the face of the current move with the previous move.
                // If they match, another random move is selected.
                while (currentMove.charAt(0) == scramble[i - 1].charAt(0))
                {
                    int newRandomIndex = rand.nextInt(ScrambleMoves.length);
                    currentMove = ScrambleMoves[newRandomIndex];                    
                }               
            }
            
            // Stores the selected move in the current position of the array.
            scramble[i] = currentMove;            
        }
        
        // Combines all 25 moves into one String, separated by two spaces.

        return String.join("  ", scramble);
    }
    
    // Generates a new scramble and returns it as a String.
    public String getScramble() 
    {
        // Creates a Scramble object to generate a fresh scramble.
        Scramble myScramble = new Scramble();
        String result = myScramble.generateScramble();
        return result;
    }
            
}
