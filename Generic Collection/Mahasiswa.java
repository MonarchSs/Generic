public class Mahasiswa<T> {
    
    private T nim;
    private String nama;
    private int kelas;
    
    // Constructor default
    public Mahasiswa() {
    }
    
    // Constructor dengan parameter
    public Mahasiswa(T nim, String nama, int kelas) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kelas;
    }
    
    // Setter
    public void setNim(T nim) {
        this.nim = nim;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public void setKelas(int kelas) {
        this.kelas = kelas;
    }
    
    // Getter
    public T getNim() {
        return nim;
    }
    
    public String getNama() {
        return nama;
    }
    
    public int getKelas() {
        return kelas;
    }
}