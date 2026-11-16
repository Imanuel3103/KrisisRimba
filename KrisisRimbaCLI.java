import java.io.BufferedReader; // Fungsi: Mengimpor alat BufferedReader dari Java | Kenapa perlu: Agar program bisa membaca input teks dan mengecek ketersediaan ketikan tanpa memblokir timer.
import java.io.InputStreamReader; // Fungsi: Mengimpor jembatan pembaca aliran byte ke karakter | Kenapa perlu: Menghubungkan System.in (keyboard) ke BufferedReader.

public class KrisisRimbaCLI { // Fungsi: Mendefinisikan wadah utama program bernama KrisisRimba | Kenapa perlu: Di Java, semua kode wajib berada di dalam sebuah class.

    public static void main(String[] args) { // Fungsi: Titik awal program dijalankan (satu-satunya 'static' bawaan wajib Java) | Kenapa perlu: Tanpa method main, Java tidak tahu harus mulai mengeksekusi kode dari mana.

        BufferedReader inputReader = new BufferedReader(new InputStreamReader(System.in)); // Fungsi: Membuat pembaca input dari keyboard yang mendukung pengecekan ready() | Kenapa perlu: Dibutuhkan agar timer hitung mundur tetap berjalan selagi menunggu pemain menekan Enter.

        // =========================================================================
        // 1. DEKLARASI VARIABEL DASAR (HANYA INT, DOUBLE, BOOLEAN, DAN STRING)
        // =========================================================================
        int maxTahun = 12; // Fungsi: Menyimpan batas maksimal permainan yaitu 12 tahun | Kenapa perlu: Menjadi patokan kapan permainan dinyatakan tamat (menang).
        int nilaiAlam = 100; // Fungsi: Menyimpan skor kelestarian hutan dari 0 sampai 100 | Kenapa perlu: Mengukur kondisi lingkungan; jika menyentuh 0 maka pemain kalah.
        int danaKas = 50; // Fungsi: Menyimpan jumlah uang anggaran daerah dari 0 sampai 100 | Kenapa perlu: Mengukur kondisi ekonomi; jika menyentuh 0 maka daerah bangkrut (kalah).
        int tahunBerjalan = 1; // Fungsi: Menghitung giliran tahun yang sedang dimainkan saat ini | Kenapa perlu: Menentukan progres permainan dari tahun ke-1 hingga tahun ke-12.
        int levelSaatIni = 1; // Fungsi: Menyimpan tingkat kesulitan level saat ini (1 sampai 4) | Kenapa perlu: Mengatur kenaikan tantangan wilayah setiap 3 tahun sekali.
        int batasDetikLevel = 15; // Fungsi: Menyimpan batas waktu berpikir dalam satuan detik | Kenapa perlu: Menjadi batas timer yang akan makin singkat saat level naik.
        String namaManajer = "Rimbawan"; // Fungsi: Menyimpan nama pemain dengan nilai awal "Rimbawan" | Kenapa perlu: Sebagai nama default jika pemain langsung menekan Enter tanpa mengisi nama.
        boolean gameSelesai = false; // Fungsi: Penanda status apakah permainan sudah berakhir atau belum | Kenapa perlu: Mengontrol perulangan utama while agar berhenti saat menang, kalah, atau keluar.

        // =========================================================================
        // 2. ARRAY 1 DIMENSI (PENGGANTI ARRAY 2D & OBJEK OOP)
        // =========================================================================
        int[] riwayatAlam = new int[maxTahun]; // Fungsi: Membuat daftar 12 slot angka untuk mencatat nilaiAlam tiap tahun | Kenapa perlu: Menyimpan histori kesehatan hutan untuk dihitung di laporan akhir.
        int[] riwayatDana = new int[maxTahun]; // Fungsi: Membuat daftar 12 slot angka untuk mencatat danaKas tiap tahun | Kenapa perlu: Menyimpan histori keuangan daerah secara terpisah tanpa memakai Array 2D.

        String[] namaWilayahLevel = { // Fungsi: Membuat daftar nama wilayah untuk tiap level | Kenapa perlu: Memberi identitas lokasi yang makin luas setiap pemain naik level.
            "Hutan Lindung Desa", // Fungsi: Nama wilayah untuk Level 1 (indeks 0) | Kenapa perlu: Ditampilkan saat pemain berada di tahun 1 sampai 3.
            "Taman Nasional Provinsi", // Fungsi: Nama wilayah untuk Level 2 (indeks 1) | Kenapa perlu: Ditampilkan saat pemain berada di tahun 4 sampai 6.
            "Cagar Biosfer Nasional", // Fungsi: Nama wilayah untuk Level 3 (indeks 2) | Kenapa perlu: Ditampilkan saat pemain berada di tahun 7 sampai 9.
            "Paru-Paru Dunia (Global)" // Fungsi: Nama wilayah untuk Level 4 (indeks 3) | Kenapa perlu: Ditampilkan saat pemain berada di tahun 10 sampai 12.
        }; // Fungsi: Menutup pengisian array namaWilayahLevel | Kenapa perlu: Menandai akhir daftar nama wilayah.

        String[] judulEvent = { // Fungsi: Menyimpan 12 judul kasus dilema lingkungan vs ekonomi | Kenapa perlu: Menjadi tajuk utama masalah yang harus diputuskan pemain tiap tahun.
            "Tawaran Konsesi Kelapa Sawit", // Fungsi: Judul kasus ke-1 | Kenapa perlu: Dilema antara membuka perkebunan sawit atau menjaga hutan primer.
            "Pembalakan Liar (Illegal Logging)", // Fungsi: Judul kasus ke-2 | Kenapa perlu: Dilema antara menghemat biaya patroli atau memberantas penebang liar.
            "Kebakaran Lahan Gambut Kemarau", // Fungsi: Judul kasus ke-3 | Kenapa perlu: Dilema penanganan kebakaran hutan saat musim kemarau.
            "Proyek Jalan Tol Lintas Hutan", // Fungsi: Judul kasus ke-4 | Kenapa perlu: Dilema pembangunan infrastruktur yang membelah habitat satwa.
            "Tambang Emas Terbuka di Hulu Sungai", // Fungsi: Judul kasus ke-5 | Kenapa perlu: Dilema pajak tambang besar dengan risiko pencemaran sungai.
            "Program Ekowisata & Adopsi Pohon", // Fungsi: Judul kasus ke-6 | Kenapa perlu: Dilema investasi wisata alam jangka panjang vs pajak kayu cepat.
            "Perburuan Satwa Endemik Langka", // Fungsi: Judul kasus ke-7 | Kenapa perlu: Dilema pengawasan satwa langka dari ancaman pemburu gelap.
            "Krisis Anggaran Daerah Tahunan", // Fungsi: Judul kasus ke-8 | Kenapa perlu: Dilema menutup defisit gaji staf dengan menebang kayu jati.
            "Konflik Lahan Masyarakat Adat", // Fungsi: Judul kasus ke-9 | Kenapa perlu: Dilema membela hak hutan adat atau mendukung ekspansi pabrik.
            "Restorasi Bibit Pohon Endemik", // Fungsi: Judul kasus ke-10 | Kenapa perlu: Dilema mendanai reboisasi kampus atau proyek komersial.
            "Pembangunan Smelter Nikel di Pesisir Hutan", // Fungsi: Judul kasus ke-11 | Kenapa perlu: Dilema industri pemurnian nikel terhadap ekosistem hutan bakau.
            "Eksplorasi Tanaman Obat Langka" // Fungsi: Judul kasus ke-12 | Kenapa perlu: Dilema penjualan hak panen tanaman hutan kepada perusahaan asing.
        }; // Fungsi: Menutup pengisian array judulEvent | Kenapa perlu: Menandai akhir daftar judul kasus.

        String[] deskripsiEvent = { // Fungsi: Menyimpan penjelasan lengkap dari masing-masing 12 kasus | Kenapa perlu: Memberi konteks cerita agar pemain bisa mempertimbangkan dampak pilihannya.
            "Korporasi menawarkan dana segar untuk membuka 200 hektar hutan menjadi perkebunan sawit.", // Fungsi: Cerita kasus ke-1 | Kenapa perlu: Menjelaskan detail tawaran konsesi sawit.
            "Sindikat penebang kayu ilegal terdeteksi di sektor utara. Patroli butuh anggaran besar.", // Fungsi: Cerita kasus ke-2 | Kenapa perlu: Menjelaskan ancaman penebangan liar.
            "Titik api muncul akibat kemarau panjang. Pemadaman helikopter memakan biaya tinggi.", // Fungsi: Cerita kasus ke-3 | Kenapa perlu: Menjelaskan kondisi darurat kebakaran lahan.
            "Pemerintah menawarkan kompensasi jika jalur tol diizinkan membelah koridor satwa liar.", // Fungsi: Cerita kasus ke-4 | Kenapa perlu: Menjelaskan dampak pembangunan jalan tol.
            "Investor tambang menjanjikan pajak instan, namun limbah merkuri mengancam sungai hutan.", // Fungsi: Cerita kasus ke-5 | Kenapa perlu: Menjelaskan risiko limbah tambang emas.
            "Komunitas pecinta alam mengusulkan jalur ekowisata. Butuh modal awal tapi menjaga pohon.", // Fungsi: Cerita kasus ke-6 | Kenapa perlu: Menjelaskan peluang ekowisata berkelanjutan.
            "Pasar gelap mengincar harimau dan rangkong. Suap mengalir jika pengawasan dilonggarkan.", // Fungsi: Cerita kasus ke-7 | Kenapa perlu: Menjelaskan ancaman perburuan liar.
            "Kas daerah menipis untuk gaji staf. Penjualan kuota kayu jati dapat menutup defisit.", // Fungsi: Cerita kasus ke-8 | Kenapa perlu: Menjelaskan krisis keuangan daerah.
            "Pabrik kertas ingin menggusur hutan adat. Melindungi warga butuh biaya pendampingan.", // Fungsi: Cerita kasus ke-9 | Kenapa perlu: Menjelaskan konflik lahan masyarakat adat.
            "Universitas lokal mengajak program penanaman 10.000 bibit pohon dengan skema patungan.", // Fungsi: Cerita kasus ke-10 | Kenapa perlu: Menjelaskan program penanaman kembali hutan.
            "Pabrik pemurnian nikel menjanjikan pendapatan tinggi, namun limbah mengancam hutan bakau.", // Fungsi: Cerita kasus ke-11 | Kenapa perlu: Menjelaskan dampak limbah smelter di pesisir.
            "Perusahaan farmasi asing ingin memanen tanaman langka hutan secara masif tanpa budidaya." // Fungsi: Cerita kasus ke-12 | Kenapa perlu: Menjelaskan risiko eksploitasi tanaman obat hutan.
        }; // Fungsi: Menutup pengisian array deskripsiEvent | Kenapa perlu: Menandai akhir daftar cerita kasus.

        String[] teksPilihanA = { // Fungsi: Menyimpan teks opsi A (cenderung pro ekonomi) untuk 12 kasus | Kenapa perlu: Menampilkan pilihan tindakan pertama kepada pemain.
            "Terima Konsesi Sawit", // Fungsi: Teks opsi A kasus ke-1 | Kenapa perlu: Pilihan menerima tawaran bisnis sawit.
            "Biarkan demi Hemat Anggaran", // Fungsi: Teks opsi A kasus ke-2 | Kenapa perlu: Pilihan tidak mengirim patroli agar hemat uang.
            "Sekat Kanal Sederhana", // Fungsi: Teks opsi A kasus ke-3 | Kenapa perlu: Pilihan pemadaman murah tapi kurang maksimal.
            "Setujui Jalur Tol", // Fungsi: Teks opsi A kasus ke-4 | Kenapa perlu: Pilihan mengizinkan proyek jalan tol demi kompensasi.
            "Terbitkan Izin Tambang", // Fungsi: Teks opsi A kasus ke-5 | Kenapa perlu: Pilihan membuka tambang emas demi pajak instan.
            "Tolak, Fokus Pajak Kayu", // Fungsi: Teks opsi A kasus ke-6 | Kenapa perlu: Pilihan menolak ekowisata dan tetap menebang kayu.
            "Kurangi Anggaran Pos Jaga", // Fungsi: Teks opsi A kasus ke-7 | Kenapa perlu: Pilihan melonggarkan penjagaan hutan.
            "Jual Kuota Tebang Kayu", // Fungsi: Teks opsi A kasus ke-8 | Kenapa perlu: Pilihan menjual kayu jati untuk menutup defisit kas.
            "Dukung Ekspansi Pabrik", // Fungsi: Teks opsi A kasus ke-9 | Kenapa perlu: Pilihan memihak pabrik kertas dibanding hutan adat.
            "Alihkan ke Proyek Komersial", // Fungsi: Teks opsi A kasus ke-10 | Kenapa perlu: Pilihan memakai dana untuk proyek komersial.
            "Beri Izin Operasi Penuh", // Fungsi: Teks opsi A kasus ke-11 | Kenapa perlu: Pilihan mengizinkan smelter beroperasi tanpa syarat ketat.
            "Jual Hak Panen Eksklusif" // Fungsi: Teks opsi A kasus ke-12 | Kenapa perlu: Pilihan menjual hak panen tanaman obat secara bebas.
        }; // Fungsi: Menutup pengisian array teksPilihanA | Kenapa perlu: Menandai akhir daftar teks opsi A.

        int[] dampakDanaA = { 28, 12, -5, 32, 35, 18, 15, 24, 28, 15, 36, 26 }; // Fungsi: Menyimpan perubahan poin danaKas jika pemain memilih A | Kenapa perlu: Menghitung penambahan/pengurangan anggaran dari opsi A.
        int[] dampakAlamA = { -22, -18, -18, -25, -28, -14, -22, -18, -22, -10, -30, -20 }; // Fungsi: Menyimpan perubahan poin nilaiAlam jika pemain memilih A | Kenapa perlu: Menghitung kerusakan alam akibat keputusan pro ekonomi.

        String[] teksPilihanB = { // Fungsi: Menyimpan teks opsi B (cenderung pro lingkungan) untuk 12 kasus | Kenapa perlu: Menampilkan pilihan tindakan kedua yang menjaga kelestarian alam.
            "Tolak & Perketat Patroli", // Fungsi: Teks opsi B kasus ke-1 | Kenapa perlu: Pilihan menolak sawit dan menjaga hutan.
            "Kirim Pasukan Polisi Hutan", // Fungsi: Teks opsi B kasus ke-2 | Kenapa perlu: Pilihan menindak penebang liar dengan biaya operasional.
            "Kerahkan Helikopter Pemadam", // Fungsi: Teks opsi B kasus ke-3 | Kenapa perlu: Pilihan pemadaman cepat menggunakan helikopter.
            "Bangun Jembatan Satwa Hijau", // Fungsi: Teks opsi B kasus ke-4 | Kenapa perlu: Pilihan membangun jalur aman bagi satwa liar.
            "Cabut Izin & Rehabilitasi Hulu", // Fungsi: Teks opsi B kasus ke-5 | Kenapa perlu: Pilihan menutup tambang dan memulihkan sungai.
            "Danai Ekowisata Lestari", // Fungsi: Teks opsi B kasus ke-6 | Kenapa perlu: Pilihan mendukung wisata ramah lingkungan.
            "Pasang Kamera Trap & Drone", // Fungsi: Teks opsi B kasus ke-7 | Kenapa perlu: Pilihan memantau satwa langka dengan teknologi.
            "Ajukan Subsidi Hijau", // Fungsi: Teks opsi B kasus ke-8 | Kenapa perlu: Pilihan mencari bantuan dana konservasi tanpa menebang pohon.
            "Lindungi Hutan Adat", // Fungsi: Teks opsi B kasus ke-9 | Kenapa perlu: Pilihan membela masyarakat adat dan kelestarian hutan.
            "Biayai Penanaman Bibit", // Fungsi: Teks opsi B kasus ke-10 | Kenapa perlu: Pilihan mendanai reboisasi 10.000 bibit pohon.
            "Wajibkan Pengolah Limbah", // Fungsi: Teks opsi B kasus ke-11 | Kenapa perlu: Pilihan mewajibkan pabrik membangun instalasi limbah.
            "Bentuk Lab Konservasi Lokal" // Fungsi: Teks opsi B kasus ke-12 | Kenapa perlu: Pilihan meneliti tanaman obat secara berkelanjutan.
        }; // Fungsi: Menutup pengisian array teksPilihanB | Kenapa perlu: Menandai akhir daftar teks opsi B.

        int[] dampakDanaB = { -10, -14, -22, -18, -15, -10, -18, -10, -14, -14, -20, -16 }; // Fungsi: Menyimpan perubahan poin danaKas jika pemain memilih B | Kenapa perlu: Menghitung biaya anggaran yang harus dikeluarkan untuk menjaga alam.
        int[] dampakAlamB = { 6, 10, 6, 6, 10, 14, 14, 6, 14, 18, 8, 12 }; // Fungsi: Menyimpan perubahan poin nilaiAlam jika pemain memilih B | Kenapa perlu: Menghitung kenaikan kelestarian hutan dari keputusan pro lingkungan.

        String[] faktaSDG15 = { // Fungsi: Menyimpan daftar fakta edukasi tentang pelestarian ekosistem darat (SDG 15) | Kenapa perlu: Ditampilkan di akhir permainan sebagai pesan edukasi bagi pemain.
            "Fakta SDG 15: Dunia kehilangan sekitar 10 juta hektar hutan setiap tahun akibat ekspansi lahan.", // Fungsi: Fakta edukasi ke-1 | Kenapa perlu: Memberi informasi tentang laju deforestasi global.
            "Fakta SDG 15: Hutan menampung lebih dari 80% spesies amfibi dan 68% mamalia darat di dunia.", // Fungsi: Fakta edukasi ke-2 | Kenapa perlu: Menjelaskan peran hutan sebagai rumah keanekaragaman hayati.
            "Fakta SDG 15: Sekitar 1,6 miliar manusia bergantung langsung pada hutan untuk penghidupan.", // Fungsi: Fakta edukasi ke-3 | Kenapa perlu: Menunjukkan hubungan hutan dengan kesejahteraan manusia.
            "Fakta SDG 15: Degradasi lahan berdampak buruk bagi 3,2 miliar penduduk bumi." // Fungsi: Fakta edukasi ke-4 | Kenapa perlu: Mengingatkan dampak luas dari kerusakan tanah dan hutan.
        }; // Fungsi: Menutup pengisian array faktaSDG15 | Kenapa perlu: Menandai akhir daftar fakta edukasi.

        // =========================================================================
        // 3. TAMPILAN PEMBUKA & INPUT NAMA PEMAIN
        // =========================================================================
        System.out.println("==================================================================="); // Fungsi: Mencetak garis pembatas atas | Kenapa perlu: Membuat tampilan teks di terminal rapi dan mudah dibaca.
        System.out.println("       KRISIS RIMBA - SIMULASI EKOLOGI VS EKONOMI (SDG 15)         "); // Fungsi: Mencetak judul permainan | Kenapa perlu: Memberi tahu pemain judul dan tema utama aplikasi.
        System.out.println("==================================================================="); // Fungsi: Mencetak garis pembatas judul | Kenapa perlu: Memisahkan judul dengan aturan main di bawahnya.
        System.out.println("Tugas Anda: Menjaga keseimbangan Nilai Alam dan Dana Kas daerah"); // Fungsi: Mencetak penjelasan tujuan permainan baris 1 | Kenapa perlu: Agar pemain paham cara memenangkan permainan.
        System.out.println("selama 12 tahun (4 Level). Jawab sebelum batas waktu habis!"); // Fungsi: Mencetak penjelasan aturan waktu dan level baris 2 | Kenapa perlu: Mengingatkan pemain adanya sistem level dan batas detik.
        System.out.println("===================================================================\n"); // Fungsi: Mencetak garis penutup header dan baris kosong | Kenapa perlu: Memberi jarak sebelum kolom input nama.

        System.out.print("Masukkan Nama Kepala Otorita Hutan: "); // Fungsi: Menampilkan perintah input nama tanpa pindah baris | Kenapa perlu: Agar kursor ketikan pemain berada tepat di sebelah kanan pertanyaan.
        String inputNama = ""; // Fungsi: Menyiapkan variabel penampung nama input pemain | Kenapa perlu: Menyimpan teks nama yang akan dibaca dari keyboard.
        try { // Fungsi: Memulai blok penanganan error saat membaca input nama | Kenapa perlu: Method readLine() mewajibkan penanganan IOException di Java.
            String barisNama = inputReader.readLine(); // Fungsi: Membaca satu baris teks nama yang diketik pemain | Kenapa perlu: Mengambil identitas pemain untuk ditampilkan di dashboard dan laporan akhir.
            if (barisNama != null) { // Fungsi: Mengecek apakah hasil pembacaan tidak null (bukan akhir stream) | Kenapa perlu: Mencegah NullPointerException saat memanggil trim().
                inputNama = barisNama.trim(); // Fungsi: Menghapus spasi di awal dan akhir teks nama | Kenapa perlu: Agar nama yang tersimpan bersih dari spasi tidak sengaja.
            } // Fungsi: Menutup pengecekan barisNama tidak null | Kenapa perlu: Jika null, inputNama tetap string kosong.
        } catch (Exception e) { // Fungsi: Menangkap kemungkinan error pembacaan input | Kenapa perlu: Menjaga program tidak langsung crash jika terjadi gangguan input.
            inputNama = ""; // Fungsi: Mengembalikan inputNama ke kosong jika terjadi error | Kenapa perlu: Agar program tetap bisa lanjut memakai nama default "Rimbawan".
        } // Fungsi: Menutup blok try-catch pembacaan nama | Kenapa perlu: Memastikan variabel inputNama siap diproses di baris berikutnya.

        if (!inputNama.isEmpty()) { // Fungsi: Mengecek apakah pemain mengetikkan nama (tidak kosong) | Kenapa perlu: Mencegah error saat mengambil huruf pertama jika pemain langsung menekan Enter.
            String hurufPertama = inputNama.substring(0, 1).toUpperCase(); // Fungsi: Mengambil huruf pertama nama dan mengubahnya jadi huruf kapital | Kenapa perlu: Merapikan format penulisan nama pemain.
            String sisaHuruf = inputNama.substring(1).toLowerCase(); // Fungsi: Mengambil sisa huruf kedua sampai akhir menjadi huruf kecil | Kenapa perlu: Agar penulisan nama terlihat rapi (contoh: "bUDI" menjadi "Budi").
            namaManajer = hurufPertama + sisaHuruf; // Fungsi: Menggabungkan huruf pertama kapital dengan sisa huruf kecil | Kenapa perlu: Menyimpan nama yang sudah rapi ke variabel namaManajer.
        } // Fungsi: Menutup blok pengecekan inputNama | Kenapa perlu: Jika input kosong, variabel namaManajer tetap memakai nilai awal "Rimbawan".

        // =========================================================================
        // 4. PERULANGAN BERMAIN LAGI (REPLAY LOOP)
        // =========================================================================
        boolean mainLagi = true; // Fungsi: Penanda apakah pemain ingin memulai sesi permainan baru | Kenapa perlu: Mengontrol agar game bisa diulang dari awal jika pemain memilih bermain lagi setelah selesai.

        while (mainLagi) { // Fungsi: Mengulang satu sesi penuh permainan selama mainLagi bernilai true | Kenapa perlu: Memungkinkan pemain bermain berkali-kali tanpa harus menjalankan ulang program.

            // Mengatur ulang kondisi awal permainan untuk sesi baru
            nilaiAlam = 100; // Fungsi: Mengembalikan nilaiAlam ke 100 | Kenapa perlu: Memastikan permainan baru dimulai dengan hutan utuh 100%.
            danaKas = 50; // Fungsi: Mengembalikan danaKas ke 50 | Kenapa perlu: Memastikan permainan baru dimulai dengan anggaran awal 50 Koin.
            tahunBerjalan = 1; // Fungsi: Mengembalikan tahunBerjalan ke 1 | Kenapa perlu: Memulai progres permainan dari tahun pertama.
            levelSaatIni = 1; // Fungsi: Mengembalikan levelSaatIni ke 1 | Kenapa perlu: Memulai tingkat kesulitan dari Level 1.
            batasDetikLevel = 15; // Fungsi: Mengembalikan batas waktu ke 15 detik | Kenapa perlu: Menyesuaikan timer dengan aturan Level 1.
            gameSelesai = false; // Fungsi: Mengembalikan status gameSelesai ke false | Kenapa perlu: Agar perulangan game loop bisa berjalan untuk sesi baru.
            boolean keluarManual = false; // Fungsi: Penanda apakah pemain memilih keluar [K] secara manual | Kenapa perlu: Jika keluar manual lewat K, program langsung berhenti tanpa menanyakan bermain lagi.
            boolean akhirStream = false; // Fungsi: Penanda jika stream input tertutup (EOF) | Kenapa perlu: Mencegah perulangan tak terbatas jika input ditutup sebelum game selesai.
            boolean easterEggDipakai = false; // Fungsi: Penanda apakah kode rahasia "SDG15" sudah dipakai pada sesi ini | Kenapa perlu: Membatasi agar bonus easter egg di tengah game hanya aktif 1 kali per permainan.

            // Easter Egg Nama Manajer Rahasia (khusus versi CLI)
            if (namaManajer.equalsIgnoreCase("Lorax")) { // Fungsi: Mengecek apakah pemain memakai nama rahasia "Lorax" | Kenapa perlu: Mengaktifkan easter egg penjaga hutan legendaris dengan bonus dana awal.
                danaKas = 65; // Fungsi: Menambah modal danaKas awal menjadi 65 Koin (+15 bonus) | Kenapa perlu: Memberi hadiah kecil bagi pemain yang menemukan nama rahasia.
                System.out.println("\n[EASTER EGG] \"I speak for the trees!\" - Roh Penjaga Rimba memberkati misi Anda (+15 Koin awal)!"); // Fungsi: Mencetak pesan easter egg Lorax | Kenapa perlu: Memberi kejutan interaktif saat pemain mengetikkan nama rahasia.
            } else if (namaManajer.equalsIgnoreCase("Alex") || namaManajer.equalsIgnoreCase("Imanuel") || namaManajer.equalsIgnoreCase("Immanuel")) { // Fungsi: Mengecek apakah pemain memakai nama pembuat game | Kenapa perlu: Mengaktifkan easter egg apresiasi developer.
                danaKas = 60; // Fungsi: Menambah modal danaKas awal menjadi 60 Koin (+10 bonus) | Kenapa perlu: Memberi bonus kecil pada mode developer.
                System.out.println("\n[EASTER EGG] Halo Sang Arsitek Rimba (" + namaManajer + ")! Dana hibah developer +10 Koin diberikan."); // Fungsi: Mencetak pesan easter egg nama pembuat game | Kenapa perlu: Memberi sentuhan personal khas proyek pembuatnya.
            } // Fungsi: Menutup pengecekan easter egg nama manajer | Kenapa perlu: Jika bukan nama rahasia, danaKas tetap normal 50 Koin.

            for (int i = 0; i < maxTahun; i++) { // Fungsi: Mengulang sebanyak 12 tahun untuk membersihkan riwayat lama | Kenapa perlu: Agar data statistik permainan sebelumnya tidak tercampur ke sesi baru.
                riwayatAlam[i] = 0; // Fungsi: Mengosongkan catatan alam tahun ke-i | Kenapa perlu: Menyiapkan slot kosong untuk sesi baru.
                riwayatDana[i] = 0; // Fungsi: Mengosongkan catatan dana tahun ke-i | Kenapa perlu: Menyiapkan slot kosong untuk sesi baru.
            } // Fungsi: Menutup pembersihan array riwayat | Kenapa perlu: Riwayat tahunan siap mencatat permainan baru.

            // Mengacak urutan kasus untuk setiap sesi baru agar tidak membosankan
            for (int i = judulEvent.length - 1; i > 0; i--) { // Fungsi: Melakukan perulangan mundur dari indeks terakhir ke indeks 1 | Kenapa perlu: Algoritma dasar untuk mengacak posisi elemen array satu per satu.
                int j = (int) (Math.random() * (i + 1)); // Fungsi: Menghasilkan angka indeks acak dari 0 sampai i | Kenapa perlu: Menentukan posisi tukar secara acak menggunakan Math.random() bawaan Java.

                String tempStr = judulEvent[i]; // Fungsi: Menyimpan sementara judulEvent ke-i | Kenapa perlu: Agar data ke-i tidak hilang saat ditimpa data ke-j.
                judulEvent[i] = judulEvent[j]; // Fungsi: Memindahkan judulEvent ke-j ke posisi i | Kenapa perlu: Bagian dari proses pertukaran posisi acak.
                judulEvent[j] = tempStr; // Fungsi: Memasukkan judulEvent lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran judulEvent.

                tempStr = deskripsiEvent[i]; // Fungsi: Menyimpan sementara deskripsiEvent ke-i | Kenapa perlu: Menjaga agar deskripsi tetap cocok dengan judul yang ditukar.
                deskripsiEvent[i] = deskripsiEvent[j]; // Fungsi: Memindahkan deskripsiEvent ke-j ke posisi i | Kenapa perlu: Menyelaraskan urutan deskripsi dengan judul.
                deskripsiEvent[j] = tempStr; // Fungsi: Memasukkan deskripsiEvent lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran deskripsiEvent.

                tempStr = teksPilihanA[i]; // Fungsi: Menyimpan sementara teksPilihanA ke-i | Kenapa perlu: Menjaga agar teks opsi A tetap sesuai dengan kasusnya.
                teksPilihanA[i] = teksPilihanA[j]; // Fungsi: Memindahkan teksPilihanA ke-j ke posisi i | Kenapa perlu: Menyelaraskan teks opsi A dengan judul kasus.
                teksPilihanA[j] = tempStr; // Fungsi: Memasukkan teksPilihanA lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran teksPilihanA.

                int tempInt = dampakDanaA[i]; // Fungsi: Menyimpan sementara angka dampakDanaA ke-i | Kenapa perlu: Menjaga agar poin dana opsi A tidak tertukar ke kasus lain.
                dampakDanaA[i] = dampakDanaA[j]; // Fungsi: Memindahkan dampakDanaA ke-j ke posisi i | Kenapa perlu: Menyelaraskan poin dana A dengan kasusnya.
                dampakDanaA[j] = tempInt; // Fungsi: Memasukkan dampakDanaA lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran dampakDanaA.

                tempInt = dampakAlamA[i]; // Fungsi: Menyimpan sementara angka dampakAlamA ke-i | Kenapa perlu: Menjaga agar poin alam opsi A tetap sesuai dengan kasusnya.
                dampakAlamA[i] = dampakAlamA[j]; // Fungsi: Memindahkan dampakAlamA ke-j ke posisi i | Kenapa perlu: Menyelaraskan poin alam A dengan kasusnya.
                dampakAlamA[j] = tempInt; // Fungsi: Memasukkan dampakAlamA lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran dampakAlamA.

                tempStr = teksPilihanB[i]; // Fungsi: Menyimpan sementara teksPilihanB ke-i | Kenapa perlu: Menjaga agar teks opsi B tetap sesuai dengan kasusnya.
                teksPilihanB[i] = teksPilihanB[j]; // Fungsi: Memindahkan teksPilihanB ke-j ke posisi i | Kenapa perlu: Menyelaraskan teks opsi B dengan judul kasus.
                teksPilihanB[j] = tempStr; // Fungsi: Memasukkan teksPilihanB lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran teksPilihanB.

                tempInt = dampakDanaB[i]; // Fungsi: Menyimpan sementara angka dampakDanaB ke-i | Kenapa perlu: Menjaga agar poin dana opsi B tetap sesuai dengan kasusnya.
                dampakDanaB[i] = dampakDanaB[j]; // Fungsi: Memindahkan dampakDanaB ke-j ke posisi i | Kenapa perlu: Menyelaraskan poin dana B dengan kasusnya.
                dampakDanaB[j] = tempInt; // Fungsi: Memasukkan dampakDanaB lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran dampakDanaB.

                tempInt = dampakAlamB[i]; // Fungsi: Menyimpan sementara angka dampakAlamB ke-i | Kenapa perlu: Menjaga agar poin alam opsi B tetap sesuai dengan kasusnya.
                dampakAlamB[i] = dampakAlamB[j]; // Fungsi: Memindahkan dampakAlamB ke-j ke posisi i | Kenapa perlu: Menyelaraskan poin alam B dengan kasusnya.
                dampakAlamB[j] = tempInt; // Fungsi: Memasukkan dampakAlamB lama ke posisi j | Kenapa perlu: Menyelesaikan pertukaran dampakAlamB.
            } // Fungsi: Menutup perulangan pengacakan array | Kenapa perlu: Semua 12 kasus kini sudah tersusun dalam urutan acak yang sinkron.

            // =========================================================================
            // 5. PERULANGAN UTAMA PERMAINAN (GAME LOOP)
            // =========================================================================
            int indexEvent = 0; // Fungsi: Menyimpan indeks kasus yang sedang aktif dari array | Kenapa perlu: Menunjuk kasus ke berapa yang harus dimunculkan pada tahun berjalan.

        while (tahunBerjalan <= maxTahun && !gameSelesai) { // Fungsi: Mengulang permainan selama tahun <= 12 dan game belum selesai | Kenapa perlu: Inti mekanisme permainan berbasis giliran (turn-based) tiap tahun.

            // Membuat visual bar indikator Alam menggunakan perulangan for
            int jumlahBlokAlam = nilaiAlam / 10; // Fungsi: Menghitung jumlah tanda '#' untuk bar Alam (tiap 10 poin = 1 blok) | Kenapa perlu: Mengubah angka 0-100 menjadi skala 0-10 blok visual.
            String barAlam = "["; // Fungsi: Memulai teks bar visual Alam dengan kurung siku buka | Kenapa perlu: Sebagai bingkai kiri indikator bar di terminal.
            for (int i = 0; i < 10; i++) { // Fungsi: Mengulang sebanyak 10 kali untuk mengisi 10 kotak bar Alam | Kenapa perlu: Membentuk panjang bar yang konsisten yaitu 10 karakter.
                if (i < jumlahBlokAlam) { // Fungsi: Mengecek apakah posisi i masih di bawah jumlah blok aktif | Kenapa perlu: Menentukan kapan harus menggambar '#' (terisi) atau '-' (kosong).
                    barAlam = barAlam + "#"; // Fungsi: Menambahkan karakter '#' ke teks barAlam | Kenapa perlu: Melambangkan poin alam yang masih tersisa.
                } else { // Fungsi: Cabang jika posisi i sudah melebihi nilaiAlam saat ini | Kenapa perlu: Mengisi sisa bar yang kosong.
                    barAlam = barAlam + "-"; // Fungsi: Menambahkan karakter '-' ke teks barAlam | Kenapa perlu: Melambangkan poin alam yang sudah berkurang.
                } // Fungsi: Menutup percabangan if-else barAlam | Kenapa perlu: Mengakhiri pengecekan satu kotak bar.
            } // Fungsi: Menutup perulangan for barAlam | Kenapa perlu: Semua 10 kotak bar Alam sudah selesai dirangkai.
            barAlam = barAlam + "]"; // Fungsi: Menutup teks barAlam dengan kurung siku tutup | Kenapa perlu: Menyempurnakan tampilan bar seperti [########--].

            // Membuat visual bar indikator Dana menggunakan perulangan for
            int jumlahBlokDana = danaKas / 10; // Fungsi: Menghitung jumlah tanda '#' untuk bar Dana (tiap 10 koin = 1 blok) | Kenapa perlu: Mengubah angka danaKas menjadi skala 0-10 blok visual.
            String barDana = "["; // Fungsi: Memulai teks bar visual Dana dengan kurung siku buka | Kenapa perlu: Sebagai bingkai kiri indikator anggaran.
            for (int i = 0; i < 10; i++) { // Fungsi: Mengulang sebanyak 10 kali untuk mengisi 10 kotak bar Dana | Kenapa perlu: Membentuk panjang bar anggaran yang seragam.
                if (i < jumlahBlokDana) { // Fungsi: Mengecek apakah posisi i masih di bawah jumlah blok dana aktif | Kenapa perlu: Menentukan pengisian blok terisi atau kosong.
                    barDana = barDana + "#"; // Fungsi: Menambahkan karakter '#' ke teks barDana | Kenapa perlu: Melambangkan saldo anggaran yang tersedia.
                } else { // Fungsi: Cabang jika posisi i melebihi jumlah blok dana | Kenapa perlu: Mengisi bagian bar anggaran yang kosong.
                    barDana = barDana + "-"; // Fungsi: Menambahkan karakter '-' ke teks barDana | Kenapa perlu: Melambangkan kapasitas anggaran yang kosong.
                } // Fungsi: Menutup percabangan if-else barDana | Kenapa perlu: Mengakhiri pengecekan satu kotak bar dana.
            } // Fungsi: Menutup perulangan for barDana | Kenapa perlu: Semua 10 kotak bar Dana sudah selesai dirangkai.
            barDana = barDana + "]"; // Fungsi: Menutup teks barDana dengan kurung siku tutup | Kenapa perlu: Menyempurnakan tampilan bar seperti [#####-----].

            // Menampilkan Dashboard Status Pemain
            System.out.println("\n==================================================================="); // Fungsi: Mencetak garis pembatas atas dashboard | Kenapa perlu: Memisahkan giliran tahun sebelumnya dengan tahun yang baru.
            System.out.println("Manajer : " + namaManajer + " | Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")"); // Fungsi: Menampilkan nama manajer, level, dan nama wilayah | Kenapa perlu: Agar pemain tahu tingkat kesulitan dan wilayah yang sedang dikelola.
            System.out.println("Tahun   : " + tahunBerjalan + " dari " + maxTahun + " | Batas Waktu: " + batasDetikLevel + " detik"); // Fungsi: Menampilkan tahun berjalan dan batas detik level | Kenapa perlu: Menginformasikan sisa tahun dan waktu berpikir yang tersedia.
            System.out.println("Ekosistem Hutan (Alam) : " + barAlam + " " + nilaiAlam + "%"); // Fungsi: Menampilkan bar visual dan angka persentase Alam | Kenapa perlu: Memudahkan pemain memantau kondisi ekosistem hutan.
            System.out.println("Anggaran Daerah (Dana) : " + barDana + " " + danaKas + " Koin"); // Fungsi: Menampilkan bar visual dan angka Koin Dana | Kenapa perlu: Memudahkan pemain memantau kondisi keuangan daerah.
            System.out.println("==================================================================="); // Fungsi: Mencetak garis pembatas bawah dashboard | Kenapa perlu: Merapikan tampilan status sebelum masuk ke teks kasus.

            // Menampilkan Kasus Dilema Tahun Ini
            System.out.println("\n-------------------------------------------------------------------"); // Fungsi: Mencetak garis pemisah kartu kasus | Kenapa perlu: Memfokuskan perhatian pemain pada masalah tahun ini.
            System.out.println("[LEVEL " + levelSaatIni + "] TAHUN KE-" + tahunBerjalan + " | KASUS: " + judulEvent[indexEvent].toUpperCase()); // Fungsi: Menampilkan level, tahun, dan judul kasus dalam huruf kapital | Kenapa perlu: Menegaskan pokok permasalahan yang harus segera diputuskan.
            System.out.println("-------------------------------------------------------------------"); // Fungsi: Mencetak garis bawah judul kasus | Kenapa perlu: Memisahkan judul dengan deskripsi cerita.
            System.out.println(deskripsiEvent[indexEvent]); // Fungsi: Mencetak deskripsi kasus sesuai indexEvent aktif | Kenapa perlu: Memberi informasi lengkap kepada pemain sebelum memilih A atau B.
            System.out.println(); // Fungsi: Mencetak satu baris kosong | Kenapa perlu: Memberi ruang napas visual antara cerita dan daftar pilihan.
            System.out.println("[A] " + teksPilihanA[indexEvent] + " (Dana: " + dampakDanaA[indexEvent] + " | Alam: " + dampakAlamA[indexEvent] + ")"); // Fungsi: Menampilkan opsi A beserta dampak poin Dana dan Alam | Kenapa perlu: Agar pemain bisa menimbang untung-rugi opsi A secara strategis.
            System.out.println("[B] " + teksPilihanB[indexEvent] + " (Dana: " + dampakDanaB[indexEvent] + " | Alam: " + dampakAlamB[indexEvent] + ")"); // Fungsi: Menampilkan opsi B beserta dampak poin Dana dan Alam | Kenapa perlu: Agar pemain bisa menimbang untung-rugi opsi B secara strategis.
            System.out.println("[K] Keluar dari Permainan"); // Fungsi: Menampilkan opsi keluar dari permainan | Kenapa perlu: Memberi jalan keluar yang aman jika pemain ingin berhenti di tengah jalan.

            // Menampilkan & Mengukur Timer Berpikir Pemain Secara Real-Time di CLI
            System.out.println("\n[TIMER] Batas waktu memutuskan pada Level " + levelSaatIni + ": " + batasDetikLevel + " detik!"); // Fungsi: Menampilkan peringatan batas detik sebelum timer hitung mundur berjalan | Kenapa perlu: Memberi tahu pemain berapa detik waktu maksimal yang dimiliki.

            String pilihan = ""; // Fungsi: Menyiapkan variabel penampung pilihan A, B, atau K | Kenapa perlu: Menyimpan keputusan pemain setelah timer selesai menunggu input.
            boolean waktuHabis = false; // Fungsi: Penanda apakah batas waktu habis sebelum pemain menjawab | Kenapa perlu: Memicu penalti otomatis dan melanjutkan giliran tanpa harus menunggu Enter.
            double waktuMulai = System.currentTimeMillis(); // Fungsi: Mencatat waktu sistem saat pertanyaan muncul (dalam milidetik) | Kenapa perlu: Sebagai titik awal penghitungan sisa waktu timer dan durasi berpikir pemain.
            int sisaDetikSebelumnya = -1; // Fungsi: Menyimpan angka sisa detik yang terakhir dicetak ke layar | Kenapa perlu: Agar tampilan timer hanya diperbarui tiap 1 detik berubah, bukan berkedip terus-menerus.

            try { // Fungsi: Memulai blok penanganan error untuk loop timer dan pembacaan input | Kenapa perlu: Method ready(), readLine(), dan Thread.sleep() memerlukan try-catch.
                while (true) { // Fungsi: Mengulang pengecekan waktu dan input sampai pemain menekan Enter atau waktu habis | Kenapa perlu: Memungkinkan timer hitung mundur terus bergerak selagi menunggu ketikan pemain.
                    double waktuSekarang = System.currentTimeMillis(); // Fungsi: Mengambil waktu sistem terkini dalam milidetik | Kenapa perlu: Menghitung berapa detik yang sudah berlalu sejak pertanyaan muncul.
                    int detikBerjalan = (int) ((waktuSekarang - waktuMulai) / 1000.0); // Fungsi: Menghitung jumlah detik penuh yang telah berlalu | Kenapa perlu: Menentukan pengurangan angka hitung mundur dari batasDetikLevel.
                    int sisaDetik = batasDetikLevel - detikBerjalan; // Fungsi: Menghitung sisa detik yang masih tersedia | Kenapa perlu: Ditampilkan sebagai angka hitung mundur di CLI.
                    if (sisaDetik < 0) { // Fungsi: Mengecek apakah sisa detik sudah turun di bawah 0 | Kenapa perlu: Mencegah tampilan angka negatif setelah waktu habis.
                        sisaDetik = 0; // Fungsi: Mengunci sisaDetik minimal di angka 0 | Kenapa perlu: Menandai kondisi waktu habis.
                    } // Fungsi: Menutup batas bawah sisaDetik | Kenapa perlu: Menjamin sisaDetik selalu >= 0.

                    if (sisaDetik != sisaDetikSebelumnya) { // Fungsi: Mengecek apakah angka detik berubah sejak pembaruan layar terakhir | Kenapa perlu: Menghindari pencetakan ulang baris yang sama berkali-kali dalam 1 detik.
                        int jumlahBlokWaktu = (int) Math.ceil((sisaDetik * 10.0) / batasDetikLevel); // Fungsi: Menghitung jumlah blok '#' untuk bar timer (skala 0-10) | Kenapa perlu: Memberikan indikator visual sisa waktu yang menyusut tiap detik.
                        String barWaktu = "["; // Fungsi: Memulai string bar visual timer dengan kurung siku buka | Kenapa perlu: Membentuk bingkai kiri bar hitung mundur.
                        for (int i = 0; i < 10; i++) { // Fungsi: Mengulang 10 kali untuk menyusun 10 karakter bar timer | Kenapa perlu: Menjaga panjang bar timer konsisten seperti bar Alam dan Dana.
                            if (i < jumlahBlokWaktu) { // Fungsi: Mengecek apakah posisi i masih dalam porsi waktu tersisa | Kenapa perlu: Mengisi '#' untuk sisa waktu atau '-' untuk waktu terpakai.
                                barWaktu = barWaktu + "#"; // Fungsi: Menambahkan karakter '#' ke barWaktu | Kenapa perlu: Melambangkan sisa waktu berpikir yang masih ada.
                            } else { // Fungsi: Cabang untuk bagian waktu yang sudah habis | Kenapa perlu: Mengisi sisa kotak bar yang kosong.
                                barWaktu = barWaktu + "-"; // Fungsi: Menambahkan karakter '-' ke barWaktu | Kenapa perlu: Melambangkan waktu yang sudah berlalu.
                            } // Fungsi: Menutup percabangan pengisian karakter barWaktu | Kenapa perlu: Mengakhiri satu langkah penyusunan bar timer.
                        } // Fungsi: Menutup perulangan for barWaktu | Kenapa perlu: Seluruh 10 kotak bar timer sudah selesai dirangkai.
                        barWaktu = barWaktu + "]"; // Fungsi: Menutup string barWaktu dengan kurung siku tutup | Kenapa perlu: Menyempurnakan tampilan bar seperti [########--].

                        if (sisaDetik > 0) { // Fungsi: Mengecek apakah waktu masih tersisa (> 0 detik) | Kenapa perlu: Memilih format tampilan hitung mundur normal atau pesan waktu habis.
                            String teksDetik = (sisaDetik < 10) ? ("0" + sisaDetik) : ("" + sisaDetik); // Fungsi: Memformat angka detik agar selalu 2 digit (misal 09) | Kenapa perlu: Menjaga panjang baris tetap konstan saat menimpa baris dengan '\r'.
                            System.out.print("\r[TIMER] Sisa Waktu: " + teksDetik + " detik " + barWaktu + " | Pilihan (A/B/K): "); // Fungsi: Menimpa baris yang sama di terminal dengan sisa waktu terbaru | Kenapa perlu: Menampilkan timer hitung mundur secara langsung di CLI tanpa memenuhi layar.
                        } else { // Fungsi: Cabang jika sisaDetik sudah mencapai 0 | Kenapa perlu: Memberi peringatan langsung di CLI bahwa batas waktu sudah habis.
                            System.out.println("\r[TIMER] WAKTU HABIS! (-5)    " + barWaktu + " | Waktu berakhir!     "); // Fungsi: Menimpa baris timer dengan status waktu habis lalu pindah baris | Kenapa perlu: Memastikan tampilan 0 detik terlihat jelas sebelum penalti dicetak.
                        } // Fungsi: Menutup percabangan format tampilan timer | Kenapa perlu: Baris prompt timer sudah siap ditampilkan ke layar.
                        System.out.flush(); // Fungsi: Memaksa teks di buffer output langsung tercetak ke terminal | Kenapa perlu: Karena tanpa println, print('\r'...) bisa tertahan di buffer dan tidak langsung terlihat.
                        sisaDetikSebelumnya = sisaDetik; // Fungsi: Memperbarui catatan detik terakhir yang sudah ditampilkan | Kenapa perlu: Agar tidak mencetak ulang sebelum detik berikutnya tiba.
                    } // Fungsi: Menutup pengecekan perubahan detik | Kenapa perlu: Mengakhiri blok pembaruan tampilan timer.

                    if (inputReader.ready()) { // Fungsi: Mengecek apakah pemain sudah menekan Enter dan input siap dibaca | Kenapa perlu: Keluar dari loop hitung mundur seketika saat jawaban dikirim.
                        break; // Fungsi: Menghentikan perulangan timer | Kenapa perlu: Agar program bisa langsung membaca pilihan pemain lewat readLine().
                    } // Fungsi: Menutup pengecekan inputReader.ready() | Kenapa perlu: Jika belum ada Enter, cek apakah waktu sudah habis.

                    if (sisaDetik <= 0) { // Fungsi: Mengecek apakah sisa detik sudah mencapai 0 tanpa ada input yang masuk | Kenapa perlu: Menghentikan giliran otomatis agar penalti langsung berjalan tanpa menunggu Enter.
                        waktuHabis = true; // Fungsi: Menandai bahwa giliran ini berakhir karena waktu habis | Kenapa perlu: Memicu cabang penalti otomatis setelah keluar dari loop timer.
                        break; // Fungsi: Menghentikan perulangan timer | Kenapa perlu: Segera menerapkan penalti keterlambatan birokrasi.
                    } // Fungsi: Menutup pengecekan batas waktu habis | Kenapa perlu: Jika waktu masih ada, lanjut menunggu sebentar.

                    Thread.sleep(100); // Fungsi: Menjeda eksekusi selama 100 milidetik (0,1 detik) | Kenapa perlu: Menghemat penggunaan CPU selagi menunggu input pemain namun tetap responsif.
                } // Fungsi: Menutup perulangan while timer | Kenapa perlu: Program keluar dari loop ini tepat setelah pemain mengirim input atau waktu habis.

                if (!waktuHabis) { // Fungsi: Mengecek apakah pemain menjawab sebelum waktu habis | Kenapa perlu: Hanya memanggil readLine() jika memang ada input yang siap dibaca.
                    String barisPilihan = inputReader.readLine(); // Fungsi: Membaca baris input pilihan pemain yang sudah siap | Kenapa perlu: Mengambil teks pilihan A, B, atau K dari keyboard.
                    if (barisPilihan == null) { // Fungsi: Mengecek jika aliran input berakhir (EOF) | Kenapa perlu: Mencegah error dan menghentikan game dengan aman jika stream input ditutup.
                        akhirStream = true; // Fungsi: Menandai bahwa stream input sudah habis (EOF) | Kenapa perlu: Agar loop bermain lagi di luar juga berhenti dengan aman.
                        gameSelesai = true; // Fungsi: Menandai permainan selesai | Kenapa perlu: Menghentikan perulangan utama game.
                        break; // Fungsi: Keluar dari loop utama permainan | Kenapa perlu: Program langsung menuju penutupan inputReader.
                    } // Fungsi: Menutup pengecekan EOF | Kenapa perlu: Memastikan barisPilihan aman untuk diproses.
                    pilihan = barisPilihan.trim().toUpperCase(); // Fungsi: Menghapus spasi berlebih dan mengubah pilihan ke huruf kapital | Kenapa perlu: Agar input huruf kecil seperti 'a' atau 'b' tetap dianggap sah.
                } // Fungsi: Menutup pengecekan !waktuHabis untuk pembacaan input | Kenapa perlu: Jika waktuHabis true, program tidak memblokir menunggu Enter.
            } catch (Exception e) { // Fungsi: Menangkap kemungkinan error selama loop timer atau baca input | Kenapa perlu: Mencegah program berhenti mendadak karena gangguan I/O atau interupsi thread.
                pilihan = ""; // Fungsi: Mengosongkan pilihan jika terjadi error | Kenapa perlu: Agar ditangani sebagai input tidak dikenali dengan aman.
            } // Fungsi: Menutup blok try-catch timer dan input | Kenapa perlu: Melanjutkan ke perhitungan durasi dan dampak keputusan.

            double waktuSelesai = System.currentTimeMillis(); // Fungsi: Mencatat waktu sistem tepat setelah pemain menekan Enter atau waktu habis | Kenapa perlu: Sebagai titik akhir penghitungan durasi berpikir pemain.

            double durasiBerpikir = (waktuSelesai - waktuMulai) / 1000.0; // Fungsi: Menghitung selisih waktu lalu dibagi 1000.0 agar menjadi satuan detik | Kenapa perlu: Mengonversi milidetik menjadi detik bertipe double.
            double durasiTampil = Math.round(durasiBerpikir * 10.0) / 10.0; // Fungsi: Membulatkan durasi detik menjadi 1 angka di belakang koma | Kenapa perlu: Agar angka detik yang dicetak di layar rapi dan tidak terlalu panjang.

            // Memproses Pilihan Pemain atau Kondisi Waktu Habis
            if (waktuHabis || pilihan.equals("A") || pilihan.equals("B")) { // Fungsi: Mengecek apakah waktu habis atau pemain memilih A/B | Kenapa perlu: Kedua kondisi tersebut memengaruhi skor Alam & Dana lalu memajukan tahun.
                if (waktuHabis) { // Fungsi: Mengecek jika giliran berakhir karena waktu habis | Kenapa perlu: Langsung memberi penalti -5 Alam dan -5 Dana tanpa memilih A atau B.
                    System.out.println("\n[!] WAKTU HABIS! Anda tidak mengambil keputusan dalam " + batasDetikLevel + " detik."); // Fungsi: Menampilkan peringatan keras bahwa waktu giliran ini telah habis | Kenapa perlu: Memberi tahu pemain alasan berkurangnya skor secara otomatis.
                    System.out.println(">> Penalti keterlambatan birokrasi: Alam -5 dan Dana -5."); // Fungsi: Menampilkan rincian penalti yang diterapkan | Kenapa perlu: Memperjelas dampak penalti ke ekosistem dan anggaran daerah.
                    danaKas = danaKas - 5; // Fungsi: Mengurangi danaKas sebanyak 5 poin akibat waktu habis | Kenapa perlu: Menghukum kelambanan keputusan di tingkat birokrasi.
                    nilaiAlam = nilaiAlam - 5; // Fungsi: Mengurangi nilaiAlam sebanyak 5 poin akibat waktu habis | Kenapa perlu: Menghukum kelambanan penanganan krisis hutan.
                } else { // Fungsi: Cabang jika pemain berhasil memilih A atau B | Kenapa perlu: Menampilkan durasi berpikir dan menerapkan dampak pilihan A atau B.
                    System.out.println("\n>> Waktu berpikir Anda: " + durasiTampil + " detik (Batas: " + batasDetikLevel + " detik)."); // Fungsi: Menampilkan lama waktu berpikir pemain dibandingkan batasnya | Kenapa perlu: Memberi umpan balik langsung apakah pemain menjawab tepat waktu atau terlambat.

                    int penaltiDana = 0; // Fungsi: Menyiapkan variabel penalti dana dengan nilai awal 0 | Kenapa perlu: Menyimpan pengurangan dana jika pemain melewati batas waktu.
                    int penaltiAlam = 0; // Fungsi: Menyiapkan variabel penalti alam dengan nilai awal 0 | Kenapa perlu: Menyimpan pengurangan alam jika pemain melewati batas waktu.

                    if (durasiBerpikir >= batasDetikLevel) { // Fungsi: Mengecek apakah durasi berpikir mencapai atau melebihi batasDetikLevel | Kenapa perlu: Menentukan apakah pemain layak mendapat hukuman keterlambatan birokrasi.
                        penaltiDana = -5; // Fungsi: Mengisi penalti dana sebesar -5 poin | Kenapa perlu: Menghukum keterlambatan keputusan dengan kerugian anggaran.
                        penaltiAlam = -5; // Fungsi: Mengisi penalti alam sebesar -5 poin | Kenapa perlu: Menghukum keterlambatan keputusan dengan kerusakan ekosistem.
                        System.out.println("[!] WAKTU HABIS! Keterlambatan birokrasi membuat Alam -5 dan Dana -5."); // Fungsi: Menampilkan peringatan bahwa waktu habis dan penalti berlaku | Kenapa perlu: Menjelaskan kepada pemain mengapa skornya berkurang tambahan 5 poin.
                    } // Fungsi: Menutup pengecekan keterlambatan timer | Kenapa perlu: Jika menjawab tepat waktu, penalti tetap 0.

                    if (pilihan.equals("A")) { // Fungsi: Mengecek jika pemain memilih opsi A | Kenapa perlu: Menerapkan dampak skor khusus untuk pilihan A.
                        System.out.println(">> Keputusan: " + teksPilihanA[indexEvent]); // Fungsi: Menampilkan konfirmasi teks pilihan A yang diambil | Kenapa perlu: Memperjelas tindakan yang baru saja diputuskan pemain.
                        danaKas = danaKas + dampakDanaA[indexEvent] + penaltiDana; // Fungsi: Menjumlahkan danaKas lama dengan dampak A dan penalti waktu | Kenapa perlu: Memperbarui saldo anggaran daerah setelah keputusan diambil.
                        nilaiAlam = nilaiAlam + dampakAlamA[indexEvent] + penaltiAlam; // Fungsi: Menjumlahkan nilaiAlam lama dengan dampak A dan penalti waktu | Kenapa perlu: Memperbarui kondisi hutan setelah keputusan diambil.
                    } else { // Fungsi: Cabang jika pemain memilih opsi B | Kenapa perlu: Menerapkan dampak skor khusus untuk pilihan B.
                        System.out.println(">> Keputusan: " + teksPilihanB[indexEvent]); // Fungsi: Menampilkan konfirmasi teks pilihan B yang diambil | Kenapa perlu: Memperjelas tindakan yang baru saja diputuskan pemain.
                        danaKas = danaKas + dampakDanaB[indexEvent] + penaltiDana; // Fungsi: Menjumlahkan danaKas lama dengan dampak B dan penalti waktu | Kenapa perlu: Memperbarui saldo anggaran daerah setelah keputusan diambil.
                        nilaiAlam = nilaiAlam + dampakAlamB[indexEvent] + penaltiAlam; // Fungsi: Menjumlahkan nilaiAlam lama dengan dampak B dan penalti waktu | Kenapa perlu: Memperbarui kondisi hutan setelah keputusan diambil.
                    } // Fungsi: Menutup percabangan penerapan dampak A atau B | Kenapa perlu: Nilai danaKas dan nilaiAlam kini sudah terbarui.
                } // Fungsi: Menutup percabangan antara waktuHabis dan pilihan A/B | Kenapa perlu: Nilai danaKas dan nilaiAlam siap dibatasi rentangnya dan disimpan ke riwayat.

                // Membatasi Nilai Alam dan Dana agar tetap berada di rentang 0 sampai 100
                if (danaKas < 0) { // Fungsi: Mengecek apakah danaKas turun di bawah 0 | Kenapa perlu: Mencegah tampilan angka minus pada indikator anggaran.
                    danaKas = 0; // Fungsi: Mengunci nilai danaKas menjadi 0 | Kenapa perlu: Batas minimal anggaran daerah adalah 0.
                } // Fungsi: Menutup pengecekan batas bawah danaKas | Kenapa perlu: Mengakhiri koreksi nilai negatif.
                if (danaKas > 100) { // Fungsi: Mengecek apakah danaKas melebihi 100 | Kenapa perlu: Mencegah bar visual [##########] meluber melebihi 100%.
                    danaKas = 100; // Fungsi: Mengunci nilai danaKas maksimal di 100 | Kenapa perlu: Batas maksimal anggaran daerah adalah 100.
                } // Fungsi: Menutup pengecekan batas atas danaKas | Kenapa perlu: Mengakhiri koreksi nilai berlebih.
                if (nilaiAlam < 0) { // Fungsi: Mengecek apakah nilaiAlam turun di bawah 0 | Kenapa perlu: Mencegah angka persentase minus pada indikator alam.
                    nilaiAlam = 0; // Fungsi: Mengunci nilaiAlam menjadi 0 | Kenapa perlu: Batas minimal kelestarian alam adalah 0%.
                } // Fungsi: Menutup pengecekan batas bawah nilaiAlam | Kenapa perlu: Mengakhiri koreksi nilai negatif.
                if (nilaiAlam > 100) { // Fungsi: Mengecek apakah nilaiAlam melebihi 100 | Kenapa perlu: Mencegah persentase ekosistem melebihi 100%.
                    nilaiAlam = 100; // Fungsi: Mengunci nilaiAlam maksimal di 100 | Kenapa perlu: Batas maksimal kelestarian alam adalah 100%.
                } // Fungsi: Menutup pengecekan batas atas nilaiAlam | Kenapa perlu: Mengakhiri koreksi nilai berlebih.

                // Menyimpan Histori Tahun Ini ke Array 1 Dimensi
                int indeksTahun = tahunBerjalan - 1; // Fungsi: Menghitung indeks array (Tahun 1 -> indeks 0, dst.) | Kenapa perlu: Karena indeks array di Java selalu dimulai dari 0, bukan 1.
                riwayatAlam[indeksTahun] = nilaiAlam; // Fungsi: Menyimpan nilaiAlam tahun ini ke array riwayatAlam | Kenapa perlu: Merekam perkembangan alam untuk rekap akhir permainan.
                riwayatDana[indeksTahun] = danaKas; // Fungsi: Menyimpan danaKas tahun ini ke array riwayatDana | Kenapa perlu: Merekam perkembangan dana untuk rekap akhir permainan.

                // Mengecek Kondisi Menang atau Kalah (Game Over / Victory)
                boolean menang = false; // Fungsi: Penanda status apakah pemain tamat dengan kemenangan | Kenapa perlu: Membedakan laporan akhir antara menang (Victory) dan kalah (Game Over).
                String pesanAkhir = ""; // Fungsi: Menyimpan teks cerita penutup permainan | Kenapa perlu: Menampilkan alasan spesifik mengapa permainan berakhir.

                if (nilaiAlam <= 0) { // Fungsi: Mengecek apakah ekosistem hutan sudah habis (0%) | Kenapa perlu: Kondisi kekalahan pertama: bencana ekologi.
                    gameSelesai = true; // Fungsi: Mengubah status permainan menjadi selesai | Kenapa perlu: Menghentikan perulangan while utama.
                    pesanAkhir = "GAME OVER: EKOSISTEM HUTAN HANCUR!\nEksploitasi berlebihan memusnahkan hutan pada Level " + levelSaatIni + "."; // Fungsi: Mengisi pesan kekalahan akibat alam hancur | Kenapa perlu: Memberi tahu pemain penyebab kekalahannya.
                } else if (danaKas <= 0) { // Fungsi: Mengecek apakah anggaran daerah sudah habis (0 Koin) | Kenapa perlu: Kondisi kekalahan kedua: kebangkrutan ekonomi.
                    gameSelesai = true; // Fungsi: Mengubah status permainan menjadi selesai | Kenapa perlu: Menghentikan perulangan while utama.
                    pesanAkhir = "GAME OVER: KEBANGKRUTAN DAERAH!\nKas daerah habis total pada Level " + levelSaatIni + " sehingga penjagaan hutan berhenti."; // Fungsi: Mengisi pesan kekalahan akibat bangkrut | Kenapa perlu: Memberi tahu pemain penyebab kekalahannya.
                } else if (tahunBerjalan >= maxTahun) { // Fungsi: Mengecek apakah pemain berhasil bertahan sampai tahun ke-12 | Kenapa perlu: Kondisi kemenangan jika alam dan dana masih di atas 0 hingga tahun terakhir.
                    gameSelesai = true; // Fungsi: Mengubah status permainan menjadi selesai | Kenapa perlu: Menghentikan perulangan while utama karena misi selesai.
                    menang = true; // Fungsi: Menandai bahwa pemain berhasil memenangkan permainan | Kenapa perlu: Untuk mencetak status "BERHASIL" pada laporan akhir.
                    pesanAkhir = "VICTORY: PENYELAMAT BIOSFER SDG 15!\nSelamat " + namaManajer + "! Anda menaklukkan semua 4 Level selama 12 tahun."; // Fungsi: Mengisi pesan ucapan selamat menang | Kenapa perlu: Memberi apresiasi atas keberhasilan pemain menjaga keseimbangan.
                } // Fungsi: Menutup pengecekan kondisi akhir permainan | Kenapa perlu: Menentukan apakah game lanjut ke tahun berikutnya atau berhenti sekarang.

                // Jika Game Selesai (Menang atau Kalah), Tampilkan Laporan Akhir
                if (gameSelesai) { // Fungsi: Mengecek apakah gameSelesai sudah bernilai true | Kenapa perlu: Menampilkan evaluasi kinerja dan statistik tahunan sebelum program ditutup.
                    double totalSkor = 0.0; // Fungsi: Menyiapkan penampung jumlah skor seluruh tahun bertipe double | Kenapa perlu: Untuk menghitung rata-rata indeks keberlanjutan di akhir.
                    for (int i = 0; i < tahunBerjalan; i++) { // Fungsi: Mengulang sebanyak tahun yang berhasil dilalui pemain | Kenapa perlu: Menjumlahkan skor dari tahun pertama hingga tahun terakhir bermain.
                        double skorTahunIni = (riwayatAlam[i] * 0.65) + (riwayatDana[i] * 0.35); // Fungsi: Menghitung skor tertimbang tahun ke-i (65% Alam + 35% Dana) | Kenapa perlu: Memberi bobot lebih besar pada kelestarian alam sesuai tema SDG 15.
                        totalSkor = totalSkor + skorTahunIni; // Fungsi: Menambahkan skor tahun ini ke totalSkor | Kenapa perlu: Mengakumulasi seluruh poin untuk dirata-ratakan.
                    } // Fungsi: Menutup perulangan perhitungan skor | Kenapa perlu: Total skor seluruh tahun sudah terkumpul.

                    double skorAkhir = Math.round((totalSkor / maxTahun) * 100.0) / 100.0; // Fungsi: Menghitung rata-rata skor terhadap total 12 tahun dan membulatkannya ke 2 desimal | Kenapa perlu: Agar pemain yang gugur lebih awal tidak mendapat nilai rata-rata tinggi secara semu.
                    String predikat = ""; // Fungsi: Menyiapkan variabel teks predikat nilai (Grade A-D) | Kenapa perlu: Memberi gelar evaluasi berdasarkan status akhir dan skorAkhir pemain.

                    if (!menang) { // Fungsi: Mengecek jika pemain mengalami kekalahan (Game Over / Status Akhir GAGAL) | Kenapa perlu: Memastikan pemain yang gagal tidak mungkin mendapat Grade A, B, atau C yang bertentangan dengan Status Akhir GAGAL.
                        predikat = "GRADE D (Darurat Ekologi & Finansial)"; // Fungsi: Menetapkan predikat Grade D otomatis saat Game Over | Kenapa perlu: Menyelaraskan predikat kegagalan dengan Status Akhir GAGAL.
                    } else if (skorAkhir >= 80) { // Fungsi: Mengecek jika pemain menang dan skorAkhir minimal 80 | Kenapa perlu: Menentukan kategori nilai tertinggi (Grade A).
                        predikat = "GRADE A (Pelopor Konservasi SDG 15)"; // Fungsi: Mengisi predikat Grade A | Kenapa perlu: Penghargaan untuk manajemen yang sangat seimbang dan lestari.
                    } else if (skorAkhir >= 60) { // Fungsi: Mengecek jika pemain menang dan skorAkhir antara 60 sampai 79.99 | Kenapa perlu: Menentukan kategori nilai baik (Grade B).
                        predikat = "GRADE B (Manajer Rimba Seimbang)"; // Fungsi: Mengisi predikat Grade B | Kenapa perlu: Penilaian untuk manajemen yang cukup stabil.
                    } else { // Fungsi: Cabang jika pemain menang (bertahan 12 tahun) dengan skorAkhir di bawah 60 | Kenapa perlu: Menyelaraskan Status Akhir BERHASIL agar tidak mendapat Grade D (gagal).
                        predikat = "GRADE C (Eksploitasi Berisiko Tinggi)"; // Fungsi: Mengisi predikat Grade C | Kenapa perlu: Menunjukkan pemain berhasil menamatkan 12 tahun meski kondisi ekologi/finansial berisiko tinggi.
                    } // Fungsi: Menutup penentuan predikat grade | Kenapa perlu: Variabel predikat kini selalu konsisten dengan Status Akhir.

                    int indeksFakta = (int) (Math.random() * faktaSDG15.length); // Fungsi: Memilih satu nomor indeks acak dari array faktaSDG15 | Kenapa perlu: Agar fakta edukasi yang muncul di akhir bervariasi.
                    String faktaAcak = faktaSDG15[indeksFakta]; // Fungsi: Mengambil teks fakta SDG 15 sesuai indeks acak | Kenapa perlu: Menyimpan kalimat fakta yang akan ditampilkan ke layar.

                    System.out.println("\n==================================================================="); // Fungsi: Mencetak garis pembatas laporan akhir | Kenapa perlu: Memisahkan permainan utama dengan layar hasil akhir.
                    System.out.println(pesanAkhir); // Fungsi: Mencetak status Victory atau Game Over beserta alasannya | Kenapa perlu: Memberi tahu hasil akhir permainan kepada pemain.
                    System.out.println("==================================================================="); // Fungsi: Mencetak garis bawah judul laporan | Kenapa perlu: Merapikan struktur tampilan rapor akhir.
                    System.out.println("LAPORAN KINERJA MANAJER : " + namaManajer.toUpperCase()); // Fungsi: Mencetak nama manajer dalam huruf kapital | Kenapa perlu: Menampilkan identitas pemimpin pada rapor kinerja.
                    System.out.println("Level Tertinggi         : Level " + levelSaatIni + " (" + namaWilayahLevel[levelSaatIni - 1] + ")"); // Fungsi: Mencetak level tertinggi dan wilayah yang dicapai | Kenapa perlu: Menunjukkan sejauh mana pemain melangkah.
                    System.out.println("Lama Menjabat           : " + tahunBerjalan + " dari " + maxTahun + " Tahun"); // Fungsi: Mencetak jumlah tahun yang berhasil dilalui | Kenapa perlu: Menunjukkan durasi kepemimpinan pemain.
                    System.out.println("Indeks Keberlanjutan    : " + skorAkhir + " / 100.0"); // Fungsi: Mencetak skor akhir rata-rata tertimbang | Kenapa perlu: Memberikan angka evaluasi kinerja secara objektif.
                    System.out.println("Predikat Akhir          : " + predikat); // Fungsi: Mencetak gelar Grade A/B/C/D | Kenapa perlu: Merangkum kualitas kepemimpinan pemain dalam satu predikat.
                    System.out.println("Status Akhir            : " + (menang ? "BERHASIL" : "GAGAL")); // Fungsi: Mencetak kata BERHASIL jika menang atau GAGAL jika kalah | Kenapa perlu: Memperjelas status kelulusan simulasi.

                    System.out.println("\n--- Rekap Statistik Tahunan ---"); // Fungsi: Mencetak subjudul daftar riwayat tahunan | Kenapa perlu: Mengawali rincian data dari array riwayatAlam dan riwayatDana.
                    for (int i = 0; i < tahunBerjalan; i++) { // Fungsi: Mengulang dari tahun ke-1 sampai tahun terakhir bermain | Kenapa perlu: Membaca dan mencetak seluruh isi array riwayatAlam dan riwayatDana.
                        System.out.println("Tahun ke-" + (i + 1) + " -> Alam: " + riwayatAlam[i] + "% | Dana: " + riwayatDana[i] + " Koin"); // Fungsi: Mencetak catatan nilai Alam dan Dana pada tahun ke-(i+1) | Kenapa perlu: Memperlihatkan grafik perjalanan skor pemain tiap tahunnya.
                    } // Fungsi: Menutup perulangan cetak rekap tahunan | Kenapa perlu: Semua data histori tahunan sudah ditampilkan.

                    System.out.println("\n-------------------------------------------------------------------"); // Fungsi: Mencetak garis pemisah sebelum fakta edukasi | Kenapa perlu: Memisahkan statistik angka dengan pesan refleksi SDG 15.
                    System.out.println(faktaAcak); // Fungsi: Mencetak satu fakta edukasi SDG 15 | Kenapa perlu: Memberikan wawasan nyata tentang pentingnya menjaga ekosistem darat.
                    System.out.println("==================================================================="); // Fungsi: Mencetak garis penutup paling bawah | Kenapa perlu: Menandai akhir dari seluruh tampilan program.

                } else { // Fungsi: Cabang jika gameSelesai masih false (permainan berlanjut) | Kenapa perlu: Mempersiapkan tahun, kasus, level, dan timer untuk ronde berikutnya.
                    int levelLama = levelSaatIni; // Fungsi: Menyimpan level saat ini sebelum tahun bertambah | Kenapa perlu: Sebagai pembanding untuk mendeteksi apakah pemain baru saja naik level.
                    tahunBerjalan++; // Fungsi: Menambah tahunBerjalan sebanyak 1 | Kenapa perlu: Memajukan permainan ke tahun berikutnya.
                    indexEvent++; // Fungsi: Memajukan indeks kasus ke soal berikutnya | Kenapa perlu: Agar tahun depan menampilkan kasus yang berbeda.

                    if (indexEvent >= judulEvent.length) { // Fungsi: Mengecek apakah indeks kasus sudah mencapai batas akhir array | Kenapa perlu: Mencegah error ArrayIndexOutOfBoundsException jika kasus habis.
                        indexEvent = 0; // Fungsi: Mengembalikan indeks kasus ke posisi 0 | Kenapa perlu: Mengulang daftar kasus dari awal dengan aman.
                    } // Fungsi: Menutup pengecekan batas indexEvent | Kenapa perlu: Memastikan indexEvent selalu valid.

                    // Menghitung kenaikan level setiap 3 tahun (Tahun 1-3: Lv1, 4-6: Lv2, 7-9: Lv3, 10-12: Lv4)
                    levelSaatIni = ((tahunBerjalan - 1) / 3) + 1; // Fungsi: Rumus pembagian bulat untuk menentukan level berdasarkan tahun | Kenapa perlu: Otomatis menaikkan level tiap kelipatan 3 tahun tanpa banyak if.
                    if (levelSaatIni > 4) { // Fungsi: Mengecek jika hasil rumus melebihi angka 4 | Kenapa perlu: Menjaga agar level maksimal tetap berhenti di Level 4.
                        levelSaatIni = 4; // Fungsi: Mengunci levelSaatIni di angka 4 | Kenapa perlu: Karena array namaWilayahLevel hanya memiliki 4 level (indeks 0-3).
                    } // Fungsi: Menutup pengecekan batas atas levelSaatIni | Kenapa perlu: Memastikan levelSaatIni selalu berada di rentang 1-4.

                    // Mengatur batas detik timer: makin tinggi level, makin sedikit waktunya
                    if (levelSaatIni == 1) { // Fungsi: Mengecek jika pemain berada di Level 1 | Kenapa perlu: Menentukan durasi timer paling longgar untuk pemula.
                        batasDetikLevel = 15; // Fungsi: Mengatur waktu berpikir Level 1 menjadi 15 detik | Kenapa perlu: Memberi waktu adaptasi di 3 tahun pertama.
                    } else if (levelSaatIni == 2) { // Fungsi: Mengecek jika pemain berada di Level 2 | Kenapa perlu: Menentukan durasi timer menengah.
                        batasDetikLevel = 12; // Fungsi: Mengatur waktu berpikir Level 2 menjadi 12 detik | Kenapa perlu: Meningkatkan tekanan waktu saat wilayah meluas ke provinsi.
                    } else if (levelSaatIni == 3) { // Fungsi: Mengecek jika pemain berada di Level 3 | Kenapa perlu: Menentukan durasi timer tingkat lanjut.
                        batasDetikLevel = 10; // Fungsi: Mengatur waktu berpikir Level 3 menjadi 10 detik | Kenapa perlu: Menuntut keputusan lebih cepat pada tingkat nasional.
                    } else { // Fungsi: Cabang jika pemain berada di Level 4 | Kenapa perlu: Menentukan durasi timer tersulit di level puncak.
                        batasDetikLevel = 8; // Fungsi: Mengatur waktu berpikir Level 4 menjadi 8 detik | Kenapa perlu: Memberikan tantangan maksimal di 3 tahun terakhir.
                    } // Fungsi: Menutup percabangan pengaturan timer level | Kenapa perlu: Variabel batasDetikLevel kini sudah sesuai dengan level baru.

                    if (levelSaatIni > levelLama) { // Fungsi: Mengecek apakah levelSaatIni lebih besar dari levelLama | Kenapa perlu: Menampilkan pengumuman khusus tepat saat pemain naik level.
                        System.out.println("\n*******************************************************************"); // Fungsi: Mencetak garis bintang pembuka pengumuman naik level | Kenapa perlu: Menarik perhatian pemain bahwa tingkat kesulitan baru saja naik.
                        System.out.println("  NAIK LEVEL! Anda sekarang berada di LEVEL " + levelSaatIni + ": " + namaWilayahLevel[levelSaatIni - 1].toUpperCase()); // Fungsi: Mencetak ucapan selamat naik level dan wilayah barunya | Kenapa perlu: Memberi rasa progres pencapaian kepada pemain.
                        System.out.println("  Tantangan Baru: Batas waktu berpikir menyempit menjadi " + batasDetikLevel + " detik!"); // Fungsi: Memberi tahu batas detik baru yang lebih singkat | Kenapa perlu: Memperingatkan pemain agar berpikir lebih cepat mulai tahun ini.
                        System.out.println("*******************************************************************"); // Fungsi: Mencetak garis bintang penutup pengumuman | Kenapa perlu: Merapikan kotak notifikasi naik level.
                    } // Fungsi: Menutup pengecekan notifikasi naik level | Kenapa perlu: Pengumuman hanya muncul sekali saat transisi level terjadi.
                } // Fungsi: Menutup blok else kelanjutan permainan | Kenapa perlu: Mengakhiri pemrosesan pilihan A atau B.

            } else if (pilihan.equals("SDG15")) { // Fungsi: Mengecek apakah pemain mengetikkan kode rahasia "SDG15" saat memilih keputusan | Kenapa perlu: Mengaktifkan easter egg tersembunyi bertema PBB SDG 15 di versi CLI.
                if (!easterEggDipakai) { // Fungsi: Mengecek apakah easter egg belum pernah dipakai di sesi ini | Kenapa perlu: Agar bonus rahasia hanya bisa dipanggil sekali per permainan dan tetap adil.
                    easterEggDipakai = true; // Fungsi: Menandai bahwa kode rahasia SDG15 sudah digunakan | Kenapa perlu: Mencegah penyalahgunaan kode rahasia berulang kali.
                    nilaiAlam = nilaiAlam + 15; // Fungsi: Menambahkan 15 poin ke kelestarian alam | Kenapa perlu: Memberikan efek reboisasi rahasia dari easter egg.
                    danaKas = danaKas + 10; // Fungsi: Menambahkan 10 Koin ke anggaran daerah | Kenapa perlu: Memberikan dana hibah lingkungan rahasia dari easter egg.
                    if (nilaiAlam > 100) { // Fungsi: Mengecek jika nilaiAlam melebihi batas maksimal 100 | Kenapa perlu: Menjaga nilaiAlam tetap berada di rentang 0-100%.
                        nilaiAlam = 100; // Fungsi: Mengunci nilaiAlam maksimal di 100 | Kenapa perlu: Mencegah bar visual melebihi 100%.
                    } // Fungsi: Menutup pengecekan batas atas nilaiAlam | Kenapa perlu: Nilai Alam dipastikan valid.
                    if (danaKas > 100) { // Fungsi: Mengecek jika danaKas melebihi batas maksimal 100 | Kenapa perlu: Menjaga danaKas tetap berada di rentang 0-100 Koin.
                        danaKas = 100; // Fungsi: Mengunci danaKas maksimal di 100 | Kenapa perlu: Mencegah bar visual dana melebihi batas maksimal.
                    } // Fungsi: Menutup pengecekan batas atas danaKas | Kenapa perlu: Nilai Dana dipastikan valid.
                    System.out.println("\n==================================================================="); // Fungsi: Mencetak garis pembuka kotak easter egg | Kenapa perlu: Membuat tampilan pesan rahasia terlihat menonjol.
                    System.out.println("  [EASTER EGG TERBUKA] GERAKAN REBOISASI GLOBAL SDG 15!"); // Fungsi: Mencetak judul easter egg | Kenapa perlu: Memberi tahu pemain bahwa kode rahasia berhasil ditemukan.
                    System.out.println("          /\\"); // Fungsi: Mencetak pucuk gambar pohon ASCII | Kenapa perlu: Memberi hiasan visual bertema hutan khas CLI.
                    System.out.println("         /  \\"); // Fungsi: Mencetak cabang atas pohon ASCII | Kenapa perlu: Melanjutkan ilustrasi pohon.
                    System.out.println("        / /\\ \\"); // Fungsi: Mencetak dedaunan tengah pohon ASCII | Kenapa perlu: Memperjelas bentuk pohon rimba.
                    System.out.println("       /______\\"); // Fungsi: Mencetak dasar tajuk pohon ASCII | Kenapa perlu: Melengkapi bagian daun pohon.
                    System.out.println("          ||"); // Fungsi: Mencetak batang pohon ASCII | Kenapa perlu: Menyempurnakan gambar pohon.
                    System.out.println("  Relawan sedunia turun menanam! (Alam +15% & Dana Hibah +10 Koin)"); // Fungsi: Mencetak efek bonus dari easter egg | Kenapa perlu: Menjelaskan tambahan skor yang didapat pemain.
                    System.out.println("  Silakan lanjutkan mengambil keputusan untuk tahun ke-" + tahunBerjalan + "."); // Fungsi: Mengingatkan pemain untuk tetap memilih A/B/K | Kenapa perlu: Karena easter egg ini bersifat bonus tanpa melewati kasus tahun berjalan.
                    System.out.println("==================================================================="); // Fungsi: Mencetak garis penutup kotak easter egg | Kenapa perlu: Merapikan tampilan sebelum kembali ke kasus.
                } else { // Fungsi: Cabang jika pemain mencoba mengetikkan "SDG15" lebih dari sekali | Kenapa perlu: Memberi respons unik tanpa memberi bonus lagi.
                    System.out.println("\n[EASTER EGG] Kekuatan rahasia SDG 15 hanya bisa dipanggil sekali per kampanye!"); // Fungsi: Mencetak pesan pengingat bahwa easter egg sudah dipakai | Kenapa perlu: Menjaga keseimbangan permainan sambil tetap memberi umpan balik lucu.
                } // Fungsi: Menutup pengecekan pemakaian ulang easter egg | Kenapa perlu: Mengakhiri penanganan kode rahasia SDG15.

            } else if (pilihan.equals("K")) { // Fungsi: Mengecek jika pemain mengetik K untuk keluar | Kenapa perlu: Menjalankan prosedur berhenti bermain dengan sopan.
                System.out.println("\nPermainan dihentikan. Terima kasih sudah bermain!"); // Fungsi: Mencetak pesan perpisahan | Kenapa perlu: Memberi konfirmasi bahwa program berhenti atas permintaan pemain.
                keluarManual = true; // Fungsi: Menandai pemain memilih keluar secara manual | Kenapa perlu: Agar program langsung tutup tanpa menanyakan "bermain lagi?".
                gameSelesai = true; // Fungsi: Mengubah gameSelesai menjadi true | Kenapa perlu: Menghentikan perulangan while utama agar program selesai.

            } else { // Fungsi: Cabang jika pemain mengetik huruf/angka selain A, B, atau K | Kenapa perlu: Menangani kesalahan input tanpa membuat program error atau tahun melompat.
                System.out.println("\n[!] Input tidak dikenali. Silakan ketik A, B, atau K."); // Fungsi: Mencetak pesan peringatan salah ketik | Kenapa perlu: Meminta pemain mengulang input di tahun yang sama.
            } // Fungsi: Menutup percabangan utama pengecekan input pemain | Kenapa perlu: Mengakhiri satu siklus putaran loop while.
        } // Fungsi: Menutup perulangan utama while permainan | Kenapa perlu: Program akan keluar dari loop ini begitu gameSelesai bernilai true.

            // Menanyakan apakah pemain ingin bermain lagi jika game selesai secara alami (Menang / Game Over)
            if (keluarManual || akhirStream) { // Fungsi: Mengecek apakah permainan berakhir karena tombol K atau EOF | Kenapa perlu: Langsung menghentikan program tanpa pertanyaan ulang jika pemain memang ingin keluar.
                mainLagi = false; // Fungsi: Mengubah mainLagi menjadi false | Kenapa perlu: Menghentikan perulangan replay loop.
            } else { // Fungsi: Cabang jika permainan selesai karena Victory atau Game Over | Kenapa perlu: Menanyakan konfirmasi kepada pemain apakah ingin mengulang permainan dari awal.
                boolean jawabanValid = false; // Fungsi: Penanda apakah jawaban Y/N dari pemain sudah valid | Kenapa perlu: Mengulang pertanyaan jika pemain salah mengetik huruf selain Y atau N.
                while (!jawabanValid) { // Fungsi: Mengulang prompt konfirmasi bermain lagi sampai input valid | Kenapa perlu: Memastikan keputusan pemain jelas sebelum lanjut atau keluar.
                    System.out.print("\nApakah Anda ingin bermain lagi? (Y/N): "); // Fungsi: Menampilkan pertanyaan konfirmasi bermain lagi di CLI | Kenapa perlu: Memberi pilihan langsung kepada pemain setelah laporan akhir tampil.
                    String jawabanUlang = ""; // Fungsi: Menyiapkan variabel penampung jawaban Y/N | Kenapa perlu: Menyimpan teks pilihan yang diketik pemain.
                    try { // Fungsi: Memulai blok penanganan error saat membaca jawaban | Kenapa perlu: Method readLine() mewajibkan penanganan IOException.
                        String barisUlang = inputReader.readLine(); // Fungsi: Membaca satu baris jawaban pemain | Kenapa perlu: Menangkap apakah pemain memilih Y atau N.
                        if (barisUlang == null) { // Fungsi: Mengecek jika aliran input berakhir (EOF) | Kenapa perlu: Keluar dengan aman jika input stream ditutup.
                            mainLagi = false; // Fungsi: Menghentikan perulangan bermain lagi | Kenapa perlu: Program siap ditutup.
                            break; // Fungsi: Keluar dari loop validasi jawaban | Kenapa perlu: Menghindari loop tanpa akhir saat EOF.
                        } // Fungsi: Menutup pengecekan EOF | Kenapa perlu: Baris jawaban aman diproses.
                        jawabanUlang = barisUlang.trim().toUpperCase(); // Fungsi: Menghapus spasi dan mengubah jawaban menjadi huruf kapital | Kenapa perlu: Agar huruf kecil 'y' atau 'n' tetap diterima.
                    } catch (Exception e) { // Fungsi: Menangkap kemungkinan error pembacaan input | Kenapa perlu: Menjaga program tetap aman jika terjadi kesalahan I/O.
                        jawabanUlang = "N"; // Fungsi: Menganggap jawaban N jika pembacaan gagal | Kenapa perlu: Mencegah infinite loop akibat error I/O.
                    } // Fungsi: Menutup blok try-catch pembacaan jawaban | Kenapa perlu: Jawaban siap diperiksa.

                    if (jawabanUlang.equals("Y") || jawabanUlang.equals("YA")) { // Fungsi: Mengecek jika pemain memilih Y atau YA | Kenapa perlu: Memulai ulang permainan dari Tahun ke-1 (Level 1).
                        jawabanValid = true; // Fungsi: Menandai jawaban sudah valid | Kenapa perlu: Keluar dari loop konfirmasi.
                        mainLagi = true; // Fungsi: Menjaga mainLagi tetap true | Kenapa perlu: Mengulang outer while loop untuk sesi permainan baru.
                        System.out.println("\nMemulai permainan baru untuk Manajer " + namaManajer + "..."); // Fungsi: Mencetak pesan konfirmasi memulai sesi baru | Kenapa perlu: Memberi tahu pemain bahwa permainan baru segera dimulai.
                    } else if (jawabanUlang.equals("N") || jawabanUlang.equals("NO") || jawabanUlang.equals("T") || jawabanUlang.equals("TIDAK")) { // Fungsi: Mengecek jika pemain memilih tidak bermain lagi | Kenapa perlu: Mengakhiri program dengan sopan.
                        jawabanValid = true; // Fungsi: Menandai jawaban sudah valid | Kenapa perlu: Keluar dari loop konfirmasi.
                        mainLagi = false; // Fungsi: Mengubah mainLagi menjadi false | Kenapa perlu: Menghentikan outer while loop agar program selesai.
                        System.out.println("\nTerima kasih telah bermain Krisis Rimba! Sampai jumpa."); // Fungsi: Mencetak pesan penutup | Kenapa perlu: Memberi salam perpisahan sebelum program berhenti.
                    } else { // Fungsi: Cabang jika pemain mengetik selain Y/YA atau N/NO/T/TIDAK | Kenapa perlu: Meminta pemain mengulang input yang benar.
                        System.out.println("[!] Input tidak dikenali. Ketik Y untuk bermain lagi atau N untuk keluar."); // Fungsi: Mencetak pesan kesalahan input konfirmasi | Kenapa perlu: Memandu pemain mengetikkan opsi yang valid.
                    } // Fungsi: Menutup percabangan pengecekan jawaban Y/N | Kenapa perlu: Mengakhiri satu siklus validasi jawaban.
                } // Fungsi: Menutup perulangan validasi jawaban bermain lagi | Kenapa perlu: Keputusan bermain lagi sudah diperoleh.
            } // Fungsi: Menutup percabangan akhir sesi permainan | Kenapa perlu: Menentukan apakah program lanjut ke sesi baru atau berhenti.
        } // Fungsi: Menutup perulangan bermain lagi (mainLagi) | Kenapa perlu: Program akan menutup inputReader dan selesai jika mainLagi bernilai false.

        try { // Fungsi: Memulai blok penanganan error saat menutup inputReader | Kenapa perlu: Method close() pada BufferedReader dapat melempar IOException.
            inputReader.close(); // Fungsi: Menutup alat pembaca input BufferedReader | Kenapa perlu: Membebaskan sumber daya sistem setelah program selesai digunakan.
        } catch (Exception e) { // Fungsi: Menangkap error jika gagal menutup stream input | Kenapa perlu: Menjaga program tetap berakhir dengan bersih.
            // Tidak ada tindakan lanjutan karena program sudah selesai.
        } // Fungsi: Menutup blok try-catch penutupan inputReader | Kenapa perlu: Mengakhiri instruksi pembersihan sumber daya.
    } // Fungsi: Menutup method main | Kenapa perlu: Menandai berakhirnya seluruh instruksi program utama.
} // Fungsi: Menutup class KrisisRimba | Kenapa perlu: Menandai akhir file kode sumber Java.