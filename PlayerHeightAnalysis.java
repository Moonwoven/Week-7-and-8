package org.example.Level3;

public class PlayerHeightAnalysis {

    // Method to generate random heights (150–250 cm)
    public int[] generateHeights(int size) {
        int[] heights = new int[size];

        for (int i = 0; i < size; i++) {
            heights[i] = (int)(Math.random() * 101) + 150;
        }

        return heights;
    }

    // Method to calculate sum
    public int calculateSum(int[] heights) {
        int sum = 0;

        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        return sum;
    }

    // Method to calculate mean
    public double calculateMean(int[] heights) {
        int sum = calculateSum(heights);
        return (double) sum / heights.length;
    }

    // Method to find shortest height
    public int findShortest(int[] heights) {
        int min = heights[0];

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < min) {
                min = heights[i];
            }
        }

        return min;
    }

    // Method to find tallest height
    public int findTallest(int[] heights) {
        int max = heights[0];

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > max) {
                max = heights[i];
            }
        }

        return max;
    }

    public static void main(String[] args) {

        PlayerHeightAnalysis obj = new PlayerHeightAnalysis();

        int numberOfPlayers = 11;

        int[] heights = obj.generateHeights(numberOfPlayers);

        System.out.println("Player Heights:");
        for (int i = 0; i < heights.length; i++) {
            System.out.print(heights[i] + " ");
        }

        System.out.println("\n\nShortest Height: " + obj.findShortest(heights));
        System.out.println("Tallest Height: " + obj.findTallest(heights));
        System.out.println("Mean Height: " + obj.calculateMean(heights));
    }
}