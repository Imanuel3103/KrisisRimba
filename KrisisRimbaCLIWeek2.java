import java.util.Scanner; // Fungsi: Mengimpor alat Scanner dari Java | Kenapa perlu: Agar program bisa membaca ketikan pemain di terminal (CLI).

public class KrisisRimbaCLIWeek2 { // Fungsi: Mendefinisikan class utama prototipe Minggu 2 | Kenapa perlu: Di Java, nama class harus sama dengan nama file KrisisRimbaCLIWeek2.java.

    public static void main(String[] args) { // Fungsi: Titik awal program dijalankan | Kenapa perlu: Tanpa method main, Java tidak tahu harus mulai mengeksekusi kode dari mana.

        Scanner scanner = new Scanner(System.in); // Fungsi: Membuat pembaca input dari keyboard | Kenapa perlu: Dibutuhkan untuk menangkap nama pemain dan pilihan keputusan di terminal.

        // =========================================================================
        // 1. DEKLARASI VARIABEL DASAR (MINGGU 1 & 2)
        // =========================================================================
        int maxTahun = 12; // Fungsi: Menyimpan batas maksimal permainan yaitu 12 tahun | Kenapa perlu: Menjadi patokan kapan simulasi berakhir.
        int nilaiAlam = 100; // Fungsi: Menyimpan skor kelestarian hutan | Kenapa perlu: Mengukur kondisi lingkungan selama simulasi.
        int danaKas = 50; // Fungsi: Menyimpan jumlah anggaran daerah | Kenapa perlu: Mengukur kondisi ekonomi daerah.
        int tahunBerjalan = 1; // Fungsi: Menghitung giliran tahun saat ini | Kenapa perlu: Menentukan progres permainan dari tahun ke-1 hingga tahun ke-12.
        int levelSaatIni = 1; // Fungsi: Menyimpan tingkat level saat ini (1 sampai 4) | Kenapa perlu: Mengatur perkembangan wilayah tiap beberapa tahun.
        String namaManajer = "Rimbawan"; // Fungsi: Menyimpan nama pemain default | Kenapa perlu: Dipakai jika pemain tidak mengisi nama.
        boolean gameSelesai = false; // Fungsi: Penanda status apakah permainan sudah berakhir | Kenapa perlu: Mengontrol perulangan utama while.

        // =========================================================================
        // 2. ARRAY 1 DIMENSI PARALEL (MINGGU 1 - IMANUEL B. & MICHELL A.)
        // =========================================================================
        String[] namaWilayahLevel = { // Fungsi: Menyimpan nama wilayah untuk 4 level | Kenapa perlu: Memberi identitas wilayah seiring kenaikan level.
            "Hutan Lindung Desa",
            "Taman Nasional Provinsi",
            "Cagar Biosfer Nasional",
            "Paru-Paru Dunia (Global)"
        };

        String[] judulEvent = { // Fungsi: Menyimpan 12 judul kasus dilema lingkungan vs ekonomi | Kenapa perlu: Menjadi tajuk utama masalah tiap tahun.
            "Tawaran Konsesi Kelapa Sawit",
            "Pembalakan Liar (Illegal Logging)",
            "Kebakaran Lahan Gambut Kemarau",
            "Proyek Jalan Tol Lintas Hutan",
            "Tambang Emas Terbuka di Hulu Sungai",
            "Program Ekowisata & Adopsi Pohon",
            "Perburuan Satwa Endemik Langka",
            "Krisis Anggaran Daerah Tahunan",
            "Konflik Lahan Masyarakat Adat",
            "Restorasi Bibit Pohon Endemik",
            "Pembangunan Smelter Nikel di Pesisir Hutan",
            "Eksplorasi Tanaman Obat Langka"
        };

        String[] deskripsiEvent = { // Fungsi: Menyimpan penjelasan lengkap dari 12 kasus | Kenapa perlu: Memberi konteks cerita kepada pemain.
            "Korporasi menawarkan dana segar untuk membuka 200 hektar hutan menjadi perkebunan sawit.",
            "Sindikat penebang kayu ilegal terdeteksi di sektor utara. Patroli butuh anggaran besar.",
            "Titik api muncul akibat kemarau panjang. Pemadaman helikopter memakan biaya tinggi.",
            "Pemerintah menawarkan kompensasi jika jalur tol diizinkan membelah koridor satwa liar.",
            "Investor tambang menjanjikan pajak instan, namun limbah merkuri mengancam sungai hutan.",
            "Komunitas pecinta alam mengusulkan jalur ekowisata. Butuh modal awal tapi menjaga pohon.",
            "Pasar gelap mengincar harimau dan rangkong. Suap mengalir jika pengawasan dilonggarkan.",
            "Kas daerah menipis untuk gaji staf. Penjualan kuota kayu jati dapat menutup defisit.",
            "Pabrik kertas ingin menggusur hutan adat. Melindungi warga butuh biaya pendampingan.",
            "Universitas lokal mengajak program penanaman 10.000 bibit pohon dengan skema patungan.",
            "Pabrik pemurnian nikel menjanjikan pendapatan tinggi, namun limbah mengancam hutan bakau.",
            "Perusahaan farmasi asing ingin memanen tanaman langka hutan secara masif tanpa budidaya."
        };

        String[] teksPilihanA = { // Fungsi: Menyimpan teks opsi A (pro ekonomi) | Kenapa perlu: Menampilkan pilihan tindakan pertama.
            "Terima Konsesi Sawit",
            "Biarkan demi Hemat Anggaran",
            "Sekat Kanal Sederhana",
            "Setujui Jalur Tol",
            "Terbitkan Izin Tambang",
            "Tolak, Fokus Pajak Kayu",
            "Kurangi Anggaran Pos Jaga",
            "Jual Kuota Tebang Kayu",
            "Dukung Ekspansi Pabrik",
            "Alihkan ke Proyek Komersial",
            "Beri Izin Operasi Penuh",
            "Jual Hak Panen Eksklusif"
        };

        int[] dampakDanaA = { 28, 12, -5, 32, 35, 18, 15, 24, 28, 15, 36, 26 }; // Fungsi: Perubahan dana jika memilih A
        int[] dampakAlamA = { -22, -18, -18, -25, -28, -14, -22, -18, -22, -10, -30, -20 }; // Fungsi: Perubahan alam jika memilih A

        String[] teksPilihanB = { // Fungsi: Menyimpan teks opsi B (pro lingkungan) | Kenapa perlu: Menampilkan pilihan tindakan kedua.
            "Tolak & Perketat Patroli",
            "Kirim Pasukan Polisi Hutan",
            "Kerahkan Helikopter Pemadam",
            "Bangun Jembatan Satwa Hijau",
            "Cabut Izin & Rehabilitasi Hulu",
            "Danai Ekowisata Lestari",
            "Pasang Kamera Trap & Drone",
            "Ajukan Subsidi Hijau",
            "Lindungi Hutan Adat",
            "Biayai Penanaman Bibit",
            "Wajibkan Pengolah Limbah",
            "Bentuk Lab Konservasi Lokal"
        };

        int[] dampakDanaB = { -10, -14, -22, -18, -15, -10, -18, -10, -14, -14, -20, -16 }; // Fungsi: Perubahan dana jika memilih B
        int[] dampakAlamB = { 6, 10, 6, 6, 10, 14, 14, 6, 14, 18, 8, 12 }; // Fungsi: Perubahan alam jika memilih B

        // =========================================================================
        // 3. PENGACAKAN URUTAN KASUS (MINGGU 2 - MICHELL A.)
        // =========================================================================
        for (int i = judulEvent.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));

            String tempStr = judulEvent[i];
            judulEvent[i] = judulEvent[j];
            judulEvent[j] = tempStr;

            tempStr = deskripsiEvent[i];
            deskripsiEvent[i] = deskripsiEvent[j];
            deskripsiEvent[j] = tempStr;

            tempStr = teksPilihanA[i];
            teksPilihanA[i] = teksPilihanA[j];
            teksPilihanA[j] = tempStr;

            int tempInt = dampakDanaA[i];
            dampakDanaA[i] = dampakDanaA[j];
            dampakDanaA[j] = tempInt;

            tempInt = dampakAlamA[i];
            dampakAlamA[i] = dampakAlamA[j];
            dampakAlamA[j] = tempInt;

            tempStr = teksPilihanB[i];
            teksPilihanB[i] = teksPilihanB[j];
            teksPilihanB[j] = tempStr;

            tempInt = dampakDanaB[i];
            dampakDanaB[i] = dampakDanaB[j];
            dampakDanaB[j] = tempInt;

            // BUG 1 (Sinkronisasi array 1D paralel belum lengkap):
            // Array dampakAlamB lupa ikut ditukar saat pengacakan, sehingga dampak alam opsi B tidak cocok dengan judul kasusnya.
        }

        // =========================================================================
        // 4. TAMPILAN PEMBUKA & INPUT NAMA PEMAIN (MINGGU 1)
        // =========================================================================
        System.out.println("===================================================================");
        System.out.println("       KRISIS RIMBA - SIMULASI EKOLOGI VS EKONOMI (WEEK 2)         ");
        System.out.println("===================================================================");
        System.out.println("Tugas Anda: Menjaga keseimbangan Nilai Alam dan Dana Kas daerah");
        System.out.println("selama 12 tahun (4 Level). [Catatan: Timer & Rapor menyusul di Minggu 3]");
        System.out.println("===================================================================\n");

        System.out.print("Masukkan Nama Kepala Otorita Hutan: ");
        String inputNama = scanner.nextLine().trim();
        if (!inputNama.isEmpty()) {
            namaManajer = inputNama;
        }

        // =========================================================================
        // 5. GAME LOOP UTAMA, SISTEM 4 LEVEL, & KALKULASI DAMPAK (MINGGU 2)
        // =========================================================================
        int indexEvent = 0;

        while (tahunBerjalan <= maxTahun && !gameSelesai) {

            // Membuat visual ASCII bar indikator Alam
            int jumlahBlokAlam = nilaiAlam / 10;
            String barAlam = "[";
            for (int i = 0; i < 10; i++) {
                if (i < jumlahBlokAlam) {
                    barAlam = barAlam + "#";
                } else {
                    barAlam = barAlam + "-";
                }
            }
            barAlam = barAlam + "]";

            // Membuat visual ASCII bar indikator Dana
            int jumlahBlokDana = danaKas / 10;
            String barDana = "[";
            for (int i = 0; i < 10; i++) {
                if (i < jumlahBlokDana) {
                    barDana = barDana + "#";
                } else {
                    barDana = barDana + "-";
                }
            }
            barDana = barDana + "]";

            // Menampilkan ASCII Dashboard Status Pemain
            System.out.println("\n===================================================================");
            System.out.println("Manajer : " + namaManajer + " | Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")");
            System.out.println("Tahun   : " + tahunBerjalan + " dari " + maxTahun);
            System.out.println("Ekosistem Hutan (Alam) : " + barAlam + " " + nilaiAlam + "%");
            System.out.println("Anggaran Daerah (Dana) : " + barDana + " " + danaKas + " Koin");
            System.out.println("===================================================================");

            // Menampilkan Kasus Dilema Tahun Ini
            System.out.println("\n-------------------------------------------------------------------");
            System.out.println("[LEVEL " + levelSaatIni + "] TAHUN KE-" + tahunBerjalan + " | KASUS: " + judulEvent[indexEvent].toUpperCase());
            System.out.println("-------------------------------------------------------------------");
            System.out.println(deskripsiEvent[indexEvent]);
            System.out.println();
            System.out.println("[A] " + teksPilihanA[indexEvent] + " (Dana: " + dampakDanaA[indexEvent] + " | Alam: " + dampakAlamA[indexEvent] + ")");
            System.out.println("[B] " + teksPilihanB[indexEvent] + " (Dana: " + dampakDanaB[indexEvent] + " | Alam: " + dampakAlamB[indexEvent] + ")");
            System.out.println("[K] Keluar dari Permainan");

            // TODO Minggu 3: Integrasi timer System.currentTimeMillis() dan penalti waktu
            System.out.print("\nMasukkan pilihan Anda (A/B/K): ");

            // BUG 2 (Validasi input belum rapi - baru dijadwalkan di Minggu 4):
            // Input tidak diubah ke huruf kapital (.toUpperCase()) dan tidak di-trim(),
            // sehingga mengetik huruf kecil 'a' atau 'b' dianggap tidak valid.
            String pilihan = scanner.nextLine();

            if (pilihan.equals("A")) {
                System.out.println(">> Keputusan: " + teksPilihanA[indexEvent]);
                danaKas = danaKas + dampakDanaA[indexEvent];
                nilaiAlam = nilaiAlam + dampakAlamA[indexEvent];
            } else if (pilihan.equals("B")) {
                System.out.println(">> Keputusan: " + teksPilihanB[indexEvent]);
                danaKas = danaKas + dampakDanaB[indexEvent];
                nilaiAlam = nilaiAlam + dampakAlamB[indexEvent];
            } else if (pilihan.equals("K")) {
                System.out.println("\nPermainan dihentikan.");
                gameSelesai = true;
            } else {
                System.out.println("\n[!] Input tidak dikenali.");
            }

            if (!gameSelesai) {
                // Pembatasan nilai 0-100 (Minggu 2)
                if (danaKas < 0) {
                    danaKas = 0;
                }
                if (nilaiAlam < 0) {
                    nilaiAlam = 0;
                }
                // BUG 3 (Pembatasan nilai maksimal > 100 belum diterapkan):
                // Jika danaKas atau nilaiAlam melewati 100, nilainya tidak dikunci di 100
                // sehingga bisa tampil > 100% / > 100 Koin.

                // BUG 4 (Urutan pengecekan kondisi menang vs kalah terbalik):
                // Jika pada Tahun ke-12 nilaiAlam atau danaKas turun ke 0, kondisi tahunBerjalan >= maxTahun
                // dicek lebih dulu sehingga pemain tetap dinyatakan MENANG walau hutan hancur / bangkrut.
                if (tahunBerjalan >= maxTahun) {
                    gameSelesai = true;
                    System.out.println("\nVICTORY! Anda bertahan hingga tahun ke-12.");
                    // TODO Minggu 3: Rapor SDG 15, Indeks Keberlanjutan, Predikat Grade, & Rekap Statistik
                } else if (nilaiAlam <= 0) {
                    gameSelesai = true;
                    System.out.println("\nGAME OVER! Ekosistem hutan hancur.");
                } else if (danaKas <= 0) {
                    gameSelesai = true;
                    System.out.println("\nGAME OVER! Kas daerah bangkrut.");
                } else {
                    // BUG 2 (lanjutan): Karena tahunBerjalan++ dan indexEvent++ berada di luar pengecekan pilihan valid,
                    // jika pemain salah mengetik input (masuk ke else), tahun dan kasus tetap melompat maju!
                    int levelLama = levelSaatIni;
                    tahunBerjalan++;
                    indexEvent++;

                    if (indexEvent >= judulEvent.length) {
                        indexEvent = 0;
                    }

                    // BUG 5 (Off-by-one pada rumus kenaikan level):
                    // Seharusnya ((tahunBerjalan - 1) / 3) + 1 agar Level 2 mulai Tahun ke-4.
                    // Rumus ini membuat pemain langsung naik ke Level 2 di Tahun ke-3, Level 3 di Tahun ke-6, dst.
                    levelSaatIni = (tahunBerjalan / 3) + 1;
                    if (levelSaatIni > 4) {
                        levelSaatIni = 4;
                    }

                    if (levelSaatIni > levelLama) {
                        System.out.println("\n*** NAIK LEVEL! Sekarang Anda di LEVEL " + levelSaatIni + ": " + namaWilayahLevel[levelSaatIni - 1] + " ***");
                    }
                }
            }
        }

        scanner.close();
    }
}
