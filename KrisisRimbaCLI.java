import java.io.BufferedReader; // baca input keyboard + cek ready() biar timer ga keblokir
import java.io.InputStreamReader; // sambungin System.in (byte) ke BufferedReader (char)

public class KrisisRimbaCLI { // class utama versi CLI

    public static void main(String[] args) {

        BufferedReader inputReader = new BufferedReader(new InputStreamReader(System.in)); // reader keyboard buat nama, pilihan, sm replay

        // 1. vars dasar (cuma primitif & String)
        int maxTahun = 12; // batas main 12 thn (win condition)
        int nilaiAlam = 100; // skor hutan 0-100 (0 = kalah)
        int danaKas = 50; // modal awal kas daerah 0-100 (0 = bangkrut)
        int tahunBerjalan = 1; // counter thn skrg
        int levelSaatIni = 1; // lv skrg (1-4, naik tiap 3 thn)
        int batasDetikLevel = 15; // timer per lv (makin tinggi lv makin sempit)
        String namaManajer = "Rimbawan"; // default name klo user langsung enter
        boolean gameSelesai = false; // flag buat stop main game loop

        // 2. array 1D paralel (pengganti array 2D & OOP)
        int[] riwayatAlam = new int[maxTahun]; // nyatet nilaiAlam tiap thn buat rekap akhir
        int[] riwayatDana = new int[maxTahun]; // nyatet danaKas tiap thn buat rekap akhir

        String[] namaWilayahLevel = { // nama wilayah per lv
            "Hutan Lindung Desa",
            "Taman Nasional Provinsi",
            "Cagar Biosfer Nasional",
            "Paru-Paru Dunia (Global)"
        };

        String[] judulEvent = { // 12 judul kasus dilema ekologi vs ekonomi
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

        String[] deskripsiEvent = { // konteks cerita masing2 kasus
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

        String[] teksPilihanA = { // opsi A (pro ekonomi)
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

        String[] teksPilihanB = { // opsi B (pro alam/konservasi)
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

        String[] faktaSDG15 = { // fakta edukasi SDG 15 buat rapor akhir
            "Fakta SDG 15: Dunia kehilangan sekitar 10 juta hektar hutan setiap tahun akibat ekspansi lahan.",
            "Fakta SDG 15: Hutan menampung lebih dari 80% spesies amfibi dan 68% mamalia darat di dunia.",
            "Fakta SDG 15: Sekitar 1,6 miliar manusia bergantung langsung pada hutan untuk penghidupan.",
            "Fakta SDG 15: Degradasi lahan berdampak buruk bagi 3,2 miliar penduduk bumi."
        };

        // 3. intro screen + input nama
        System.out.println("===================================================================");
        System.out.println("       KRISIS RIMBA - SIMULASI EKOLOGI VS EKONOMI (SDG 15)         ");
        System.out.println("===================================================================");
        System.out.println("Tugas Anda: Menjaga keseimbangan Nilai Alam dan Dana Kas daerah");
        System.out.println("selama 12 tahun (4 Level). Jawab sebelum batas waktu habis!");
        System.out.println("===================================================================\n");

        System.out.print("Masukkan Nama Kepala Otorita Hutan: ");
        String inputNama = "";
        try {
            String barisNama = inputReader.readLine();
            if (barisNama != null) {
                inputNama = barisNama.trim();
            }
        } catch (Exception e) {
            inputNama = ""; // fallback kosong klo I/O error
        }

        if (!inputNama.isEmpty()) { // format nama jd Title Case (misal "bUDI" -> "Budi")
            String hurufPertama = inputNama.substring(0, 1).toUpperCase();
            String sisaHuruf = inputNama.substring(1).toLowerCase();
            namaManajer = hurufPertama + sisaHuruf;
        }

        // 4. replay loop (ulang dr awal klo user mau main lg)
        boolean mainLagi = true;

        while (mainLagi) {

            // reset state awal tiap new game
            nilaiAlam = 100;
            danaKas = 50;
            tahunBerjalan = 1;
            levelSaatIni = 1;
            batasDetikLevel = 15;
            gameSelesai = false;
            boolean keluarManual = false; // true klo user pilih [K], jd gausah ditanya main lg
            boolean akhirStream = false; // guard EOF biar ga infinite loop
            boolean easterEggDipakai = false; // batas easter egg "SDG15" cuma 1x per sesi

            // secret name easter egg (CLI only)
            if (namaManajer.equalsIgnoreCase("Lorax")) {
                danaKas = 65; // bonus modal +15 koin
                System.out.println("\n[EASTER EGG] \"I speak for the trees!\" - Roh Penjaga Rimba memberkati misi Anda (+15 Koin awal)!");
            } else if (namaManajer.equalsIgnoreCase("Alex") || namaManajer.equalsIgnoreCase("Imanuel") || namaManajer.equalsIgnoreCase("Immanuel")) {
                danaKas = 60; // bonus dev +10 koin
                System.out.println("\n[EASTER EGG] Halo Sang Arsitek Rimba (" + namaManajer + ")! Dana hibah developer +10 Koin diberikan.");
            }

            for (int i = 0; i < maxTahun; i++) { // bersihin riwayat sesi sblmnya
                riwayatAlam[i] = 0;
                riwayatDana[i] = 0;
            }

            // shuffle semua array kasus secara paralel (Fisher-Yates) biar urutannya fresh tiap main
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

                tempInt = dampakAlamB[i];
                dampakAlamB[i] = dampakAlamB[j];
                dampakAlamB[j] = tempInt;
            }

            // 5. main game loop (turn-based per thn)
            int indexEvent = 0;

        while (tahunBerjalan <= maxTahun && !gameSelesai) {

            // ASCII bar alam (tiap 10% = 1 '#')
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

            // ASCII bar dana (tiap 10 koin = 1 '#')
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

            // print dashboard status
            System.out.println("\n===================================================================");
            System.out.println("Manajer : " + namaManajer + " | Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")");
            System.out.println("Tahun   : " + tahunBerjalan + " dari " + maxTahun + " | Batas Waktu: " + batasDetikLevel + " detik");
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

            // live countdown timer di CLI
            System.out.println("\n[TIMER] Batas waktu memutuskan pada Level " + levelSaatIni + ": " + batasDetikLevel + " detik!");

            String pilihan = "";
            boolean waktuHabis = false; // penanda klo timeout tanpa input
            double waktuMulai = System.currentTimeMillis(); // start timestamp (ms)
            int sisaDetikSebelumnya = -1; // biar print cuma pas angkanya berubah

            try {
                while (true) {
                    double waktuSekarang = System.currentTimeMillis();
                    int detikBerjalan = (int) ((waktuSekarang - waktuMulai) / 1000.0);
                    int sisaDetik = batasDetikLevel - detikBerjalan;
                    if (sisaDetik < 0) {
                        sisaDetik = 0; // lock min 0
                    }

                    if (sisaDetik != sisaDetikSebelumnya) {
                        int jumlahBlokWaktu = (int) Math.ceil((sisaDetik * 10.0) / batasDetikLevel); // bar waktu skala 0-10
                        String barWaktu = "[";
                        for (int i = 0; i < 10; i++) {
                            if (i < jumlahBlokWaktu) {
                                barWaktu = barWaktu + "#";
                            } else {
                                barWaktu = barWaktu + "-";
                            }
                        }
                        barWaktu = barWaktu + "]";

                        if (sisaDetik > 0) {
                            String teksDetik = (sisaDetik < 10) ? ("0" + sisaDetik) : ("" + sisaDetik); // pad 2 digit biar panjang baris konstan
                            System.out.print("\r[TIMER] Sisa Waktu: " + teksDetik + " detik " + barWaktu + " | Pilihan (A/B/K): "); // timpa baris pake \r
                        } else {
                            System.out.println("\r[TIMER] WAKTU HABIS! (-5)    " + barWaktu + " | Waktu berakhir!     "); // panjang disamain biar sisa teks ga nyangkut
                        }
                        System.out.flush(); // paksa output langsung muncul di terminal
                        sisaDetikSebelumnya = sisaDetik;
                    }

                    if (inputReader.ready()) { // cek klo user udh pencet Enter
                        break;
                    }

                    if (sisaDetik <= 0) { // auto-timeout klo waktu abis biar langsung kena penalty tanpa nunggu Enter
                        waktuHabis = true;
                        break;
                    }

                    Thread.sleep(100); // jeda 0.1 dtk biar CPU ga spike tp tetep responsif
                }

                if (!waktuHabis) { // cuma baca input klo blm timeout
                    String barisPilihan = inputReader.readLine();
                    if (barisPilihan == null) { // handle EOF
                        akhirStream = true;
                        gameSelesai = true;
                        break;
                    }
                    pilihan = barisPilihan.trim().toUpperCase();
                }
            } catch (Exception e) {
                pilihan = "";
            }

            double waktuSelesai = System.currentTimeMillis();

            double durasiBerpikir = (waktuSelesai - waktuMulai) / 1000.0; // ms -> detik
            double durasiTampil = Math.round(durasiBerpikir * 10.0) / 10.0; // bulatin 1 angka blkng koma

            // proses keputusan atau auto-timeout
            if (waktuHabis || pilihan.equals("A") || pilihan.equals("B")) {
                if (waktuHabis) {
                    System.out.println("\n[!] WAKTU HABIS! Anda tidak mengambil keputusan dalam " + batasDetikLevel + " detik.");
                    System.out.println(">> Penalti keterlambatan birokrasi: Alam -5 dan Dana -5.");
                    danaKas = danaKas - 5;
                    nilaiAlam = nilaiAlam - 5;
                } else {
                    System.out.println("\n>> Waktu berpikir Anda: " + durasiTampil + " detik (Batas: " + batasDetikLevel + " detik).");

                    int penaltiDana = 0;
                    int penaltiAlam = 0;

                    if (durasiBerpikir >= batasDetikLevel) { // penalty klo jawab pas/lewat batas waktu
                        penaltiDana = -5;
                        penaltiAlam = -5;
                        System.out.println("[!] WAKTU HABIS! Keterlambatan birokrasi membuat Alam -5 dan Dana -5.");
                    }

                    if (pilihan.equals("A")) {
                        System.out.println(">> Keputusan: " + teksPilihanA[indexEvent]);
                        danaKas = danaKas + dampakDanaA[indexEvent] + penaltiDana;
                        nilaiAlam = nilaiAlam + dampakAlamA[indexEvent] + penaltiAlam;
                    } else {
                        System.out.println(">> Keputusan: " + teksPilihanB[indexEvent]);
                        danaKas = danaKas + dampakDanaB[indexEvent] + penaltiDana;
                        nilaiAlam = nilaiAlam + dampakAlamB[indexEvent] + penaltiAlam;
                    }
                }

                // clamp alam & dana di range 0-100
                if (danaKas < 0) {
                    danaKas = 0;
                }
                if (danaKas > 100) {
                    danaKas = 100;
                }
                if (nilaiAlam < 0) {
                    nilaiAlam = 0;
                }
                if (nilaiAlam > 100) {
                    nilaiAlam = 100;
                }

                // simpen histori thn ini (index mulai dr 0)
                int indeksTahun = tahunBerjalan - 1;
                riwayatAlam[indeksTahun] = nilaiAlam;
                riwayatDana[indeksTahun] = danaKas;

                // cek win / lose (hrs cek kalah dulu sblm menang thn 12!)
                boolean menang = false;
                String pesanAkhir = "";

                if (nilaiAlam <= 0) {
                    gameSelesai = true;
                    pesanAkhir = "GAME OVER: EKOSISTEM HUTAN HANCUR!\nEksploitasi berlebihan memusnahkan hutan pada Level " + levelSaatIni + ".";
                } else if (danaKas <= 0) {
                    gameSelesai = true;
                    pesanAkhir = "GAME OVER: KEBANGKRUTAN DAERAH!\nKas daerah habis total pada Level " + levelSaatIni + " sehingga penjagaan hutan berhenti.";
                } else if (tahunBerjalan >= maxTahun) {
                    gameSelesai = true;
                    menang = true;
                    pesanAkhir = "VICTORY: PENYELAMAT BIOSFER SDG 15!\nSelamat " + namaManajer + "! Anda menaklukkan semua 4 Level selama 12 tahun.";
                }

                // laporan akhir klo game udh tamat/kalah
                if (gameSelesai) {
                    double totalSkor = 0.0;
                    for (int i = 0; i < tahunBerjalan; i++) {
                        double skorTahunIni = (riwayatAlam[i] * 0.65) + (riwayatDana[i] * 0.35); // bobot 65% alam + 35% dana
                        totalSkor = totalSkor + skorTahunIni;
                    }

                    double skorAkhir = Math.round((totalSkor / maxTahun) * 100.0) / 100.0; // rata-rata thdp 12 thn biar yg kalah awal ga dpt skor tinggi semu
                    String predikat = "";

                    if (!menang) { // klo kalah (GAGAL) otomatis Grade D biar sinkron sm status akhir
                        predikat = "GRADE D (Darurat Ekologi & Finansial)";
                    } else if (skorAkhir >= 80) {
                        predikat = "GRADE A (Pelopor Konservasi SDG 15)";
                    } else if (skorAkhir >= 60) {
                        predikat = "GRADE B (Manajer Rimba Seimbang)";
                    } else { // klo menang tipis (<60) kasih Grade C biar ga dpt Grade D pdhl BERHASIL
                        predikat = "GRADE C (Eksploitasi Berisiko Tinggi)";
                    }

                    int indeksFakta = (int) (Math.random() * faktaSDG15.length); // random 1 fakta SDG 15
                    String faktaAcak = faktaSDG15[indeksFakta];

                    System.out.println("\n===================================================================");
                    System.out.println(pesanAkhir);
                    System.out.println("===================================================================");
                    System.out.println("LAPORAN KINERJA MANAJER : " + namaManajer.toUpperCase());
                    System.out.println("Level Tertinggi         : Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")");
                    System.out.println("Lama Menjabat           : " + tahunBerjalan + " dari " + maxTahun + " Tahun");
                    System.out.println("Indeks Keberlanjutan    : " + skorAkhir + " / 100.0");
                    System.out.println("Predikat Akhir          : " + predikat);
                    System.out.println("Status Akhir            : " + (menang ? "BERHASIL" : "GAGAL"));

                    System.out.println("\n--- Rekap Statistik Tahunan ---");
                    for (int i = 0; i < tahunBerjalan; i++) {
                        System.out.println("Tahun ke-" + (i + 1) + " -> Alam: " + riwayatAlam[i] + "% | Dana: " + riwayatDana[i] + " Koin");
                    }

                    System.out.println("\n-------------------------------------------------------------------");
                    System.out.println(faktaAcak);
                    System.out.println("===================================================================");

                } else {
                    int levelLama = levelSaatIni;
                    tahunBerjalan++;
                    indexEvent++;

                    if (indexEvent >= judulEvent.length) {
                        indexEvent = 0; // wrap around klo abis
                    }

                    // naik lv tiap 3 thn (Thn 1-3: Lv1, 4-6: Lv2, 7-9: Lv3, 10-12: Lv4)
                    levelSaatIni = ((tahunBerjalan - 1) / 3) + 1;
                    if (levelSaatIni > 4) {
                        levelSaatIni = 4; // cap max lv 4
                    }

                    // atur timer per lv (makin tinggi makin singkat)
                    if (levelSaatIni == 1) {
                        batasDetikLevel = 15;
                    } else if (levelSaatIni == 2) {
                        batasDetikLevel = 12;
                    } else if (levelSaatIni == 3) {
                        batasDetikLevel = 10;
                    } else {
                        batasDetikLevel = 8;
                    }

                    if (levelSaatIni > levelLama) { // notif pas transisi naik lv aja
                        System.out.println("\n*******************************************************************");
                        System.out.println("  NAIK LEVEL! Anda sekarang berada di LEVEL " + levelSaatIni + ": " + namaWilayahLevel[levelSaatIni - 1].toUpperCase());
                        System.out.println("  Tantangan Baru: Batas waktu berpikir menyempit menjadi " + batasDetikLevel + " detik!");
                        System.out.println("*******************************************************************");
                    }
                }

            } else if (pilihan.equals("SDG15")) { // secret command easter egg (1x per game)
                if (!easterEggDipakai) {
                    easterEggDipakai = true;
                    nilaiAlam = nilaiAlam + 15; // bonus reboisasi +15% alam & +10 koin
                    danaKas = danaKas + 10;
                    if (nilaiAlam > 100) {
                        nilaiAlam = 100;
                    }
                    if (danaKas > 100) {
                        danaKas = 100;
                    }
                    System.out.println("\n===================================================================");
                    System.out.println("  [EASTER EGG TERBUKA] GERAKAN REBOISASI GLOBAL SDG 15!");
                    System.out.println("          /\\");
                    System.out.println("         /  \\");
                    System.out.println("        / /\\ \\");
                    System.out.println("       /______\\");
                    System.out.println("          ||");
                    System.out.println("  Relawan sedunia turun menanam! (Alam +15% & Dana Hibah +10 Koin)");
                    System.out.println("  Silakan lanjutkan mengambil keputusan untuk tahun ke-" + tahunBerjalan + ".");
                    System.out.println("===================================================================");
                } else {
                    System.out.println("\n[EASTER EGG] Kekuatan rahasia SDG 15 hanya bisa dipanggil sekali per kampanye!");
                }

            } else if (pilihan.equals("K")) { // keluar manual
                System.out.println("\nPermainan dihentikan. Terima kasih sudah bermain!");
                keluarManual = true;
                gameSelesai = true;

            } else { // typo -> ulangi thn yg sama
                System.out.println("\n[!] Input tidak dikenali. Silakan ketik A, B, atau K.");
            }
        }

            // tanya main lg klo selesai alami (bukan pencet K / EOF)
            if (keluarManual || akhirStream) {
                mainLagi = false;
            } else {
                boolean jawabanValid = false;
                while (!jawabanValid) {
                    System.out.print("\nApakah Anda ingin bermain lagi? (Y/N): ");
                    String jawabanUlang = "";
                    try {
                        String barisUlang = inputReader.readLine();
                        if (barisUlang == null) { // guard EOF
                            mainLagi = false;
                            break;
                        }
                        jawabanUlang = barisUlang.trim().toUpperCase();
                    } catch (Exception e) {
                        jawabanUlang = "N";
                    }

                    if (jawabanUlang.equals("Y") || jawabanUlang.equals("YA")) {
                        jawabanValid = true;
                        mainLagi = true;
                        System.out.println("\nMemulai permainan baru untuk Manajer " + namaManajer + "...");
                    } else if (jawabanUlang.equals("N") || jawabanUlang.equals("NO") || jawabanUlang.equals("T") || jawabanUlang.equals("TIDAK")) {
                        jawabanValid = true;
                        mainLagi = false;
                        System.out.println("\nTerima kasih telah bermain Krisis Rimba! Sampai jumpa.");
                    } else {
                        System.out.println("[!] Input tidak dikenali. Ketik Y untuk bermain lagi atau N untuk keluar.");
                    }
                }
            }
        }

        try {
            inputReader.close(); // tutup stream input
        } catch (Exception e) {
            // abaikan aja klo gagal close pas udh mau exit
        }
    }
}
