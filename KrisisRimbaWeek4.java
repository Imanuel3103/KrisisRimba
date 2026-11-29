import java.io.BufferedReader;
import java.io.InputStreamReader;

public class KrisisRimbaWeek4 {

    public static void main(String[] args) {

        BufferedReader inputReader = new BufferedReader(new InputStreamReader(System.in));

        int maxTahun = 12;
        int nilaiAlam = 100;
        int danaKas = 50;
        int tahunBerjalan = 1;
        int levelSaatIni = 1;
        int batasDetikLevel = 15;
        String namaManajer = "Rimbawan";
        boolean gameSelesai = false;

        int[] riwayatAlam = new int[maxTahun];
        int[] riwayatDana = new int[maxTahun];

        String[] namaWilayahLevel = {
            "Hutan Lindung Desa",
            "Taman Nasional Provinsi",
            "Cagar Biosfer Nasional",
            "Paru-Paru Dunia (Global)"
        };

        String[] judulEvent = {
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

        String[] deskripsiEvent = {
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

        String[] teksPilihanA = {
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

        int[] dampakDanaA = { 28, 12, -5, 32, 35, 18, 15, 24, 28, 15, 36, 26 };
        int[] dampakAlamA = { -22, -18, -18, -25, -28, -14, -22, -18, -22, -10, -30, -20 };

        String[] teksPilihanB = {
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

        int[] dampakDanaB = { -10, -14, -22, -18, -15, -10, -18, -10, -14, -14, -20, -16 };
        int[] dampakAlamB = { 6, 10, 6, 6, 10, 14, 14, 6, 14, 18, 8, 12 };

        String[] faktaSDG15 = {
            "Fakta SDG 15: Dunia kehilangan sekitar 10 juta hektar hutan setiap tahun akibat ekspansi lahan.",
            "Fakta SDG 15: Hutan menampung lebih dari 80% spesies amfibi dan 68% mamalia darat di dunia.",
            "Fakta SDG 15: Sekitar 1,6 miliar manusia bergantung langsung pada hutan untuk penghidupan.",
            "Fakta SDG 15: Degradasi lahan berdampak buruk bagi 3,2 miliar penduduk bumi."
        };

        // 3. intro screen + validasi input nama (Title Case)
        System.out.println("===================================================================");
        System.out.println("       KRISIS RIMBA - SIMULASI EKOLOGI VS EKONOMI (WEEK 4)         ");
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
            inputNama = "";
        }

        if (!inputNama.isEmpty()) { // format nama jd Title Case per kata (misal "bUDI sANTOSO" -> "Budi Santoso")
            String[] kataNama = inputNama.split("\\s+");
            String namaTerformat = "";
            for (int i = 0; i < kataNama.length; i++) {
                if (!kataNama[i].isEmpty()) {
                    String hurufPertama = kataNama[i].substring(0, 1).toUpperCase();
                    String sisaHuruf = kataNama[i].substring(1).toLowerCase();
                    if (!namaTerformat.isEmpty()) {
                        namaTerformat = namaTerformat + " ";
                    }
                    namaTerformat = namaTerformat + hurufPertama + sisaHuruf;
                }
            }
            if (!namaTerformat.isEmpty()) {
                namaManajer = namaTerformat;
            }
        }

        boolean mainLagi = true;

        while (mainLagi) {

            nilaiAlam = 100;
            danaKas = 50;
            tahunBerjalan = 1;
            levelSaatIni = 1;
            batasDetikLevel = 15;
            gameSelesai = false;
            boolean keluarManual = false;
            boolean akhirStream = false;
            boolean easterEggDipakai = false;

            if (namaManajer.equalsIgnoreCase("Lorax")) {
                danaKas = 65;
                System.out.println("\n[EASTER EGG] \"I speak for the trees!\" - Roh Penjaga Rimba memberkati misi Anda (+15 Koin awal)!");
            } else if (namaManajer.equalsIgnoreCase("Alex") || namaManajer.equalsIgnoreCase("Imanuel") || namaManajer.equalsIgnoreCase("Immanuel")) {
                danaKas = 60;
                System.out.println("\n[EASTER EGG] Halo Sang Arsitek Rimba (" + namaManajer + ")! Dana hibah developer +10 Koin diberikan.");
            }

            for (int i = 0; i < maxTahun; i++) {
                riwayatAlam[i] = 0;
                riwayatDana[i] = 0;
            }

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

            int indexEvent = 0;

            while (tahunBerjalan <= maxTahun && !gameSelesai) {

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

                System.out.println("\n===================================================================");
                System.out.println("Manajer : " + namaManajer + " | Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")");
                System.out.println("Tahun   : " + tahunBerjalan + " dari " + maxTahun + " | Batas Waktu: " + batasDetikLevel + " detik");
                System.out.println("Ekosistem Hutan (Alam) : " + barAlam + " " + nilaiAlam + "%");
                System.out.println("Anggaran Daerah (Dana) : " + barDana + " " + danaKas + " Koin");
                System.out.println("===================================================================");

                System.out.println("\n-------------------------------------------------------------------");
                System.out.println("[LEVEL " + levelSaatIni + "] TAHUN KE-" + tahunBerjalan + " | KASUS: " + judulEvent[indexEvent].toUpperCase());
                System.out.println("-------------------------------------------------------------------");
                System.out.println(deskripsiEvent[indexEvent]);
                System.out.println();
                System.out.println("[A] " + teksPilihanA[indexEvent] + " (Dana: " + dampakDanaA[indexEvent] + " | Alam: " + dampakAlamA[indexEvent] + ")");
                System.out.println("[B] " + teksPilihanB[indexEvent] + " (Dana: " + dampakDanaB[indexEvent] + " | Alam: " + dampakAlamB[indexEvent] + ")");
                System.out.println("[K] Keluar dari Permainan");

                System.out.println("\n[TIMER] Batas waktu memutuskan pada Level " + levelSaatIni + ": " + batasDetikLevel + " detik!");

                String pilihan = "";
                boolean waktuHabis = false;
                double waktuMulai = System.currentTimeMillis();
                int sisaDetikSebelumnya = -1;

                try {
                    while (true) {
                        double waktuSekarang = System.currentTimeMillis();
                        int detikBerjalan = (int) ((waktuSekarang - waktuMulai) / 1000.0);
                        int sisaDetik = batasDetikLevel - detikBerjalan;
                        if (sisaDetik < 0) {
                            sisaDetik = 0;
                        }

                        if (sisaDetik != sisaDetikSebelumnya) {
                            int jumlahBlokWaktu = (int) Math.ceil((sisaDetik * 10.0) / batasDetikLevel);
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
                                String teksDetik = (sisaDetik < 10) ? ("0" + sisaDetik) : ("" + sisaDetik);
                                System.out.print("\r[TIMER] Sisa Waktu: " + teksDetik + " detik " + barWaktu + " | Pilihan (A/B/K): ");
                            } else {
                                System.out.println("\r[TIMER] WAKTU HABIS! (-5)    " + barWaktu + " | Waktu berakhir!     ");
                            }
                            System.out.flush();
                            sisaDetikSebelumnya = sisaDetik;
                        }

                        if (inputReader.ready()) {
                            break;
                        }

                        if (sisaDetik <= 0) {
                            waktuHabis = true;
                            break;
                        }

                        Thread.sleep(100);
                    }

                    if (!waktuHabis) {
                        String barisPilihan = inputReader.readLine();
                        if (barisPilihan == null) {
                            akhirStream = true;
                            gameSelesai = true;
                            break;
                        }
                        pilihan = barisPilihan.trim().toUpperCase();
                    }
                } catch (Exception e) {
                    pilihan = "";
                }

                if (akhirStream) {
                    break;
                }

                double waktuSelesai = System.currentTimeMillis();
                double durasiBerpikir = (waktuSelesai - waktuMulai) / 1000.0;
                double durasiTampil = Math.round(durasiBerpikir * 10.0) / 10.0;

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

                        if (durasiBerpikir >= batasDetikLevel) {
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

                    int indeksTahun = tahunBerjalan - 1;
                    riwayatAlam[indeksTahun] = nilaiAlam;
                    riwayatDana[indeksTahun] = danaKas;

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

                    if (gameSelesai) {
                        double totalSkor = 0.0;
                        for (int i = 0; i < tahunBerjalan; i++) {
                            double skorTahunIni = (riwayatAlam[i] * 0.65) + (riwayatDana[i] * 0.35);
                            totalSkor = totalSkor + skorTahunIni;
                        }

                        double skorAkhir = Math.round((totalSkor / maxTahun) * 100.0) / 100.0;
                        String predikat = "";

                        if (!menang) {
                            predikat = "GRADE D (Darurat Ekologi & Finansial)";
                        } else if (skorAkhir >= 80) {
                            predikat = "GRADE A (Pelopor Konservasi SDG 15)";
                        } else if (skorAkhir >= 60) {
                            predikat = "GRADE B (Manajer Rimba Seimbang)";
                        } else {
                            predikat = "GRADE C (Eksploitasi Berisiko Tinggi)";
                        }

                        int indeksFakta = (int) (Math.random() * faktaSDG15.length);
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
                            indexEvent = 0;
                        }

                        levelSaatIni = ((tahunBerjalan - 1) / 3) + 1;
                        if (levelSaatIni > 4) {
                            levelSaatIni = 4;
                        }

                        // atur timer per lv (cross-tested: 15s -> 12s -> 10s -> 8s)
                        if (levelSaatIni == 1) {
                            batasDetikLevel = 15;
                        } else if (levelSaatIni == 2) {
                            batasDetikLevel = 12;
                        } else if (levelSaatIni == 3) {
                            batasDetikLevel = 10;
                        } else {
                            batasDetikLevel = 8;
                        }

                        if (levelSaatIni > levelLama) {
                            System.out.println("\n*******************************************************************");
                            System.out.println("  NAIK LEVEL! Anda sekarang berada di LEVEL " + levelSaatIni + ": " + namaWilayahLevel[levelSaatIni - 1].toUpperCase());
                            System.out.println("  Tantangan Baru: Batas waktu berpikir menyempit menjadi " + batasDetikLevel + " detik!");
                            System.out.println("*******************************************************************");
                        }
                    }

                } else if (pilihan.equals("SDG15")) {
                    if (!easterEggDipakai) {
                        easterEggDipakai = true;
                        nilaiAlam = nilaiAlam + 15;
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

                } else if (pilihan.equals("K")) {
                    System.out.println("\nPermainan dihentikan. Terima kasih sudah bermain!");
                    keluarManual = true;
                    gameSelesai = true;

                } else {
                    System.out.println("\n[!] Input tidak dikenali. Silakan ketik A, B, atau K.");
                }
            }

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
            inputReader.close();
        } catch (Exception e) {
        }
    }
}
