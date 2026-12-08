package com.mycompany.rubiks_cube_scrambler;

/**
 * Stores the information for all 57 OLL cases.
 * This class contains the case names, algorithms, and pattern categories
 * used by the application to organize and display OLL cases.
 */
public class OLLCases 
{
    // Stores the names of all 57 OLL cases.
    // The cases are organized by their visual pattern category.
    private final String[] caseNames = {

        // All Corners Oriented
        "OLL 28", "OLL 57",

        // Awkward Shapes
        "OLL 29", "OLL 30", "OLL 41", "OLL 42",

        // C Shapes
        "OLL 34", "OLL 46",

        // Dot Cases
        "OLL 1", "OLL 2", "OLL 3", "OLL 4",
        "OLL 17", "OLL 18", "OLL 19", "OLL 20",

        // Fish Shapes
        "OLL 9", "OLL 10", "OLL 35", "OLL 37",

        // Knight Move Shapes
        "OLL 13", "OLL 14", "OLL 15", "OLL 16",

        // L Shapes
        "OLL 47", "OLL 48", "OLL 49", "OLL 50",
        "OLL 53", "OLL 54",

        // Lightning Shapes
        "OLL 7", "OLL 8", "OLL 11", "OLL 12",
        "OLL 39", "OLL 40",

        // Line Shapes
        "OLL 51", "OLL 52", "OLL 55", "OLL 56",

        // OCLL
        "OLL 21", "OLL 22", "OLL 23", "OLL 24",
        "OLL 25", "OLL 26", "OLL 27",

        // P Shapes
        "OLL 31", "OLL 32", "OLL 43", "OLL 44",

        // Square Shapes
        "OLL 5", "OLL 6",

        // T Shapes
        "OLL 33", "OLL 45",

        // W Shapes
        "OLL 36", "OLL 38"
    };

    // Stores the algorithm corresponding to each OLL case.
    // Each algorithm uses the same index as its case name in caseNames.
    private final String[] algorithms = {

        // All Corners Oriented
        "(r U R' U') M (U R U' R')",
        "(R U R' U') M' (U R U' r')",

        // Awkward Shapes
        "y (R U R') U' (R U' R') (F' U' F) (R U R')",
        "y2 F U (R U2 R') U' (R U2 R') U' F'",
        "y2 (R U R' U) (R U2 R') F (R U R' U') F'",
        "(R' U' R U') (R' U2 R) F (R U R' U') F'",

        // C Shapes
        "y2 R U R2 U' R' F (R U R U') F'",
        "R' U' (R' F R F') U R",

        // Dot Cases
        "(R U2 R') (R' F R F') U2 (R' F R F')",
        "F (R U R' U') F' f (R U R' U') f'",
        "y' f (R U R' U') f' (U') F (R U R' U') F'",
        "y' f (R U R' U') f' (U) F (R U R' U') F'",
        "(R U R' U) (R' F R F') U2 (R' F R F')",
        "y (R U2 R') (R' F R F') U2 M' (U R U' r')",
        "M U (R U R' U') M' (R' F R F')",
        "(r U R' U') M2 (U R U' R') U' M'",

        // Fish Shapes
        "y (R U R' U') (R' F R) (R U R' U') F'",
        "(R U R' U) (R' F R F') (R U2 R')",
        "(R U2 R') (R' F R F') (R U2 R')",
        "F R (U' R' U') (R U R') F'",

        // Knight Move Shapes
        "(r U' r') U' (r U r') (F' U F)",
        "R' F (R U R') F' R (F U' F')",
        "(r' U' r) (R' U' R U) (r' U r)",
        "(r U r') (R U R' U') (r U' r')",

        // L Shapes
        "F' (L' U' L U) (L' U' L U) F",
        "F (R U R' U') (R U R' U') F'",
        "y2 r U' (r2 U) (r2 U) (r2) U' r",
        "r' U (r2 U') (r2 U') (r2) U r'",
        "(r' U' R U') (R' U R U') (R' U2 r)",
        "(r U R' U) (R U' R' U) (R U2 r')",

        // Lightning Shapes
        "r (U R' U R) U2 r'",
        "y2 r' (U' R U' R') U2 r",
        "M (R U R' U R U2 R') U M'",
        "y' M' (R' U' R U' R' U2 R) U' M",
        "y L F' (L' U' L U) F U' L'",
        "R' F (R U R' U') F' U R",

        // Line Shapes
        "f (R U R' U') (R U R' U') f'",
        "y2 R' (F' U' F U') (R U R' U) R",
        "R U2 R2 (U' R U' R') U2 (F R F')",
        "(r U r') (U R U' R') (U R U' R') (r U' r')",

        // OCLL
        "(R U R' U) (R U' R' U) (R U2 R')",
        "R U2 (R2' U') (R2 U') (R2' U') U' R",
        "R2 D (R' U2 R) D' (R' U2 R')",
        "(r U R' U') (r' F R F')",
        "y (F' r U R') (U' r' F R)",
        "y R U2 (R' U' R U') R'",
        "(R U R' U) (R U2 R')",

        // P Shapes
        "(R' U' F) (U R U' R') F' R",
        "S (R U R' U') (R' F R f')",
        "y R' U' (F' U F) R",
        "f (R U R' U') f'",

        // Square Shapes
        "r' U2 (R U R' U) r",
        "r U2 (R' U' R U') r'",

        // T Shapes
        "(R U R' U') (R' F R F')",
        "F (R U R' U') F'",

        // W Shapes
        "y2 (L' U' L U') (L' U L U) (L F' L' F)",
        "(R U R' U) (R U' R' U') (R' F R F')"
    };

    // Stores the pattern category associated with each OLL case.
    // Each entry uses the same index as the corresponding case name
    // and algorithm in the other two arrays.
    // This allows the application to group cases by category.
    private final String[] patternCategories = {

        // All Corners Oriented
        "All Corners Oriented",
        "All Corners Oriented",

        // Awkward Shapes
        "Awkward Shapes",
        "Awkward Shapes",
        "Awkward Shapes",
        "Awkward Shapes",

        // C Shapes
        "C Shapes",
        "C Shapes",

        // Dot Cases
        "Dot Cases",
        "Dot Cases",
        "Dot Cases",
        "Dot Cases",
        "Dot Cases",
        "Dot Cases",
        "Dot Cases",
        "Dot Cases",

        // Fish Shapes
        "Fish Shapes",
        "Fish Shapes",
        "Fish Shapes",
        "Fish Shapes",

        // Knight Move Shapes
        "Knight Move Shapes",
        "Knight Move Shapes",
        "Knight Move Shapes",
        "Knight Move Shapes",

        // L Shapes
        "L Shapes",
        "L Shapes",
        "L Shapes",
        "L Shapes",
        "L Shapes",
        "L Shapes",

        // Lightning Shapes
        "Lightning Shapes",
        "Lightning Shapes",
        "Lightning Shapes",
        "Lightning Shapes",
        "Lightning Shapes",
        "Lightning Shapes",

        // Line Shapes
        "Line Shapes",
        "Line Shapes",
        "Line Shapes",
        "Line Shapes",

        // OCLL
        "OCLL",
        "OCLL",
        "OCLL",
        "OCLL",
        "OCLL",
        "OCLL",
        "OCLL",

        // P Shapes
        "P Shapes",
        "P Shapes",
        "P Shapes",
        "P Shapes",

        // Square Shapes
        "Square Shapes",
        "Square Shapes",

        // T Shapes
        "T Shapes",
        "T Shapes",

        // W Shapes
        "W Shapes",
        "W Shapes"
    };

    // Stores each unique category name.
    // These names are used to create the category sections in the application.
    private final String[] categories = {
        "All Corners Oriented",
        "Awkward Shapes",
        "C Shapes",
        "Dot Cases",
        "Fish Shapes",
        "Knight Move Shapes",
        "L Shapes",
        "Lightning Shapes",
        "Line Shapes",
        "OCLL",
        "P Shapes",
        "Square Shapes",
        "T Shapes",
        "W Shapes"
    };
    
    // Returns the list of unique OLL categories.
    public String[] getCategories()
    {
        return categories;
    }
    
    // Returns the names of all OLL cases.
    public String[] getCaseNames() 
    {
        return caseNames;
    }
    
    // Returns the algorithms associated with the OLL cases.
    public String[] getAlgorithms()
    {
        return algorithms;
    }
    
    // Returns the category assigned to each individual OLL case.
    public String[] getPatternCategories() 
    {
        return patternCategories;
    }
}

