public class SolidSquarePattern {
    // method to print solid square
    static void solidSquare(int n) {
        for (int i = 1; i <= n; i++) {        // outer loop -> rows
            for (int j = 1; j <= n; j++) {    // inner loop -> columns
                System.out.print("*");
            }
            System.out.println();             // move to next line
        }
    }

    // main method to run the program
    public static void main(String[] args) {
        int n = 5;   // size of the square (you can change this)
        solidSquare(n);
    }
}
