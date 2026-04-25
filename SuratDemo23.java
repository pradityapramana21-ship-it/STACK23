import java.util.Scanner;
public class SuratDemo23 {
    public static void main(String[] args) {
        StackSurat23 stackSurat = new StackSurat23(10);
        Scanner scan = new Scanner(System.in);
        int pilih;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Terima Surat Izin");
            System.out.println("2. Proses Surat Izin");
            System.out.println("3. Lihat Surat Izin Terakhir");
            System.out.println("4. Cari Surat berdasarkan Nama");
            System.out.print("Pilih: ");
            pilih = scan.nextInt();
            scan.nextLine();
            switch (pilih) {
                case 1:
                    System.out.print("ID Surat: ");
                    String id = scan.nextLine();
                    System.out.print("Nama Mahasiswa: ");
                    String nama = scan.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = scan.nextLine();
                    System.out.print("Jenis Izin (S/I): ");
                    char jenis = scan.next().charAt(0);
                    System.out.print("Durasi (hari): ");
                    int durasi = scan.nextInt();
                    scan.nextLine();
                    Surat23 surat = new Surat23(id, nama, kelas, jenis, durasi);
                    stackSurat.push(surat);
                    System.out.println("Surat izin berhasil diterima.");
                    break;
                case 2:
                    Surat23 diproses = stackSurat.pop();
                    if (diproses != null) {
                        System.out.println("Memproses surat izin: " + diproses.idSurat + " - " + diproses.namaMahasiswa);
                    }
                    break;
                case 3:
                    Surat23 terakhir = stackSurat.peek();
                    if (terakhir != null) {
                        System.out.println("Surat terakhir: " + terakhir.idSurat + " - " + terakhir.namaMahasiswa);
                    }
                    break;
                case 4:
                    System.out.print("Masukkan nama mahasiswa: ");
                    String cari = scan.nextLine();
                    stackSurat.cariSurat(cari);
                    break;
                default:
                    System.out.println("Pilihan tidak valid."); }
        } while (pilih >= 1 && pilih <= 4);
        scan.close(); }
}
