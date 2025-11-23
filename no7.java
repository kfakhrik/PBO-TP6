package tp7;

class kelasThread extends Thread{
    @Override
    public void run() {
        System.out.println("Hallo Kakaaaaa!");
    }
}

public class no7 {
    public static void main(String[] args) {
        kelasThread obj = new kelasThread();
        obj.start();
    }
}
