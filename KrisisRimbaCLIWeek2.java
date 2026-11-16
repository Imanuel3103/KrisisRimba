import java.util.Scanner; // utk baca input keyboard dr user di CLI

public class KrisisRimbaCLIWeek2 { // class utama versi week 2

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // scanner buat nangkep input nama sm pilihan user

        // 1. vars dasar (week 1 - 2)
        int maxTahun = 12; // batas game smpe 12 thn
        int nilaiAlam = 100; // skor awal hutan (0-100)
        int danaKas = 50; // modal awal kas daerah
        int tahunBerjalan = 1; // counter thn skrg
        int levelSaatIni = 1; // lv skrg (1-4)
        String namaManajer = "Rimbawan"; // default name klo user langsung enter
        boolean gameSelesai = false; // flag buat stop main loop

        // 2. array 1D paralel (week 1 - katong)
        String[] namaWilayahLevel = { // list nama wilayah per lv
            "Hutan Lindung Desa",
            "Taman Nasional Provinsi",
            "Cagar Biosfer Nasional",
            "Paru-Paru Dunia (Global)"
        };

        String[] judulEvent = { // 12 judul kasus dilema (riset SDG 15 & FAO)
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

        String[] deskripsiEvent = { // narasi/konteks tiap kasus biar ga cuma judul doang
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

        String[] teksPilihanA = { // opsi A (biasanya pro ekonomi)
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

        int[] dampakDanaA = { 28, 12, -5, 32, 35, 18, 15, 24, 28, 15, 36, 26 }; // efek ke dana klo pilih A
        int[] dampakAlamA = { -22, -18, -18, -25, -28, -14, -22, -18, -22, -10, -30, -20 }; // efek ke alam klo pilih A

        String[] teksPilihanB = { // opsi B (sehrusny pro alam/konservasi)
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

        int[] dampakDanaB = { -10, -14, -22, -18, -15, -10, -18, -10, -14, -14, -20, -16 }; // efek ke dana klo pilih B
        int[] dampakAlamB = { 6, 10, 6, 6, 10, 14, 14, 6, 14, 18, 8, 12 }; // efek ke alam klo pilih B

        // 3. shuffle kasus biar urutannya random tiap run (week 2 - alex)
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

            // NOTE: dampakAlamB blm sempet di-swap di sini, td pas pair programming kelewat kyknya -> cek lg nanti
        }

        // 4. intro screen + input nama (week 1)
        System.out.println("===================================================================");
        System.out.println("       KRISIS RIMBA - SIMULASI EKOLOGI VS EKONOMI (WEEK 2)         ");
        System.out.println("===================================================================");
        System.out.println("Tugas Anda: Menjaga keseimbangan Nilai Alam dan Dana Kas daerah");
        System.out.println("selama 12 tahun (4 Level). [Catatan: Timer & Rapor menyusul di Minggu 3]");
        System.out.println("===================================================================\n");

        System.out.print("Masukkan Nama Kepala Otorita Hutan: ");
        String inputNama = scanner.nextLine().trim();
        if (!inputNama.isEmpty()) {
            namaManajer = inputNama; // blm dirapiin huruf kapitalnya, gampang ntar aja
        }

        // 5. main game loop + 4 lv + hitung dampak (week 2 - imanuel(saya))
        int indexEvent = 0;

        while (tahunBerjalan <= maxTahun && !gameSelesai) {

            // bikin ASCII bar buat alam (tiap 10 poin = 1 '#')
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

            // bikin ASCII bar buat dana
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

            // print ASCII dashboard
            System.out.println("\n===================================================================");
            System.out.println("Manajer : " + namaManajer + " | Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")");
            System.out.println("Tahun   : " + tahunBerjalan + " dari " + maxTahun);
            System.out.println("Ekosistem Hutan (Alam) : " + barAlam + " " + nilaiAlam + "%");
            System.out.println("Anggaran Daerah (Dana) : " + barDana + " " + danaKas + " Koin");
            System.out.println("===================================================================");

            // print kasus thn ini
            System.out.println("\n-------------------------------------------------------------------");
            System.out.println("[LEVEL " + levelSaatIni + "] TAHUN KE-" + tahunBerjalan + " | KASUS: " + judulEvent[indexEvent].toUpperCase());
            System.out.println("-------------------------------------------------------------------");
            System.out.println(deskripsiEvent[indexEvent]);
            System.out.println();
            System.out.println("[A] " + teksPilihanA[indexEvent] + " (Dana: " + dampakDanaA[indexEvent] + " | Alam: " + dampakAlamA[indexEvent] + ")");
            System.out.println("[B] " + teksPilihanB[indexEvent] + " (Dana: " + dampakDanaB[indexEvent] + " | Alam: " + dampakAlamB[indexEvent] + ")");
            System.out.println("[K] Keluar dari Permainan");

            // TODO week 3: tambahin timer pake System.currentTimeMillis() + penalty waktu
            System.out.print("\nMasukkan pilihan Anda (A/B/K): ");

            // TODO week 4: tambahin .trim().toUpperCase() biar klo user ngetik huruf kecil tetep kebaca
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
                System.out.println("\n[!] Input tidak dikenali."); // ntar dicek lg jgn sampe thn-nya ikut nambah pas salah ketik
            }

            if (!gameSelesai) {
                // clamp nilai biar ga minus (yg > 100 blm sempet ditambahin, next commit aja)
                if (danaKas < 0) {
                    danaKas = 0;
                }
                if (nilaiAlam < 0) {
                    nilaiAlam = 0;
                }

                // cek win / lose condition (WIP - nanti test lg urutan if-nya di week 4 pas skenario thn 12)
                if (tahunBerjalan >= maxTahun) {
                    gameSelesai = true;
                    System.out.println("\nVICTORY! Anda bertahan hingga tahun ke-12.");
                    // TODO week 3: bikin rapor SDG 15, indeks keberlanjutan, grade A-D, sm rekap statistik
                } else if (nilaiAlam <= 0) {
                    gameSelesai = true;
                    System.out.println("\nGAME OVER! Ekosistem hutan hancur.");
                } else if (danaKas <= 0) {
                    gameSelesai = true;
                    System.out.println("\nGAME OVER! Kas daerah bangkrut.");
                } else {
                    int levelLama = levelSaatIni;
                    tahunBerjalan++; // hrsnya masuk ke if A/B aja biar ga ke-skip klo typo, fix later
                    indexEvent++;

                    if (indexEvent >= judulEvent.length) {
                        indexEvent = 0; // reset index klo udah mentok
                    }

                    // rumus naik lv tiap 3 thn -> kyknya agak kecepetan jd lv 2 pas thn ke-3? ntar cek lg rumusnya
                    levelSaatIni = (tahunBerjalan / 3) + 1;
                    if (levelSaatIni > 4) {
                        levelSaatIni = 4; // lock max lv 4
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
