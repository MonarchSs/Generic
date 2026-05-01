package model;

public class MahasiswaBerprestasi<T> extends Mahasiswa<T> {
    private String prestasi;

    public MahasiswaBerprestasi(T nim, String nama, int umur, String jurusan, 
                                double ipk, String prestasi) {
        super(nim, nama, umur, jurusan, ipk);
        this.prestasi = prestasi;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Prestasi: " + prestasi);
    }
}