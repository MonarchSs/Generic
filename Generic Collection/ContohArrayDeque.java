import java.util.ArrayDeque;
public class ContohArrayDeque {
    
    public static void main(String[] args) {
        
        ArrayDeque<String> antrian = new ArrayDeque<>();
        
        // Menambahkan data
        antrian.addLast("Mahasiswa A");     // masuk dari belakang
        antrian.addLast("Mahasiswa B");
        antrian.addFirst("Mahasiswa Prioritas"); // masuk dari depan
        
        System.out.println("=== ANTRIAN (ArrayDeque) ===");
        System.out.println("Isi antrian: " + antrian);
        System.out.println("Jumlah antrian: " + antrian.size());
        
        // Mengambil dari depan (FIFO)
        System.out.println("\nDiproses: " + antrian.pollFirst());
        System.out.println("Diproses: " + antrian.pollFirst());
        
        System.out.println("Sisa antrian: " + antrian);
    }
}