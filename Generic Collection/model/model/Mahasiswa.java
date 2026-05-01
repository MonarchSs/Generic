package model;

public class Mahasiswa<T> extends Person {
    private T nim;
    private String jurusan;
    private double ipk;

    public Mahasiswa(T nim, String nama, int umur, String jurusan, double ipk) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public T getNim() { return nim; }
    public String getJurusan() { return jurusan; }
    public double getIpk() { return ipk; }

    @Override
    public void tampilkanInfo() {
        System.out.println("NIM     : " + nim);
        System.out.println("Nama    : " + nama);
        System.out.println("Umur    : " + umur);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
    }
}