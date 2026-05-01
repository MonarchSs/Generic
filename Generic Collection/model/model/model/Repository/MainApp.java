import model.Mahasiswa;
import model.MahasiswaBerprestasi;
import repository.MahasiswaRepository;

public class MainApp {
    public static void main(String[] args) {
        
        MahasiswaRepository<String> repo = new MahasiswaRepository<>();

        // Mahasiswa biasa
        Mahasiswa<String> m1 = new Mahasiswa<>("1102820", "Ferdi", 21, "Teknik Informatika", 3.75);
        Mahasiswa<String> m2 = new Mahasiswa<>("1102821", "Yassin", 20, "Sistem Informasi", 3.85);

        // Mahasiswa berprestasi (Polymorphism)
        MahasiswaBerprestasi<String> m3 = new MahasiswaBerprestasi<>(
                "1102822", "Siti Nurhaliza", 22, "Teknik Informatika", 3.95, "Juara 1 Lomba Programming");

        repo.tambahMahasiswa(m1);
        repo.tambahMahasiswa(m2);
        repo.tambahMahasiswa(m3);

        repo.tampilkanSemua();
    }
}