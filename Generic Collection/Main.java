public class Main {
    
    public static void main(String[] args) {
        
        Mahasiswa<String> m = new Mahasiswa<>();
        
        m.setNim("1102820");
        m.setNama("Ferdi");
        m.setKelas(21);
        
        System.out.println(m.getNim());
        System.out.println(m.getNama());
        System.out.println(m.getKelas());
    }
}