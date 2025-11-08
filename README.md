##  **Deskripsi Proyek**
Program ini berisi dua kelas utama:

1. **`NilaiMahasiswa`**  
   Berfungsi untuk menghitung nilai akhir mahasiswa berdasarkan bobot nilai **Tugas (30%)**, **UTS (30%)**, dan **UAS (40%)**.  
   Program juga menentukan apakah mahasiswa **lulus atau tidak** berdasarkan nilai akhir minimal 60.

2. **`App`**  
   Merupakan kelas utama yang menjalankan program.  
   Di sini dibuat dua objek `NilaiMahasiswa` sebagai contoh, lalu ditampilkan hasil nilai akhir dan status kelulusannya.

---

##  **Struktur Folder**
TugasJavaDoc/
├─ src/
│ ├─ App.java
│ └─ NilaiMahasiswa.java
├─ docs/
│ ├─ index.html
│ ├─ App.html
│ └─ NilaiMahasiswa.html
└─ README.md

## 🚀 **Cara Menjalankan Program**
1. Buka folder project di **VS Code** atau terminal.  
2. Jalankan perintah berikut untuk compile dan run program:
   ```bash
   javac src/*.java
   java -cp src App

-- Contoh Output di Terminal --

=== DATA MAHASISWA ===
Nama         : Hilwa
Nilai Akhir  : 82.5
Status       : Lulus

Nama         : Dina
Nilai Akhir  : 61.4
Status       : Lulus



