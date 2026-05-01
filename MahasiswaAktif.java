public class MahasiswaAktif extends Mahasiswa implements Aktivitas {

    public MahasiswaAktif(String nama, String nim) {
        super(nama, nim);
    }

    @Override
    public void belajar() {
        System.out.println("Mahasiswa sedang belajar...");
    }
}