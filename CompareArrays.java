import java.util.Scanner;

public class CompareArrays {

    public static boolean equals(int[][] pinkMatrix, int[][] purpleMatrix) {
        if (pinkMatrix.length != purpleMatrix.length) {
            return false;
        }
        for (int i = 0; i < pinkMatrix.length; i++) {
            if (pinkMatrix[i].length != purpleMatrix[i].length) {
                return false;
            }
            for (int j = 0; j < pinkMatrix[i].length; j++) {
                if (pinkMatrix[i][j] != purpleMatrix[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[][] pink = new int[3][3];
        int[][] purple = new int[3][3];

        System.out.println("Enter numbers for the pink matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                pink[i][j] = input.nextInt();
            }
        }

        System.out.println("Enter numbers for the purple matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                purple[i][j] = input.nextInt();
            }
        }

        if (equals(pink, purple)) {
            System.out.println("The pink and purple matrices are identical.");
        } else {
            System.out.println("The pink and purple matrices are NOT identical.");
        }

        input.close();
    }
}
