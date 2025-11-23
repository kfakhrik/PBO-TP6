package tp7;

import java.util.Scanner;

class AnakThread extends Thread {
    private String nama;

    public AnakThread(String nama) {
        this.nama = nama;
    }

    @Override
    public void run() {
        System.out.println("Thread anak berjalan: " + nama);
    }
}

public class no8 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        System.out.print("Masukkan jumlah thread anak: ");
        int jml = inp.nextInt();

        for (int i = 1; i <= jml; i++) {
            AnakThread t = new AnakThread("Anak-" + i);
            t.start();
        }

        System.out.println("Thread utama selesai.");
    }
}
