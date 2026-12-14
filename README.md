# Latihan GUI Java Swing - Kalkulator Mini

Tugas mata kuliah **Pemrograman Berorientasi Objek**.
Aplikasi ini adalah kalkulator mini berbasis Java Swing yang dapat melakukan penjumlahan, pengurangan, perkalian, dan pembagian, serta menampilkan riwayat perhitungan.

**Nama:** [ Mohammad Saqdad Sahid]
**NIM:** [F1D02510121]
**Kelas:** [3D]

## Screenshot

![Tampilan aplikasi](Screenshot/tampilan.png)

> Simpan screenshot aplikasi di folder `Screenshot/` dengan nama `tampilan.png`. Tambahkan screenshot lain (misalnya dialog konfirmasi keluar atau pesan error) jika diperlukan.

## Struktur Repositori

```
.
├── LatihanGUI.java
├── README.md
└── Screenshot/
    └── tampilan.png
```

## Cara Menjalankan

Pastikan JDK sudah terpasang, lalu jalankan:

```
javac LatihanGUI.java
java LatihanGUI
```

## 5 Komponen Utama GUI yang Digunakan

### 1. Top-level Container Class

| Class    | Keterangan                                                                                                                              |
| -------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `JFrame` | Jendela utama aplikasi. Class `LatihanGUI` meng-extend `JFrame`, sehingga menjadi wadah paling atas yang menampung semua komponen lain. |

### 2. Intermediate Container Class

| Class         | Keterangan                                                                                         |
| ------------- | -------------------------------------------------------------------------------------------------- |
| `JPanel`      | Dipakai untuk mengelompokkan komponen: `panelAtas`, `panelInput`, `panelTombol`, dan `panelBawah`. |
| `JScrollPane` | Membungkus `JTextArea` riwayat agar dapat di-scroll.                                               |

### 3. Atomic Component Class

| Class        | Keterangan                                                    |
| ------------ | ------------------------------------------------------------- |
| `JLabel`     | Menampilkan teks "Angka 1", "Angka 2", dan hasil perhitungan. |
| `JTextField` | Kolom input untuk memasukkan dua angka.                       |
| `JButton`    | Tombol operasi `+`, `-`, `x`, `/`, dan `Reset`.               |
| `JTextArea`  | Menampilkan riwayat perhitungan (hanya baca).                 |

### 4. Layout Classes

| Class          | Digunakan pada                                                                |
| -------------- | ----------------------------------------------------------------------------- |
| `BorderLayout` | Layout utama frame (atas, tengah, bawah) dan `panelAtas`.                     |
| `GridLayout`   | `panelInput`, menyusun label dan text field dalam grid 2x2.                   |
| `FlowLayout`   | `panelTombol` dan `panelBawah`, menyusun komponen secara berurutan di tengah. |

### 5. Event Listener

| Class / Interface               | Method yang di-override           | Fungsi                                                  |
| ------------------------------- | --------------------------------- | ------------------------------------------------------- |
| `ActionListener` (interface)    | `actionPerformed()`               | Menangani klik tombol operasi dan reset.                |
| `MouseAdapter` (adapter class)  | `mouseEntered()`, `mouseExited()` | Mengubah warna tombol saat kursor masuk dan keluar.     |
| `WindowAdapter` (adapter class) | `windowClosing()`                 | Menampilkan dialog konfirmasi sebelum aplikasi ditutup. |

## Fitur

- Operasi tambah, kurang, kali, dan bagi
- Validasi input angka dan penanganan pembagian dengan nol
- Riwayat perhitungan
- Efek hover pada tombol
- Konfirmasi saat keluar dari aplikasi
