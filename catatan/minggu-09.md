# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya mengubah konstruktor tiga exception domain supaya pesannya jelas: PeminjamanBentrokException memuat kode aset, KuotaHabisException memuat id peminjam dan angka kuota, dan StatusTidakSahException memuat status asal dan tujuan. Saya mengisi Peminjaman.ubahStatus dengan switch berdasarkan aturan perpindahan status di docs/aturan-bisnis.md, dan JadwalPeminjaman.ajukan yang memeriksa bentrok, lalu kuota laptop, dan baru menambahkan ke daftar. Tes Minggu09ExceptionTest lulus (9 tes, 0 gagal).

## Keputusan desain
- DIAJUKAN tidak dihitung dalam kuota, karena pengajuan belum tentu disetujui. Kuota hanya dihitung dari DISETUJUI dan DIPINJAM, sesuai aturan pasti.
- Peminjaman DITOLAK dan DIBATALKAN tidak menempati jadwal, jadi bentrok() melewatinya. Keputusan dan alasannya tercatat di docs/asumsi.md (A-07), dan dibuktikan oleh KeputusanMinggu09Test.
- Di ubahStatus, pemeriksaan dilakukan sebelum status diubah. Jika perpindahan tidak sah, exception dilempar dan status tidak berubah. Di ajukan, daftar.add dijalankan paling akhir, jadi jadwal tidak berubah kalau pengajuan gagal.

## Kendala
saya membuka file lewat pencarian Peminjaman.java dan yang terbuka adalah JadwalPeminjaman.java di folder jadwal, bukan Peminjaman.java di folder model, sehingga kode ubahStatus tidak masuk ke file yang benar. Saya memeriksa isi file dengan Select-String, menemukan method ubahStatus masih berisi throw, lalu membuka file yang benar dengan perintah code beserta path foldernya dan mengisinya di sana. Setelah itu tes lulus.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: tiga exception, Peminjaman.ubahStatus, JadwalPeminjaman.ajukan, dan KeputusanMinggu09Test
- Prompt utama: "karena minggu 8 diganti dengan ujian sekarang lanjut ke week 9"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya menyetujui usulan AI untuk dua keputusan (DIAJUKAN tidak dihitung dalam kuota, DITOLAK dan DIBATALKAN tidak menempati jadwal) setelah memahami alasannya, dan menulis tesnya sendiri di KeputusanMinggu09Test untuk membuktikannya. Saat tes gagal, saya memeriksa sendiri isi file di disk dan menemukan bahwa saya salah membuka file.
- Satu hal yang saya pahami lebih baik sekarang: di ubahStatus, pemeriksaan harus dijalankan sebelum status diubah. Kalau perpindahan tidak sah, exception dilempar dan status tidak berubah, sehingga objek tetap konsisten. Begitu juga di ajukan, daftar.add ada paling akhir supaya jadwal tidak berubah kalau pengajuan gagal.