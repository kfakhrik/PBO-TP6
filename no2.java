package tp7;

public class no2 {
    public static void main(String[] args) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Alphard"; 
                System.out.println("Nilai baru pada indeks " + i + " = " + mobil[i]);
            }
        }
    }
}
