import java.util.ArrayList;

public class ContohArrayList {
    
    public static void main(String[] args) {
        
        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        
        // Menambahkan data
        daftarMahasiswa.add("Ferdi");
        daftarMahasiswa.add("Yassin");
        daftarMahasiswa.add("Budi Santoso");
        daftarMahasiswa.add("Siti Aminah");
        
        System.out.println("=== DAFTAR MAHASISWA (ArrayList) ===");
        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());
        System.out.println("Daftar nama:");
        
        for (String nama : daftarMahasiswa) {
            System.out.println("- " + nama);
        }
        
        // Mengakses elemen berdasarkan index
        System.out.println("\nMahasiswa index ke-2: " + daftarMahasiswa.get(2));
    }
}