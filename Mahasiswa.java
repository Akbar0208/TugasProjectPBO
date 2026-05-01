public class Mahasiswa extends Orang {
    private String nim;

    public Mahasiswa(String nama, String nim) {
        super(nama);
        this.nim = nim;
    }

    public String getNim() {
        return nim;
    }

    @Override
    public void tampilInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM : " + nim);
    }
}