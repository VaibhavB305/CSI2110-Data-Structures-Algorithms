import java.io.*;
import java.util.*;

class Main {

    int L; 
    ArrayList<Integer> integers; 
    int bestK; 
    int[] currX;
    int[] bestX; 
    HashMap<String, Boolean> visited; // Hash table for memoization

    private void backtrackSolve(int currK, int currS, int starboardSpace) {
        // Update the best solution if the current one is better
        if (currK > bestK) {
            bestK = currK;
            System.arraycopy(currX, 0, bestX, 0, currK);
        }

        // If no more cars can be added, stop the recursion
        if (currK >= integers.size()) return;

        // Generate a unique state string to avoid revisiting
        String state = currK + "," + currS + "," + starboardSpace;

        if (visited.getOrDefault(state, false)) return; 
        visited.put(state, true); 

        int carLength = integers.get(currK);

        // Try placing the car on the port side
        if (currS >= carLength) {
            currX[currK] = 1; 
            backtrackSolve(currK + 1, currS - carLength, starboardSpace);
        }

        // Try placing the car on the starboard side
        if (starboardSpace >= carLength) {
            currX[currK] = 0;
            backtrackSolve(currK + 1, currS, starboardSpace - carLength);
        }
    }

    // Method to process each test case
    public void process() throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);

        if (scanner.hasNextInt()) {
            int numTests = scanner.nextInt(); // Reads the number of test cases
            for (int t = 0; t < numTests; t++) {
                if (t > 0) System.out.println(); // Print a blank line between test cases

                integers = new ArrayList<>();
                int ferryLength = scanner.nextInt(); // Ferry length in meters
                L = ferryLength * 100; // Convert to centimeters

                // Read the car lengths
                int carLength;
                while ((carLength = scanner.nextInt()) != 0) {
                    integers.add(carLength);
                }

                // Initialize variables
                bestK = -1;
                currX = new int[integers.size()];
                bestX = new int[integers.size()];
                visited = new HashMap<>();

                // Solve using recursive backtracking
                backtrackSolve(0, L, L);

                // Output the result
                System.out.println(bestK);
                for (int i = 0; i < bestK; i++) {
                    System.out.println(bestX[i] == 1 ? "port" : "starboard");
                }
            }
        }
    }

    public static void main(String[] args) {
        Main solver = new Main();
        try {
            solver.process();
        } catch (FileNotFoundException e) {
            System.err.println("Error file not found!");
        } catch (Exception e) {
            System.err.println("Some error exception found!");
        }
    }
}
