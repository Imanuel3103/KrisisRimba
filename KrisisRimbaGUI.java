import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.sound.sampled.*;

/**
 * Basic Programming Project (ALP) - "Krisis Rimba" (Pro Edition: Multi-Level & Save/Load)
 * Anggota Tim:
 * 1. Michell Alaxis Budiman - 1076012610041
 * 2. Imanuel Brilliant Chandra - 1076012610054
 */
public class KrisisRimbaGUI extends JFrame {

    // =========================================================================
    // 1. VARIABLE (Tipe Primitif, Konstanta, dan Objek)
    // =========================================================================
    private int nilaiAlam = 100;
    private int danaKas = 50;
    private int tahunBerjalan = 1;
    private int levelSaatIni = 1;
    private final int MAX_TAHUN = 12;
    private int batasDetikLevel = 15;
    private int sisaDetik = 15;
    private double pengaliKesulitan = 1.0;
    private boolean isMuted = false;
    private String namaManajer = "Rimbawan";
    private final String SAVE_FILE_PATH = "savegame_krisisrimba.txt";

    // =========================================================================
    // 5. ARRAY (Array 1D, Array 2D untuk Histori Statistik, & ArrayList)
    // =========================================================================
    // Array 2D: Baris = Tahun (0..11), Kolom 0 = Nilai Alam, Kolom 1 = Dana Kas
    private int[][] riwayatTahunan = new int[MAX_TAHUN][2];
    private String[] namaWilayahLevel = {
            "Hutan Lindung Desa",
            "Taman Nasional Provinsi",
            "Cagar Biosfer Nasional",
            "Paru-Paru Dunia (Global)"
    };
    private String[] faktaSDG15;
    private List<DilemmaEvent> daftarEvent;
    private int indexEventSaatIni = 0;

    // Komponen GUI Swing
    private ForestCanvas forestCanvas;
    private JProgressBar barAlam;
    private JProgressBar barDana;
    private JProgressBar barWaktu;
    private JLabel lblInfoManajer;
    private JLabel lblTahunDanLevel;
    private JLabel lblJudulEvent;
    private JTextArea txtDeskripsiEvent;
    private JButton btnPilihanA;
    private JButton btnPilihanB;
    private JButton btnSimpan;
    private JButton btnMuat;
    private JButton btnMute;
    private Timer countdownTimer;

    public KrisisRimbaGUI() {
        setTitle("Krisis Rimba - Simulasi Dilema Ekologi vs Ekonomi (SDG 15)");
        setSize(950, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // 1. Inisialisasi Data Skenario & Fakta SDG 15
        initData();

        // 2. Cek apakah ada Save File sebelumnya atau mulai baru
        cekSaveAwalAtauInputNama();

        // 3. Inisialisasi Komponen GUI
        initGUI();
        perbaruiParameterLevel();
        sinkronisasiTampilanGUI();

        // 4. Mulai Musik Latar, Skenario, dan Timer
        SoundManager.setCurrentLevel(levelSaatIni);
        SoundManager.startBackgroundMusic();
        muatEventBerikutnya();
        mulaiTimer();
    }

    // =========================================================================
    // 2. STRING FUNCTION, FILE I/O, & ERROR HANDLING (Save/Load & Input)
    // =========================================================================
    private void cekSaveAwalAtauInputNama() {
        File saveFile = new File(SAVE_FILE_PATH);
        if (saveFile.exists()) {
            int pilih = JOptionPane.showConfirmDialog(
                    null,
                    "Ditemukan data permainan tersimpan (savegame_krisisrimba.txt).\nApakah Anda ingin melanjutkan progress sebelumnya?",
                    "Muat Progress Permainan",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (pilih == JOptionPane.YES_OPTION && muatProgressDariFile(false)) {
                return;
            }
        }
        mintaInputNamaManajer();
    }

    private void mintaInputNamaManajer() {
        try {
            String input = JOptionPane.showInputDialog(
                    null,
                    "Masukkan Nama Kepala Otorita Hutan:",
                    "Inisialisasi Manajer Rimba",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (input != null) {
                // Implementasi String Functions: .trim(), .replaceAll(), .isEmpty(), .substring(), .toUpperCase()
                String bersih = input.trim().replaceAll("[^a-zA-Z0-9\\s]", "");
                if (!bersih.isEmpty()) {
                    namaManajer = bersih.substring(0, 1).toUpperCase() + bersih.substring(1).toLowerCase();
                    if (namaManajer.length() > 18) {
                        namaManajer = namaManajer.substring(0, 18);
                    }
                }
            }
        } catch (Exception e) {
            namaManajer = "Rimbawan";
        }
    }

    private void simpanProgressKeFile(boolean tampilkanNotifikasi) {
        if (countdownTimer != null) countdownTimer.stop();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_FILE_PATH))) {
            writer.write("MANAJER=" + namaManajer + "\n");
            writer.write("TAHUN=" + tahunBerjalan + "\n");
            writer.write("LEVEL=" + levelSaatIni + "\n");
            writer.write("ALAM=" + nilaiAlam + "\n");
            writer.write("DANA=" + danaKas + "\n");

            // Simpan matriks Array 2D riwayatTahunan dalam satu baris dipisahkan titik koma
            StringBuilder sbRiwayat = new StringBuilder("RIWAYAT=");
            for (int i = 0; i < MAX_TAHUN; i++) {
                sbRiwayat.append(riwayatTahunan[i][0]).append(",").append(riwayatTahunan[i][1]);
                if (i < MAX_TAHUN - 1) sbRiwayat.append(";");
            }
            writer.write(sbRiwayat.toString() + "\n");

            if (!isMuted) SoundManager.playSaveSound();
            if (tampilkanNotifikasi) {
                JOptionPane.showMessageDialog(this,
                        "Progress berhasil disimpan ke '" + SAVE_FILE_PATH + "'!\n"
                                + "• Manajer : " + namaManajer + "\n"
                                + "• Level : " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")\n"
                                + "• Tahun : " + tahunBerjalan + " / " + MAX_TAHUN,
                        "Simpan Progress Berhasil", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan progress: " + ex.getMessage(),
                    "Error File I/O", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (countdownTimer != null) countdownTimer.start();
        }
    }

    private boolean muatProgressDariFile(boolean tampilkanNotifikasi) {
        File saveFile = new File(SAVE_FILE_PATH);
        if (!saveFile.exists()) {
            if (tampilkanNotifikasi) {
                JOptionPane.showMessageDialog(this,
                        "Belum ada file progress tersimpan (" + SAVE_FILE_PATH + ").",
                        "File Tidak Ditemukan", JOptionPane.WARNING_MESSAGE);
            }
            return false;
        }

        if (countdownTimer != null) countdownTimer.stop();
        try (BufferedReader reader = new BufferedReader(new FileReader(saveFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                // Manipulasi String: .startsWith(), .split(), .substring()
                if (baris.startsWith("MANAJER=")) {
                    namaManajer = baris.substring("MANAJER=".length()).trim();
                } else if (baris.startsWith("TAHUN=")) {
                    tahunBerjalan = Integer.parseInt(baris.substring("TAHUN=".length()).trim());
                } else if (baris.startsWith("LEVEL=")) {
                    levelSaatIni = Integer.parseInt(baris.substring("LEVEL=".length()).trim());
                } else if (baris.startsWith("ALAM=")) {
                    nilaiAlam = Integer.parseInt(baris.substring("ALAM=".length()).trim());
                } else if (baris.startsWith("DANA=")) {
                    danaKas = Integer.parseInt(baris.substring("DANA=".length()).trim());
                } else if (baris.startsWith("RIWAYAT=")) {
                    String dataMentah = baris.substring("RIWAYAT=".length()).trim();
                    String[] pasanganTahun = dataMentah.split(";");
                    for (int i = 0; i < Math.min(pasanganTahun.length, MAX_TAHUN); i++) {
                        String[] nilai = pasanganTahun[i].split(",");
                        if (nilai.length == 2) {
                            riwayatTahunan[i][0] = Integer.parseInt(nilai[0]);
                            riwayatTahunan[i][1] = Integer.parseInt(nilai[1]);
                        }
                    }
                }
            }

            // Validasi rentang nilai (Defensive Clamping)
            tahunBerjalan = Math.max(1, Math.min(MAX_TAHUN, tahunBerjalan));
            nilaiAlam = Math.max(1, Math.min(100, nilaiAlam));
            danaKas = Math.max(1, Math.min(100, danaKas));
            perbaruiParameterLevel();
            SoundManager.setCurrentLevel(levelSaatIni);

            if (forestCanvas != null) {
                sinkronisasiTampilanGUI();
                muatEventBerikutnya();
            }

            if (!isMuted) SoundManager.playSaveSound();
            if (tampilkanNotifikasi) {
                JOptionPane.showMessageDialog(this,
                        "Progress berhasil dimuat!\nMelanjutkan kepemimpinan " + namaManajer
                                + " pada Tahun ke-" + tahunBerjalan + " (Level " + levelSaatIni + ").",
                        "Muat Progress Berhasil", JOptionPane.INFORMATION_MESSAGE);
            }
            return true;
        } catch (Exception ex) {
            if (tampilkanNotifikasi) {
                JOptionPane.showMessageDialog(this,
                        "File save rusak atau tidak valid: " + ex.getMessage(),
                        "Gagal Memuat Progress", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        } finally {
            if (countdownTimer != null) countdownTimer.start();
        }
    }

    private void hapusSaveFile() {
        try {
            File f = new File(SAVE_FILE_PATH);
            if (f.exists()) f.delete();
        } catch (Exception ignored) {
        }
    }

    // =========================================================================
    // SISTEM PROGRESI LEVEL & PENINGKATAN KESULITAN DINAMIS
    // =========================================================================
    private void perbaruiParameterLevel() {
        // Setiap 3 tahun naik 1 Level (Tahun 1-3: Lv1, 4-6: Lv2, 7-9: Lv3, 10-12: Lv4)
        levelSaatIni = Math.min(4, ((tahunBerjalan - 1) / 3) + 1);

        switch (levelSaatIni) {
            case 1:
                batasDetikLevel = 15;
                pengaliKesulitan = 1.00;
                break;
            case 2:
                batasDetikLevel = 12;
                pengaliKesulitan = 1.25;
                break;
            case 3:
                batasDetikLevel = 10;
                pengaliKesulitan = 1.50;
                break;
            default:
                batasDetikLevel = 8;
                pengaliKesulitan = 1.75;
                break;
        }
    }

    private void initData() {
        daftarEvent = new ArrayList<>();

        daftarEvent.add(new DilemmaEvent(
                "Tawaran Konsesi Kelapa Sawit",
                "Korporasi agribisnis menawarkan dana segar untuk membuka 200 hektar lahan hutan primer menjadi perkebunan sawit monokultur.",
                "Terima Konsesi", 28, -22,
                "Tolak & Perketat Patroli", -10, 6
        ));
        daftarEvent.add(new DilemmaEvent(
                "Pembalakan Liar (Illegal Logging)",
                "Sindikat penebang kayu ilegal terdeteksi di sektor utara hutan. Mengirim satuan tugas polisi hutan membutuhkan anggaran operasional.",
                "Biarkan demi Hemat Anggaran", 12, -18,
                "Kirim Pasukan Polisi Hutan", -14, 10
        ));
        daftarEvent.add(new DilemmaEvent(
                "Kebakaran Lahan Gambut Kemarau",
                "Titik api muncul akibat kemarau panjang. Pemadaman menggunakan helikopter water-bombing memakan biaya sangat besar.",
                "Sekat Kanal Sederhana", -5, -18,
                "Kerahkan Water-Bombing", -22, 6
        ));
        daftarEvent.add(new DilemmaEvent(
                "Proyek Jalan Tol Lintas Hutan",
                "Pemerintah pusat menawarkan kompensasi daerah jika jalur tol diizinkan membelah koridor satwa liar yang dilindungi.",
                "Setujui Jalur Tol", 32, -25,
                "Bangun Jembatan Satwa Hijau", -18, 6
        ));
        daftarEvent.add(new DilemmaEvent(
                "Tambang Emas Terbuka di Hulu Sungai",
                "Investor tambang menjanjikan bagi hasil pajak instan, namun limbah merkuri berisiko mencemari daerah aliran sungai hutan.",
                "Terbitkan Izin Tambang", 35, -28,
                "Cabut Izin & Rehabilitasi Hulu", -15, 10
        ));
        daftarEvent.add(new DilemmaEvent(
                "Program Ekowisata & Adopsi Pohon",
                "Komunitas pecinta alam mengusulkan pembangunan jalur ekowisata terbatas. Butuh modal awal, namun menjaga kelestarian pohon.",
                "Tolak, Fokus Pajak Kayu", 18, -14,
                "Danai Ekowisata Lestari", -10, 14
        ));
        daftarEvent.add(new DilemmaEvent(
                "Perburuan Satwa Endemik Langka",
                "Pasar gelap mengincar burung rangkong dan harimau di wilayah Anda. Suap mengalir ke kas daerah jika pengawasan dilonggarkan.",
                "Kurangi Anggaran Pos Jaga", 15, -22,
                "Pasang Kamera Trap & Drone", -18, 14
        ));
        daftarEvent.add(new DilemmaEvent(
                "Krisis Anggaran Daerah Tahunan",
                "Kas daerah menipis untuk membayar gaji staf kehutanan. Penjualan kuota kayu jati tua dapat menutup defisit dengan cepat.",
                "Jual Kuota Tebang Kayu", 24, -18,
                "Ajukan Subsidi Hijau", -10, 6
        ));
        daftarEvent.add(new DilemmaEvent(
                "Konflik Lahan Masyarakat Adat",
                "Pabrik kertas ingin menggusur hutan adat. Melindungi hak masyarakat adat membutuhkan biaya pendampingan hukum.",
                "Dukung Ekspansi Pabrik", 28, -22,
                "Lindungi Hutan Adat", -14, 14
        ));
        daftarEvent.add(new DilemmaEvent(
                "Restorasi Bibit Pohon Endemik",
                "Universitas lokal menawarkan program penanaman 10.000 bibit pohon bersama mahasiswa dengan skema patungan dana.",
                "Alihkan ke Proyek Komersial", 15, -10,
                "Biayai Penanaman Bibit", -14, 18
        ));
        daftarEvent.add(new DilemmaEvent(
                "Pembangunan Smelter Nikel di Pesisir Hutan",
                "Pabrik pemurnian nikel menjanjikan lonjakan pendapatan daerah, tetapi pembuangan tailing mengancam ekosistem bakau dan hutan pantai.",
                "Beri Izin Operasi Penuh", 36, -30,
                "Wajibkan Instalasi Pengolah Limbah", -20, 8
        ));
        daftarEvent.add(new DilemmaEvent(
                "Bio-Piracy & Eksplorasi Tanaman Obat",
                "Perusahaan farmasi asing ingin memanen tanaman langka hutan secara masif tanpa skema budidaya ulang.",
                "Jual Hak Panen Eksklusif", 26, -20,
                "Bentuk Laboratorium Konservasi Lokal", -16, 12
        ));

        Collections.shuffle(daftarEvent);

        faktaSDG15 = new String[]{
                "Fakta UN SDG 15: Menurut laporan FAO (2022), dunia kehilangan sekitar 10 juta hektar hutan setiap tahunnya akibat ekspansi lahan dan eksploitasi ekonomi.",
                "Fakta UN SDG 15: Hutan menampung lebih dari 80% spesies amfibi, 75% spesies burung, dan 68% spesies mamalia darat di seluruh dunia.",
                "Fakta UN SDG 15: Sekitar 1,6 miliar manusia bergantung langsung pada hutan untuk mata pencaharian, pangan, air bersih, dan energi mereka.",
                "Fakta UN SDG 15: Degradasi lahan telah berdampak negatif terhadap kesejahteraan 3,2 miliar manusia dan mendorong kepunahan spesies secara masif."
        };
    }

    // =========================================================================
    // 6. METHODS (Procedure: void & Function: Return Value)
    // =========================================================================
    private void initGUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.setBackground(new Color(30, 39, 46));
        setContentPane(mainPanel);

        // Panel Indikator Atas
        JPanel topPanel = new JPanel(new GridLayout(1, 3, 15, 0));
        topPanel.setOpaque(false);

        barAlam = buatProgressBar(nilaiAlam, new Color(46, 204, 113), nilaiAlam + "% Lestari");
        barDana = buatProgressBar(danaKas, new Color(241, 196, 15), danaKas + " Koin");
        barWaktu = buatProgressBar(batasDetikLevel, new Color(52, 152, 219), batasDetikLevel + " Detik");
        barWaktu.setMaximum(batasDetikLevel);

        topPanel.add(bungkusPanelIndikator("EKOSISTEM HUTAN (SDG 15)", barAlam));
        topPanel.add(bungkusPanelIndikator("ANGGARAN DAERAH (EKONOMI)", barDana));
        topPanel.add(bungkusPanelIndikator("TIMER KEPUTUSAN (MENYEMPIT TIAP LEVEL)", barWaktu));
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Panel Tengah: Kanvas Visual + Kartu Skenario
        JPanel centerContainer = new JPanel(new BorderLayout(0, 12));
        centerContainer.setOpaque(false);

        forestCanvas = new ForestCanvas();
        forestCanvas.setPreferredSize(new Dimension(910, 275));
        centerContainer.add(forestCanvas, BorderLayout.NORTH);

        JPanel cardPanel = new JPanel(new BorderLayout(10, 10));
        cardPanel.setBackground(new Color(45, 52, 54));
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(99, 110, 114), 2),
                new EmptyBorder(15, 20, 15, 20)
        ));

        JPanel headerCard = new JPanel(new BorderLayout());
        headerCard.setOpaque(false);

        lblJudulEvent = new JLabel("Memuat Skenario...");
        lblJudulEvent.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblJudulEvent.setForeground(new Color(255, 234, 167));

        lblTahunDanLevel = new JLabel("LEVEL 1 | Tahun Ke-1 / " + MAX_TAHUN);
        lblTahunDanLevel.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblTahunDanLevel.setForeground(new Color(129, 236, 236));

        headerCard.add(lblJudulEvent, BorderLayout.WEST);
        headerCard.add(lblTahunDanLevel, BorderLayout.EAST);

        txtDeskripsiEvent = new JTextArea();
        txtDeskripsiEvent.setFont(new Font("SansSerif", Font.PLAIN, 15));
        txtDeskripsiEvent.setForeground(Color.WHITE);
        txtDeskripsiEvent.setOpaque(false);
        txtDeskripsiEvent.setLineWrap(true);
        txtDeskripsiEvent.setWrapStyleWord(true);
        txtDeskripsiEvent.setEditable(false);

        cardPanel.add(headerCard, BorderLayout.NORTH);
        cardPanel.add(txtDeskripsiEvent, BorderLayout.CENTER);
        centerContainer.add(cardPanel, BorderLayout.CENTER);
        mainPanel.add(centerContainer, BorderLayout.CENTER);

        // Panel Bawah: Tombol Pilihan & Baris Kontrol Save/Load/Audio
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.setOpaque(false);

        JPanel decisionButtonsPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        decisionButtonsPanel.setOpaque(false);

        btnPilihanA = buatTombolKeputusan("Pilihan A (Pro Ekonomi)", new Color(214, 48, 49));
        btnPilihanB = buatTombolKeputusan("Pilihan B (Pro Lingkungan)", new Color(0, 184, 148));

        btnPilihanA.addActionListener(e -> prosesKeputusan(true));
        btnPilihanB.addActionListener(e -> prosesKeputusan(false));

        decisionButtonsPanel.add(btnPilihanA);
        decisionButtonsPanel.add(btnPilihanB);

        JPanel footerBar = new JPanel(new BorderLayout());
        footerBar.setOpaque(false);

        lblInfoManajer = new JLabel();
        lblInfoManajer.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblInfoManajer.setForeground(new Color(178, 190, 195));

        JPanel controlButtonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        controlButtonsPanel.setOpaque(false);

        btnSimpan = buatTombolKecil("Simpan Progress", new Color(9, 132, 227));
        btnMuat = buatTombolKecil("Muat Progress", new Color(108, 92, 231));
        btnMute = buatTombolKecil("Audio: ON", new Color(99, 110, 114));

        btnSimpan.addActionListener(e -> simpanProgressKeFile(true));
        btnMuat.addActionListener(e -> muatProgressDariFile(true));
        btnMute.addActionListener(e -> toggleAudio());

        controlButtonsPanel.add(btnSimpan);
        controlButtonsPanel.add(btnMuat);
        controlButtonsPanel.add(btnMute);

        footerBar.add(lblInfoManajer, BorderLayout.WEST);
        footerBar.add(controlButtonsPanel, BorderLayout.EAST);

        bottomPanel.add(decisionButtonsPanel, BorderLayout.CENTER);
        bottomPanel.add(footerBar, BorderLayout.SOUTH);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
    }

    private JProgressBar buatProgressBar(int nilaiAwal, Color warna, String teksAwal) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(nilaiAwal);
        bar.setString(teksAwal);
        bar.setStringPainted(true);
        bar.setFont(new Font("SansSerif", Font.BOLD, 13));
        bar.setForeground(warna);
        bar.setBackground(new Color(45, 52, 54));
        return bar;
    }

    private JPanel bungkusPanelIndikator(String judul, JProgressBar bar) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setOpaque(false);
        JLabel lbl = new JLabel(judul, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 12));
        lbl.setForeground(new Color(223, 230, 233));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(bar, BorderLayout.CENTER);
        return panel;
    }

    private JButton buatTombolKeputusan(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JButton buatTombolKecil(String teks, Color warnaLatar) {
        JButton btn = new JButton(teks);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setBackground(warnaLatar);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void sinkronisasiTampilanGUI() {
        barDana.setValue(danaKas);
        barDana.setString(danaKas + " Koin");
        barAlam.setValue(nilaiAlam);
        barAlam.setString(nilaiAlam + "% Lestari");

        if (nilaiAlam > 60) {
            barAlam.setForeground(new Color(46, 204, 113));
        } else if (nilaiAlam > 30) {
            barAlam.setForeground(new Color(230, 126, 34));
        } else {
            barAlam.setForeground(new Color(231, 76, 60));
        }

        lblInfoManajer.setText(String.format(
                "Manajer: %s | Wilayah: %s | Pengali Kesulitan: %.2fx",
                namaManajer.toUpperCase(), namaWilayahLevel[levelSaatIni - 1], pengaliKesulitan
        ));

        forestCanvas.repaint();
    }

    private void mulaiTimer() {
        countdownTimer = new Timer(1000, e -> {
            sisaDetik--;
            barWaktu.setValue(sisaDetik);
            barWaktu.setString(sisaDetik + " Detik (Max " + batasDetikLevel + "s)");

            if (sisaDetik <= 4) {
                barWaktu.setForeground(new Color(231, 76, 60));
                if (!isMuted) SoundManager.playTickSound();
            } else {
                barWaktu.setForeground(new Color(52, 152, 219));
            }

            if (sisaDetik <= 0) {
                countdownTimer.stop();
                if (!isMuted) SoundManager.playNegativeSound();
                int penaltiDana = hitunganSkalaNegatif(-10);
                int penaltiAlam = hitunganSkalaNegatif(-15);
                JOptionPane.showMessageDialog(this,
                        String.format("Waktu Habis! Kelambanan birokrasi pada Level %d memperparah kerusakan hutan (%d Alam) dan menguras anggaran (%d Dana).",
                                levelSaatIni, penaltiAlam, penaltiDana),
                        "Penalti Keterlambatan Birokrasi", JOptionPane.WARNING_MESSAGE);
                countdownTimer.start();
                terapkanPerubahan(penaltiDana, penaltiAlam);
            }
        });
        countdownTimer.start();
    }

    // Fungsi Kalkulasi Kesulitan Progresif: Dampak negatif membesar sesuai pengaliKesulitan
    private int hitunganSkalaNegatif(int nilaiDasar) {
        if (nilaiDasar < 0) {
            return (int) Math.round(nilaiDasar * pengaliKesulitan);
        }
        return nilaiDasar;
    }

    private void muatEventBerikutnya() {
        if (indexEventSaatIni >= daftarEvent.size()) {
            Collections.shuffle(daftarEvent);
            indexEventSaatIni = 0;
        }

        DilemmaEvent ev = daftarEvent.get(indexEventSaatIni);
        int danaA = hitunganSkalaNegatif(ev.dampakDanaA);
        int alamA = hitunganSkalaNegatif(ev.dampakAlamA);
        int danaB = hitunganSkalaNegatif(ev.dampakDanaB);
        int alamB = hitunganSkalaNegatif(ev.dampakAlamB);

        lblJudulEvent.setText("[LV." + levelSaatIni + "] " + ev.judul.toUpperCase());
        txtDeskripsiEvent.setText(ev.deskripsi + String.format(
                "\n\n[Tingkat Kesulitan Level %d (%.2fx): Batas waktu berpikir %d detik. Semua dampak negatif terhadap alam dan anggaran meningkat!]",
                levelSaatIni, pengaliKesulitan, batasDetikLevel
        ));

        btnPilihanA.setText(String.format("%s (%+d Dana, %+d Alam)", ev.teksPilihanA, danaA, alamA));
        btnPilihanB.setText(String.format("%s (%+d Dana, %+d Alam)", ev.teksPilihanB, danaB, alamB));
        lblTahunDanLevel.setText(String.format("LEVEL %d (%s) | Tahun %d / %d",
                levelSaatIni, namaWilayahLevel[levelSaatIni - 1], tahunBerjalan, MAX_TAHUN));

        sisaDetik = batasDetikLevel;
        barWaktu.setMaximum(batasDetikLevel);
        barWaktu.setValue(sisaDetik);
        barWaktu.setString(sisaDetik + " Detik (Max " + batasDetikLevel + "s)");
        barWaktu.setForeground(new Color(52, 152, 219));
    }

    private void prosesKeputusan(boolean pilihA) {
        DilemmaEvent ev = daftarEvent.get(indexEventSaatIni);
        if (pilihA) {
            if (!isMuted) SoundManager.playNegativeSound();
            terapkanPerubahan(hitunganSkalaNegatif(ev.dampakDanaA), hitunganSkalaNegatif(ev.dampakAlamA));
        } else {
            if (!isMuted) SoundManager.playPositiveSound();
            terapkanPerubahan(hitunganSkalaNegatif(ev.dampakDanaB), hitunganSkalaNegatif(ev.dampakAlamB));
        }
    }

    private void terapkanPerubahan(int deltaDana, int deltaAlam) {
        // Beban Operasional & Tekanan Iklim Tahunan di Level Tinggi
        int bebanDanaTahunan = (levelSaatIni - 1) * -2; // Lv1: 0, Lv2: -2, Lv3: -4, Lv4: -6
        int tekananIklimTahunan = (levelSaatIni >= 3) ? -(levelSaatIni - 1) : 0; // Lv3: -2, Lv4: -3

        danaKas = Math.max(0, Math.min(100, danaKas + deltaDana + bebanDanaTahunan));
        nilaiAlam = Math.max(0, Math.min(100, nilaiAlam + deltaAlam + tekananIklimTahunan));

        // Simpan ke Array 2 Dimensi (riwayatTahunan)
        int idxTahun = Math.min(tahunBerjalan - 1, MAX_TAHUN - 1);
        riwayatTahunan[idxTahun][0] = nilaiAlam;
        riwayatTahunan[idxTahun][1] = danaKas;

        sinkronisasiTampilanGUI();

        if (cekKondisiAkhir()) {
            return;
        }

        int levelSebelumnya = levelSaatIni;
        tahunBerjalan++;
        indexEventSaatIni++;
        perbaruiParameterLevel();

        // Cek apakah pemain naik ke Level baru
        if (levelSaatIni > levelSebelumnya) {
            countdownTimer.stop();
            SoundManager.setCurrentLevel(levelSaatIni);
            if (!isMuted) SoundManager.playLevelUpSound();

            // Simpan otomatis (Auto-Save) saat naik level
            simpanProgressKeFile(false);

            JOptionPane.showMessageDialog(this,
                    String.format("SELAMAT! Anda Naik ke LEVEL %d: %s!\n\n"
                                    + "Tantangan Baru di Level %d:\n"
                                    + "• Batas Waktu Keputusan menyempit menjadi %d Detik\n"
                                    + "• Pengali Dampak Krisis meningkat menjadi %.2fx\n"
                                    + "• Beban Pemeliharaan Tahunan: %d Koin/tahun\n"
                                    + "• Progress Anda telah disimpan otomatis (Auto-Saved)!",
                            levelSaatIni, namaWilayahLevel[levelSaatIni - 1].toUpperCase(),
                            levelSaatIni, batasDetikLevel, pengaliKesulitan, (levelSaatIni - 1) * -2),
                    "LEVEL UP! Tantangan Meningkat", JOptionPane.INFORMATION_MESSAGE);
            countdownTimer.start();
        } else if (levelSaatIni >= 3 && new Random().nextInt(100) < 35) {
            // 35% Risiko Bencana Alam Acak di Level 3 dan Level 4
            countdownTimer.stop();
            if (!isMuted) SoundManager.playNegativeSound();
            danaKas = Math.max(1, danaKas - 5);
            nilaiAlam = Math.max(1, nilaiAlam - 5);
            sinkronisasiTampilanGUI();
            JOptionPane.showMessageDialog(this,
                    "PERINGATAN CUACA EKSTREM (EL NIÑO)!\nGelombang panas memicu kekeringan mendadak di wilayah Anda (-5% Alam, -5 Dana Darurat).",
                    "Krisis Iklim Tambahan", JOptionPane.WARNING_MESSAGE);
            countdownTimer.start();
        }

        muatEventBerikutnya();
    }

    private double hitungIndeksKeberlanjutan(int jumlahTahunTercatat) {
        if (jumlahTahunTercatat <= 0) return 0.0;
        double totalSkorTertimbang = 0;

        for (int i = 0; i < jumlahTahunTercatat; i++) {
            int alamTahunIni = riwayatTahunan[i][0];
            int danaTahunIni = riwayatTahunan[i][1];
            totalSkorTertimbang += (alamTahunIni * 0.65) + (danaTahunIni * 0.35);
        }
        return totalSkorTertimbang / jumlahTahunTercatat;
    }

    private String tentukanPredikatManajer(double skor) {
        int kategori = (int) (skor / 20);
        switch (kategori) {
            case 5:
            case 4:
                return "GRADE A (Pelopor Konservasi SDG 15)";
            case 3:
                return "GRADE B (Manajer Rimba Seimbang)";
            case 2:
                return "GRADE C (Eksploitasi Berisiko Tinggi)";
            default:
                return "GRADE D (Darurat Ekologi & Finansial)";
        }
    }

    private boolean cekKondisiAkhir() {
        String judulAkhir = null;
        String pesanAkhir = null;
        boolean menang = false;

        if (nilaiAlam <= 0) {
            judulAkhir = "GAME OVER: EKOSISTEM HUTAN HANCUR!";
            pesanAkhir = "Keputusan yang terlalu memihak eksploitasi ekonomi telah memusnahkan seluruh tutupan hutan pada Level " + levelSaatIni + ".\n"
                    + "Banjir bandang, tanah longsor, dan kepunahan satwa endemik kini tak terhindarkan.";
        } else if (danaKas <= 0) {
            judulAkhir = "GAME OVER: KEBANGKRUTAN DAERAH!";
            pesanAkhir = "Kas daerah habis total pada Level " + levelSaatIni + "! Tanpa dana operasional, polisi hutan dibubarkan\n"
                    + "dan wilayah Anda diambil alih oleh korporasi ekstraktif tanpa pengawasan.";
        } else if (tahunBerjalan >= MAX_TAHUN) {
            menang = true;
            judulAkhir = "VICTORY: PENYELAMAT BIOSFER SDG 15!";
            pesanAkhir = "Luar Biasa, " + namaManajer + "! Anda berhasil menaklukkan seluruh 4 Level kesulitan dengan menjaga\n"
                    + "keseimbangan ekonomi (" + danaKas + " Koin) dan kelestarian ekosistem (" + nilaiAlam + "%) selama " + MAX_TAHUN + " tahun!";
        }

        if (judulAkhir != null) {
            countdownTimer.stop();
            hapusSaveFile(); // Hapus save file karena kampanye telah berakhir
            if (!isMuted) {
                if (menang) SoundManager.playVictorySound();
                else SoundManager.playGameOverSound();
            }

            double skorAkhir = hitungIndeksKeberlanjutan(tahunBerjalan);
            String predikat = tentukanPredikatManajer(skorAkhir);
            String faktaAcak = faktaSDG15[new Random().nextInt(faktaSDG15.length)];

            String laporanLengkap = String.format(
                    "%s\n\n"
                            + "=== STATISTIK KINERJA MANAJER (%s) ===\n"
                            + "• Level Tertinggi : Level %d (%s)\n"
                            + "• Lama Menjabat : %d dari %d Tahun\n"
                            + "• Indeks Keberlanjutan : %.2f / 100.00\n"
                            + "• Predikat Akhir : %s\n\n"
                            + "--------------------------------------------------------------------------------\n"
                            + "REFLEKSI EDUKASI (UN SDG POIN 15 - LIFE ON LAND):\n%s\n"
                            + "--------------------------------------------------------------------------------\n\n"
                            + "Apakah Anda ingin memulai kampanye baru dari Level 1?",
                    pesanAkhir, namaManajer.toUpperCase(), levelSaatIni, namaWilayahLevel[levelSaatIni - 1],
                    tahunBerjalan, MAX_TAHUN, skorAkhir, predikat, faktaAcak
            );

            int opsi = JOptionPane.showConfirmDialog(this, laporanLengkap, judulAkhir,
                    JOptionPane.YES_NO_OPTION, menang ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);

            if (opsi == JOptionPane.YES_OPTION) {
                restartGame();
            } else {
                SoundManager.stopBackgroundMusic();
                System.exit(0);
            }
            return true;
        }
        return false;
    }

    private void restartGame() {
        nilaiAlam = 100;
        danaKas = 50;
        tahunBerjalan = 1;
        levelSaatIni = 1;
        indexEventSaatIni = 0;
        riwayatTahunan = new int[MAX_TAHUN][2];
        Collections.shuffle(daftarEvent);

        perbaruiParameterLevel();
        SoundManager.setCurrentLevel(levelSaatIni);
        sinkronisasiTampilanGUI();
        muatEventBerikutnya();
        countdownTimer.start();
    }

    private void toggleAudio() {
        isMuted = !isMuted;
        SoundManager.setMuted(isMuted);
        btnMute.setText(isMuted ? "Audio: MUTE" : "Audio: ON");
        btnMute.setBackground(isMuted ? new Color(192, 57, 43) : new Color(99, 110, 114));
    }

    // =========================================================================
    // INNER CLASS 1: MODEL OOP DILEMMA EVENT
    // =========================================================================
    private static class DilemmaEvent {
        String judul;
        String deskripsi;
        String teksPilihanA;
        int dampakDanaA;
        int dampakAlamA;
        String teksPilihanB;
        int dampakDanaB;
        int dampakAlamB;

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

    // =========================================================================
    // INNER CLASS 2: KANVAS PROSEDURAL GRAPHICS2D & EFEK CUACA LEVEL
    // =========================================================================
    private class ForestCanvas extends JPanel {
        private BufferedImage externalBgImage;

        public ForestCanvas() {
            try {
                File imgFile = new File("assets/bg_forest.png");
                if (imgFile.exists()) {
                    externalBgImage = ImageIO.read(imgFile);
                }
            } catch (Exception ignored) {
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            float rasioAlam = nilaiAlam / 100.0f;

            // 1. Gradasi Langit Dinamis
            Color langitAtas = interpolasiWarna(new Color(95, 75, 60), new Color(72, 219, 251), rasioAlam);
            Color langitBawah = interpolasiWarna(new Color(180, 130, 100), new Color(200, 247, 197), rasioAlam);
            g2d.setPaint(new GradientPaint(0, 0, langitAtas, 0, h, langitBawah));
            g2d.fillRect(0, 0, w, h);

            if (externalBgImage != null) {
                g2d.drawImage(externalBgImage, 0, 0, w, h, null);
            }

            // 2. Matahari
            g2d.setColor(interpolasiWarna(new Color(231, 76, 60, 180), new Color(255, 234, 167, 240), rasioAlam));
            g2d.fillOval(w - 130, 35, 65, 65);

            // 3. Pegunungan
            g2d.setColor(interpolasiWarna(new Color(109, 76, 65), new Color(46, 134, 95), rasioAlam));
            g2d.fillPolygon(new Polygon(new int[]{0, 230, 460}, new int[]{h - 60, 60, h - 60}, 3));
            g2d.fillPolygon(new Polygon(new int[]{310, 580, 920}, new int[]{h - 60, 45, h - 60}, 3));

            // 4. Daratan
            g2d.setColor(interpolasiWarna(new Color(121, 85, 72), new Color(39, 174, 96), rasioAlam));
            g2d.fillRect(0, h - 75, w, 75);

            // 5. Sungai
            g2d.setColor(interpolasiWarna(new Color(100, 90, 70), new Color(41, 128, 185), rasioAlam));
            int lebarSungai = (int) (30 + 60 * rasioAlam);
            g2d.fillPolygon(new Polygon(
                    new int[]{w / 2 - 20, w / 2 + 20, w / 2 + lebarSungai, w / 2 - lebarSungai},
                    new int[]{h - 75, h - 75, h, h}, 4));

            // 6. Perulangan For untuk Menggambar Pohon Hidup vs Tunggul
            int totalSlotPohon = 16;
            int pohonHidup = Math.round(totalSlotPohon * rasioAlam);

            for (int i = 0; i < totalSlotPohon; i++) {
                int x = 35 + i * 55;
                int y = h - 70 + (i % 2 == 0 ? 10 : -5);
                if (x > w / 2 - 70 && x < w / 2 + 50) continue;

                if (i < pohonHidup) {
                    gambarPohonUtuh(g2d, x, y, rasioAlam);
                } else {
                    gambarTunggulPohon(g2d, x, y);
                }
            }

            // 7. Efek Partikel Kabut Asap / Abu jika Alam Kritis atau Level Tinggi
            if (nilaiAlam <= 45 || levelSaatIni >= 3) {
                g2d.setColor(new Color(214, 48, 49, 75));
                for (int i = 0; i < 18; i++) {
                    int px = (i * 53 + tahunBerjalan * 17) % w;
                    int py = (i * 29 + nilaiAlam * 3) % (h - 80);
                    g2d.fillOval(px, py, 6, 6);
                }
            }

            // 8. Banner Status Kiri Atas & Badge Level Kanan Atas
            g2d.setColor(new Color(0, 0, 0, 145));
            g2d.fillRoundRect(12, 12, 315, 32, 10, 10);
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("SansSerif", Font.BOLD, 13));
            String statusHutan = nilaiAlam > 70 ? "Hutan Primer Lestari"
                    : (nilaiAlam > 35 ? "Hutan Terdegradasi" : "Kritis & Rawan Bencana!");
            g2d.drawString("Status Visual: " + statusHutan, 22, 33);

            g2d.setColor(new Color(0, 0, 0, 155));
            g2d.fillRoundRect(w - 305, 12, 290, 32, 10, 10);
            g2d.setColor(new Color(255, 234, 167));
            g2d.drawString(String.format("LEVEL %d | Risiko: %.2fx | Waktu: %ds",
                    levelSaatIni, pengaliKesulitan, batasDetikLevel), w - 292, 33);
        }

        private void gambarPohonUtuh(Graphics2D g2d, int x, int y, float rasioAlam) {
            g2d.setColor(new Color(93, 64, 55));
            g2d.fillRect(x - 5, y - 35, 10, 35);
            g2d.setColor(interpolasiWarna(new Color(175, 140, 50), new Color(22, 160, 133), rasioAlam));
            g2d.fillPolygon(new Polygon(new int[]{x - 22, x, x + 22}, new int[]{y - 25, y - 65, y - 25}, 3));
            g2d.fillPolygon(new Polygon(new int[]{x - 18, x, x + 18}, new int[]{y - 45, y - 82, y - 45}, 3));
        }

        private void gambarTunggulPohon(Graphics2D g2d, int x, int y) {
            g2d.setColor(new Color(78, 52, 46));
            g2d.fillRect(x - 6, y - 10, 12, 10);
            g2d.setColor(new Color(141, 110, 99));
            g2d.fillOval(x - 6, y - 13, 12, 5);
        }

        private Color interpolasiWarna(Color cRusak, Color cSehat, float t) {
            t = Math.max(0f, Math.min(1f, t));
            int r = (int) (cRusak.getRed() + t * (cSehat.getRed() - cRusak.getRed()));
            int g = (int) (cRusak.getGreen() + t * (cSehat.getGreen() - cRusak.getGreen()));
            int b = (int) (cRusak.getBlue() + t * (cSehat.getBlue() - cRusak.getBlue()));
            return new Color(r, g, b);
        }
    }

    // =========================================================================
    // INNER CLASS 3: SOUND MANAGER (DENGAN TEMPO DINAMIS SESUAI LEVEL)
    // =========================================================================
    private static class SoundManager {
        private static volatile boolean muted = false;
        private static volatile boolean bgmRunning = false;
        private static volatile int currentLevel = 1;
        private static Clip externalBgmClip;

        public static void setCurrentLevel(int level) {
            currentLevel = Math.max(1, Math.min(4, level));
        }

        public static void setMuted(boolean muteStatus) {
            muted = muteStatus;
            if (externalBgmClip != null) {
                if (muted) externalBgmClip.stop();
                else externalBgmClip.loop(Clip.LOOP_CONTINUOUSLY);
            }
        }

        public static void startBackgroundMusic() {
            File bgmFile = new File("assets/bgm.wav");
            if (bgmFile.exists()) {
                try {
                    AudioInputStream ais = AudioSystem.getAudioInputStream(bgmFile);
                    externalBgmClip = AudioSystem.getClip();
                    externalBgmClip.open(ais);
                    externalBgmClip.loop(Clip.LOOP_CONTINUOUSLY);
                    return;
                } catch (Exception ignored) {
                }
            }

            bgmRunning = true;
            Thread bgmThread = new Thread(() -> {
                int[] nadaAmbience = {261, 329, 392, 329, 293, 349, 440, 349};
                int idx = 0;
                while (bgmRunning) {
                    if (!muted) {
                        // Frekuensi sedikit naik dan tempo makin cepat di level tinggi
                        int nada = nadaAmbience[idx % nadaAmbience.length] + ((currentLevel - 1) * 18);
                        playSynthTone(nada, 190, 0.11);
                    }
                    idx++;
                    try {
                        int jedaTempo = Math.max(300, 680 - ((currentLevel - 1) * 110));
                        Thread.sleep(jedaTempo);
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            });
            bgmThread.setDaemon(true);
            bgmThread.start();
        }

        public static void stopBackgroundMusic() {
            bgmRunning = false;
            if (externalBgmClip != null) externalBgmClip.stop();
        }

        public static void playPositiveSound() {
            if (playExternalWav("assets/positive.wav")) return;
            new Thread(() -> {
                playSynthTone(523, 90, 0.35);
                playSynthTone(659, 140, 0.35);
            }).start();
        }

        public static void playNegativeSound() {
            if (playExternalWav("assets/negative.wav")) return;
            new Thread(() -> {
                playSynthTone(311, 110, 0.35);
                playSynthTone(233, 170, 0.35);
            }).start();
        }

        public static void playLevelUpSound() {
            new Thread(() -> {
                int[] fanfare = {440, 554, 659, 880};
                for (int f : fanfare) playSynthTone(f, 110, 0.38);
            }).start();
        }

        public static void playSaveSound() {
            new Thread(() -> {
                playSynthTone(587, 70, 0.30);
                playSynthTone(880, 110, 0.30);
            }).start();
        }

        public static void playTickSound() {
            new Thread(() -> playSynthTone(880, 40, 0.18)).start();
        }

        public static void playVictorySound() {
            if (playExternalWav("assets/victory.wav")) return;
            new Thread(() -> {
                int[] melodi = {523, 659, 784, 1046};
                for (int f : melodi) playSynthTone(f, 140, 0.4);
            }).start();
        }

        public static void playGameOverSound() {
            if (playExternalWav("assets/gameover.wav")) return;
            new Thread(() -> {
                int[] melodi = {392, 349, 329, 261};
                for (int f : melodi) playSynthTone(f, 180, 0.4);
            }).start();
        }

        private static boolean playExternalWav(String path) {
            File f = new File(path);
            if (!f.exists()) return false;
            try {
                AudioInputStream ais = AudioSystem.getAudioInputStream(f);
                Clip clip = AudioSystem.getClip();
                clip.open(ais);
                clip.start();
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        private static void playSynthTone(int freqHz, int durationMs, double volume) {
            if (muted) return;
            try {
                float sampleRate = 44100;
                int numSamples = (int) (durationMs * sampleRate / 1000);
                byte[] buffer = new byte[numSamples];

                for (int i = 0; i < numSamples; i++) {
                    double angle = 2.0 * Math.PI * i * freqHz / sampleRate;
                    double envelope = 1.0 - ((double) i / numSamples);
                    buffer[i] = (byte) (Math.sin(angle) * 127.0 * volume * envelope);
                }

                AudioFormat format = new AudioFormat(sampleRate, 8, 1, true, false);
                try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
                    line.open(format);
                    line.start();
                    line.write(buffer, 0, buffer.length);
                    line.drain();
                }
            } catch (Exception ignored) {
            }
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new KrisisRimbaGUI().setVisible(true));
    }
}