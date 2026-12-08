/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.rubiks_cube_scrambler;

/**
 * Stores the information for all PLL cases.
 * Contains the case names, algorithms, and pattern categories
 * used by the application to organize and display PLL cases.
 */
public class PLLCases 
{
    // Array containing the names of all PLL cases.
    // Cases are organized into their respective pattern categories.
    private final String[] caseNames = {
        // Adjacent Swaps
        "PLL Aa", "PLL Ab", "PLL F",
        "PLL Ga", "PLL Gb", "PLL Gc", "PLL Gd",
        "PLL Ja", "PLL Jb", "PLL Ra", "PLL Rb", "PLL T",
        
        // Opposite Swaps
        "PLL E", "PLL Na", "PLL Nb", "PLL V", "PLL Y",
        
        // EPLL
        "PLL H", "PLL Ua", "PLL Ub", "PLL Z",
    };
    
    // Array containing the algorithm for each PLL case.
    // Each algorithm corresponds to the case at the same index
    // in the caseNames array.
    private final String[] algorithms = {
        // Adjacent Swaps
        "x (R' U R') D2 (R U' R') D2 R2 x'",
        "x R2 D2 (R U R') D2 (R U' R) x'",
        "y (R' U' F') (R U R' U') R' F R2 (U' R' U') (R U R' U) R",
        "R2 (U R' U R' U' R U') R2 D (U' R' U R) D'",
        "(R' U' R U) D' R2 (U R' U R U' R U') R2 D",
        "R2 (U' R U' R U R' U) R2 D' (U R U' R') D",
        "(R U R' U') D R2 (U' R U' R' U R' U) R2 D'",
        "y (R' U L') U2 (R U' R') U2 R L",
        "(R U R' F') (R U R' U') R' F R2 U' R'",
        "y (R U' R' U') (R U R D) (R' U' R D') (R' U2 R')",
        "(R' U2) (R U2) (R' F R) (U R' U' R') F' R2",
        "(R U R' U') (R' F R2) (U' R' U') (R U R' F')",
        
        // Opposite Swaps
        "y x' (R U' R' D) (R U R' D') (R U R' D) (R U' R' D') x",
        "(R U R' U) (R U R' F') (R U R' U') R' F R2 U' R' U2 (R U' R')",
        "(R' U R U' R') (F' U' F) (R U R') (F R' F') (R U' R)",
        "(R' U R' U') (R D' R' D) (R' U D') (R2 U' R2) D R2",
        "F R (U' R' U') (R U R' F') (R U R' U') (R' F R F')",
        
        // EPLL
        "(M2 U' M2) U2 (M2 U' M2)",
        "y2 (M2 U M) U2 (M' U M2)",
        "y2 (M2 U' M) U2 (M' U' M2)",
        "(M2 U) (M2 U) (M' U2) M2 (U2 M')"
    };
    
    // Array identifying the pattern category of each PLL case.
    // Each entry corresponds to the case at the same index
    // in both the caseNames and algorithms arrays.
    private final String[] patternCategories = {
        // Adjacent Swaps
        "Adjacent Swaps", "Adjacent Swaps", "Adjacent Swaps",
        "Adjacent Swaps", "Adjacent Swaps", "Adjacent Swaps", "Adjacent Swaps",
        "Adjacent Swaps", "Adjacent Swaps", "Adjacent Swaps", "Adjacent Swaps",
        "Adjacent Swaps",
        
        // Opposite Swaps
        "Opposite Swaps", "Opposite Swaps", "Opposite Swaps",
        "Opposite Swaps", "Opposite Swaps",
        
        // EPLL
        "EPLL", "EPLL", "EPLL", "EPLL"
    };
    
    // Array containing each unique PLL pattern category.
    // Used to organize the PLL cases in the application.
    private final String[] categories = {
        "Adjacent Swaps",
        "Opposite Swaps",
        "EPLL"
    };
    
    // Returns the list of PLL pattern categories.
    public String[] getCategories() 
    {
        return categories;
    }

    // Returns the names of all PLL cases.
    public String[] getCaseNames() 
    {
        return caseNames;
    }

    // Returns the algorithms corresponding to each PLL case.
    public String[] getAlgorithms() 
    {
        return algorithms;
    }

    // Returns the pattern category assigned to each PLL case.
    public String[] getPatternCategories() 
    {
        return patternCategories;
    }
    
}
