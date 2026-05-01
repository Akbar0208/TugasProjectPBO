import java.util.ArrayList;

public class MainProject {

    public static void main(String[] args) {

        MahasiswaAktif m1 = new MahasiswaAktif("Solahudin", "20240040137");

        System.out.println("=== DATA MAHASISWA AKTIF ===");
        m1.tampilInfo();
        m1.belajar();

        Data<String> data = new Data<>();
        data.setData("Pemrograman Java");

        System.out.println("\n=== DATA GENERIC ===");
        System.out.println("Data: " + data.getData());

        ArrayList<Mahasiswa> list = new ArrayList<>();
        list.add(m1);

        System.out.println("\n=== DAFTAR MAHASISWA ===");
        for (Mahasiswa m : list) {
            m.tampilInfo();
        }
    }
}
    