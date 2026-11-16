# Krisis Rimba

**Project ALP Universitas Ciputra 2026 — IMT (FSD)**  
Simulasi Dilema Ekologi vs Ekonomi bertema **UN SDG 15 (*Life on Land*)**

## Anggota Kelompok
| Nama | NIM |
| :--- | :--- |
| Michell Alaxis Budiman | 1076012610041 |
| Imanuel Brilliant Chandra | 1076012610054 |

---

## Apa itu Krisis Rimba?
**Krisis Rimba** adalah game simulasi strategi berbasis keputusan (*decision-making*) di mana pemain berperan sebagai **Kepala Otorita Hutan**. Tugas utama pemain adalah menjaga keseimbangan antara **kelestarian ekosistem hutan (Alam)** dan **stabilitas anggaran daerah (Dana Kas)** selama **12 tahun (4 Level)** di tengah berbagai dilema pembangunan, eksploitasi sumber daya, dan konservasi alam.

Game ini dirancang untuk mengedukasi pemain mengenai pentingnya keberlanjutan ekosistem daratan (**SDG 15: Life on Land**), bahwa keputusan yang terlalu mengejar keuntungan ekonomi jangka pendek dapat merusak hutan, sementara kebijakan konservasi tanpa perencanaan anggaran dapat menyebabkan kebangkrutan daerah.

---

## Mekanisme Permainan

### 1. Indikator Utama
- **Ekosistem Hutan (Alam)**: dimulai dari **100%** (rentang `0% – 100%`). Jika menyentuh `0%`, ekosistem hutan hancur (**Game Over**).
- **Anggaran Daerah (Dana Kas)**: dimulai dari **50 Koin** (rentang `0 – 100 Koin`). Jika menyentuh `0 Koin`, daerah mengalami kebangkrutan (**Game Over**).

### 2. Sistem Level & Batas Waktu (Timer)
Setiap **3 tahun**, cakupan wilayah yang dikelola semakin luas dan batas waktu berpikir semakin singkat:

| Level | Tahun | Wilayah Pengelolaan | Batas Waktu |
| :---: | :---: | :--- | :---: |
| 1 | 1 – 3 | Hutan Lindung Desa | 15 detik |
| 2 | 4 – 6 | Taman Nasional Provinsi | 12 detik |
| 3 | 7 – 9 | Cagar Biosfer Nasional | 10 detik |
| 4 | 10 – 12 | Paru-Paru Dunia (Global) | 8 detik |

### 3. Skenario Dilema (12 Kasus Acak)
Setiap tahun pemain menghadapi satu kasus dilema (diacak setiap sesi permainan baru), antara lain:
- Tawaran Konsesi Kelapa Sawit
- Pembalakan Liar (*Illegal Logging*)
- Kebakaran Lahan Gambut Kemarau
- Proyek Jalan Tol Lintas Hutan
- Tambang Emas Terbuka di Hulu Sungai
- Program Ekowisata & Adopsi Pohon
- Perburuan Satwa Endemik Langka
- Krisis Anggaran Daerah Tahunan
- Konflik Lahan Masyarakat Adat
- Restorasi Bibit Pohon Endemik
- Pembangunan Smelter Nikel di Pesisir Hutan
- Eksplorasi Tanaman Obat Langka

### 4. Kondisi Menang, Kalah, & Penilaian Akhir
- **VICTORY (`BERHASIL`)**: Berhasil bertahan hingga **Tahun ke-12** dengan Alam `> 0%` dan Dana `> 0 Koin`.
- **GAME OVER (`GAGAL`)**: Nilai Alam menyentuh `0%` (*Ekosistem Hancur*) atau Dana Kas menyentuh `0 Koin` (*Kebangkrutan Daerah*).
- **Indeks Keberlanjutan**: Rata-rata skor tertimbang per tahun (`65% Alam + 35% Dana`) terhadap 12 tahun.
- **Predikat Akhir**:
  - **GRADE A** (`>= 80`, Menang): *Pelopor Konservasi SDG 15*
  - **GRADE B** (`60 – 79.99`, Menang): *Manajer Rimba Seimbang*
  - **GRADE C** (`< 60`, Menang): *Eksploitasi Berisiko Tinggi*
  - **GRADE D** (Game Over / Gagal): *Darurat Ekologi & Finansial*

---

## Dua Mode Permainan

### 1. Versi CLI (`src/KrisisRimbaCLI.java`)
Dibangun dengan konsep pemrograman dasar (prosedural, tipe data primitif, array 1 dimensi, percabangan, dan perulangan):
- Dashboard status berbasis teks lengkap dengan bar visual `[##########]`.
- **Timer hitung mundur *real-time* di terminal**: jika waktu habis (`0 detik`) tanpa input, penalti keterlambatan birokrasi (**Alam `-5` & Dana `-5`**) langsung diterapkan otomatis dan giliran berlanjut.
- Input pilihan `[A]`, `[B]`, atau `[K]` untuk keluar.
- Rekap statistik tahunan, fakta edukasi **SDG 15**, serta konfirmasi **bermain lagi (`Y/N`)** setelah permainan berakhir.

### 2. Versi GUI (`src/KrisisRimbaGUI.java`)
Dibangun menggunakan **Java Swing**, *custom 2D rendering*, dan audio latar/efek suara:
- Visualisasi hutan dinamis (*ForestCanvas*) yang berubah sesuai kondisi alam (pohon lebat, sungai jernih/tercemar, asap, dan tunggul kayu).
- Skala kesulitan progresif tiap level (`1.00x` hingga `1.75x`), beban pemeliharaan tahunan, serta risiko cuaca ekstrem (*El Niño*) mulai Level 3.
- Fitur **Simpan & Muat Progress** ke file `savegame_krisisrimba.txt`.
- Musik latar & efek suara dengan tombol **Mute/Unmute**.

---

## Cara Menjalankan

### Prasyarat
- **Java Development Kit (JDK)** versi 21 atau lebih baru (disarankan **JDK 25+**).

### Menjalankan Versi CLI
```bash
javac -d bin src/KrisisRimbaCLI.java
java -cp bin KrisisRimbaCLI
```

---

## Struktur Direktori
```text
.
├── src/
│   └── KrisisRimbaCLI.java   # File Game nya
├── bin/                      # Hasil kompilasi (.class)
├── lib/                      # Library eksternal (jika ada)
└── README.md                 # Dokumentasi proyek
```
