# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
Saya mengisi empat method di JadwalPeminjaman: bentrok (hanya untuk aset dengan kode yang sama, memeriksa tumpang tindih rentang waktu), semuaUrutMulai (salinan daftar diurutkan dengan Comparator menurut waktu mulai), perAset (peminjaman dikelompokkan ke Map menurut kode aset), dan hapus (removeIf berdasarkan id). Saya juga menulis BatasBentrokTest untuk keputusan batas waktu. Tes Minggu07JadwalTest dan BatasBentrokTest lulus (9 tes, 0 gagal).

## Keputusan desain
- Batas waktu: peminjaman yang selesai tepat saat yang lain mulai tidak dianggap bentrok. Alasannya dan tesnya tercatat di docs/asumsi.md (A-01).
- Struktur data: daftar utama tetap satu List karena datanya sedikit dan sering ditelusuri berurutan. Map hanya dibuat sebagai hasil di perAset, tidak disimpan di dalam jadwal, supaya tidak ada dua struktur yang harus dijaga tetap sama setelah tambah() dan hapus().
- semuaUrutMulai mengurutkan salinan, bukan daftar aslinya, supaya urutan data di dalam jadwal tidak berubah tiap method dipanggil.

## Kendala
file docs/uml/sequence-pengajuan.mmd sempat tidak sengaja terkosongkan. Lalu mengembalikannya dengan git restore sehingga isinya kembali seperti commit terakhir.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: semuaUrutMulai, perAset, hapus, bentrok, dan kerangka BatasBentrokTest
- Prompt utama: "lanjut ke minggu 7"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: AI menawarkan dua pilihan perilaku batas waktu, saya    memilih tidak bentrok. Tes BatasBentrokTest saya jalankan sendiri untuk memastikan keputusan itu benar-benar terpenuhi.
- Satu hal yang saya pahami lebih baik sekarang: Dua rentang waktu bertumpang tindih kalau yang baru mulai sebelum yang lama selesai dan yang lama mulai sebelum yang baru selesai. Karena isBefore bersifat ketat, selesai 11:00 dan mulai 11:00 tidak dihitung bentrok, sehingga peminjaman bisa bersambung langsung.