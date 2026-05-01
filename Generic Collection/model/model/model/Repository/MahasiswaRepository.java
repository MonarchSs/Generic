package repository;

import model.Mahasiswa;
import java.util.ArrayList;
import java.util.List;

public class MahasiswaRepository<T> {
    private List<Mahasiswa<T>> daftarMahasiswa = new ArrayList<>();

    public void tambahMahasiswa(Mahasiswa<T> m) {
        daftarMahasiswa.add(m);
    }

    public List<Mahasiswa<T>> getSemuaMahasiswa() {
        return daftarMahasiswa;
    }

    public void tampilkanSemua() {
        System.out.println("\n=== DAFTAR SEMUA MAHASISWA ===");
        for (Mahasiswa<T> m : daftarMahasiswa) {
            m.tampilkanInfo();
            System.out.println("-----------------------------");
        }
    }
}