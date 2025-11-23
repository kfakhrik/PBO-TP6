package tp7;

import java.util.InputMismatchException;
import java.util.Scanner;

public class no6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah data: ");
        int n = in.nextInt();

        double[] data = new double[n];
        double total = 0;

        System.out.println("\nMasukkan data bilangan:");

        for (int i = 0; i < n; i++) {
            try {
                System.out.print("Data ke-" + (i+1) + ": ");
                data[i] = in.nextDouble();
                total += data[i];

            } catch (InputMismatchException e) {
                System.out.println("❌ Error: Input harus angka!");
                in.nextLine();   
                i--;             
            }
        }

        double rata = total / n;
        System.out.println("\nRata-rata = " + rata);
    }
}
