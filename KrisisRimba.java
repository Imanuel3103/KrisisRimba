import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MINGGU 1: SKEMA ARSITEKTUR OOP & STRUKTUR DATA
 * Proyek: Krisis Rimba
 */
public class KrisisRimba extends JFrame {

    // ==========================================================
    // 1. DEKLARASI VARIABEL GLOBAL & STRUKTUR DATA
    // ==========================================================
    // Variabel Status Permainan
    private int nilaiAlam;
    private int danaKas;
    private int tahunBerjalan;
    private final int MAX_TAHUN = 12;
    private int sisaDetik;

    // Struktur Data (Array 1D, Array 2D, dan ArrayList)
    private int[][] riwayatTahunan; // Menyimpan histori [Tahun][Alam, Dana]
    private String[] faktaSDG15;    // Menyimpan daftar fakta PBB
    private List<DilemmaEvent> daftarEvent; // Menyimpan daftar skenario
    private int indexEventSaatIni;

    // Deklarasi Komponen GUI (Akan diimplementasi detail di Minggu 2 & 3)
    private JPanel forestCanvas;
    private JProgressBar barAlam, barDana, barWaktu;
    private JLabel lblJudulEvent, lblTahun;
    private JTextArea txtDeskripsiEvent;
    private JButton btnPilihanA, btnPilihanB;
    private Timer countdownTimer;

    // ==========================================================
    // 2. CONSTRUCTOR UTAMA
    // ==========================================================
    public KrisisRimba() {
        // Pengaturan dasar jendela aplikasi (JFrame)
        setTitle("Krisis Rimba - Skema OOP (Week 1)");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Memanggil prosedur inisialisasi awal
        initData();
        initGUI();
    }

    // ==========================================================
    // 3. PROCEDURE INISIALISASI (Tahap Setup)
    // ==========================================================
    private void initData() {
        // TODO (Minggu 1): Tetapkan nilai awal
        nilaiAlam = 100;
        danaKas = 50;
        tahunBerjalan = 1;
        sisaDetik = 15;
        indexEventSaatIni = 0;
        riwayatTahunan = new int[MAX_TAHUN][2];

        // TODO (Minggu 1): Siapkan ArrayList untuk skenario
        daftarEvent = new ArrayList<>();
        // Contoh memasukkan 1 kerangka data
        daftarEvent.add(new DilemmaEvent(
                "Judul Skenario", "Deskripsi dilema...",
                "Opsi A", 30, -25, 
                "Opsi B", -10, 5
        ));

        // TODO (Minggu 1): Siapkan Array 1D untuk SDG 15
        faktaSDG15 = new String[]{
                "Fakta 1: Hutan penting untuk kehidupan...",
                "Fakta 2: Deforestasi merusak ekosistem..."
        };
    }

    private void initGUI() {
        // TODO (Minggu 2): Desain layout antarmuka pengguna (Swing)
        // Saat ini hanya membuat panel kosong sebagai placeholder
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.DARK_GRAY);
        setContentPane(mainPanel);
    }

    // ==========================================================
    // 4. METHOD LOGIKA & GAMEPLAY (Tahap Prosesing)
    // ==========================================================
    private void mulaiTimer() {
        // TODO (Minggu 3): Implementasi penghitung waktu mundur 15 detik
    }

    private void muatEventBerikutnya() {
        // TODO (Minggu 2): Ambil data dari daftarEvent dan pasang ke komponen GUI
    }

    private void prosesKeputusan(boolean pilihA) {
        // TODO (Minggu 2): Baca konsekuensi dari pilihan A atau B
        // Lalu teruskan ke method terapkanPerubahan()
    }

    private void terapkanPerubahan(int deltaDana, int deltaAlam) {
        // TODO (Minggu 2): Tambahkan/kurangi nilaiAlam dan danaKas
        // TODO (Minggu 2): Batasi nilai agar tidak kurang dari 0 atau lebih dari 100 (Clamping)
        // TODO (Minggu 2): Simpan ke Array 2D (riwayatTahunan)
        // TODO (Minggu 2): Panggil method cekKondisiAkhir()
    }

    private boolean cekKondisiAkhir() {
        // TODO (Minggu 2): Buat logika percabangan (if-else)
        // Jika Alam <= 0 -> Game Over
        // Jika Dana <= 0 -> Game Over
        // Jika Tahun >= 12 -> Menang
        return false; 
    }

    private double hitungIndeksKeberlanjutan() {
        // TODO (Minggu 2): Buat perulangan (for-loop) membaca Array 2D
        // Hitung rata-rata skor keberhasilan pemain
        return 0.0;
    }

    // ==========================================================
    // 5. INNER CLASS (Struktur Objek Kustom)
    // ==========================================================
    private static class DilemmaEvent {
        String judul;
        String deskripsi;
        String teksPilihanA;
        int dampakDanaA, dampakAlamA;
        String teksPilihanB;
        int dampakDanaB, dampakAlamB;

        public DilemmaEvent(String judul, String deskripsi, 
                            String teksPilihanA, int dampakDanaA, int dampakAlamA, 
                            String teksPilihanB, int dampakDanaB, int dampakAlamB) {
            this.judul = judul;
            this.deskripsi = deskripsi;
            this.teksPilihanA = teksPilihanA;
            this.dampakDanaA = dampakDanaA;
            this.dampakAlamA = dampakAlamA;
            this.teksPilihanB = teksPilihanB;
            this.dampakDanaB = dampakDanaB;
            this.dampakAlamB = dampakAlamB;
        }
    }

    // ==========================================================
    // 6. MAIN METHOD (Titik Jalannya Program)
    // ==========================================================
    public static void main(String[] args) {
        // Memastikan GUI dijalankan pada Event Dispatch Thread yang aman
        SwingUtilities.invokeLater(() -> {
            KrisisRimba game = new KrisisRimba();
            game.setVisible(true);
        });
    }
}