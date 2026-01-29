import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double[][] matrix = new double[4][4];
        //Initializing 2D array input
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a 4x4 matrix row by row:");
        for(int x=0; x<=3;x++)
            for(int y=0;y<=3;y++)
                matrix[x][y] = input.nextDouble();
        //Printing results of the method usage
        System.out.println("\nSum of the major diagonal is:" + sumMajorDiagonal(matrix));
    }
    public static double sumMajorDiagonal(double[][] m){
        double sum = 0;
        for(int x = 0; x < m.length; x++)
            sum += m[x][x];
        return sum;
    }
}
