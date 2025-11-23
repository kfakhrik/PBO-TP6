package tp7;

import java.util.Scanner;

public class no3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + (i+1) + ": ");
            arr[i] = input.nextInt();
        }

        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; idxMax = i; }
            if (arr[i] < min) { min = arr[i]; idxMin = i; }
        }

        System.out.println("Nilai terbesar: " + max + " (index " + idxMax + ")");
        System.out.println("Nilai terkecil: " + min + " (index " + idxMin + ")");

        int total = 0;
        for (int x : arr) total += x;
        double rata = (double) total / n;

        System.out.println("Total: " + total);
        System.out.println("Rata-rata: " + rata);

        int sumGanjil = 0;
        for (int i = 1; i < n; i += 2)
            sumGanjil += arr[i];

        int sumGenap = 0;
        for (int i = 0; i < n; i += 2)
            sumGenap += arr[i];

        String cek = (total % 2 == 0) ? "Genap" : "Ganjil";
        System.out.println("Total adalah: " + cek);

        java.util.Arrays.sort(arr);
        System.out.println("Array terurut:");
        for (int x : arr) System.out.println(x);
    }
}
