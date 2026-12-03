/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiks_cube_scrambler;

/**
 *
 * @author mylescollier
 */

import java.util.Random;

public class Scramble    
{
     
    private static final String[] ScrambleMoves = {
        "U", "U'", "U2", "L", "L'", "L2",
        "R", "R'", "R2", "D", "D'", "D2",
        "B", "B'", "B2", "F", "F'", "F2"
    };
    
    
    String[] scramble = new String[25];
    
    
    public String generateScramble()
    {
        Random rand = new Random();

        for (int i = 0; i < scramble.length; i++) 
        {   
            String currentMove;
            int randomIndex = rand.nextInt(ScrambleMoves.length);
            currentMove = ScrambleMoves[randomIndex];
            
            if (i > 0)
            {   
                while (currentMove.charAt(0) == scramble[i - 1].charAt(0))
                {
                    int newRandomIndex = rand.nextInt(ScrambleMoves.length);
                    currentMove = ScrambleMoves[newRandomIndex];                    
                }               
            }
            scramble[i] = currentMove;            
        }
        return String.join(" ", scramble);
    }
    
    public String getScramble() 
    {
        Scramble myScramble = new Scramble();
        String result = myScramble.generateScramble();
        return result;
    }
            
}
