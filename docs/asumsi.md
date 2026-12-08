# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

Minggu 2: nama atau kode yang hanya berisi spasi dianggap kosong (isBlank). Setter status dan kondisi melempar IllegalArgumentException untuk nilai null.

   Minggu 5: DendaProgresif = denda flat ditambah (hari - 7) x denda satu hari untuk hari ke-8 dan seterusnya (tarif berlipat dua setelah 7 hari). Hari negatif ditolak lewat aset.hitungDenda.

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: tidak bentrok. Rentang waktu dianggap setengah terbuka: waktu selesai tidak dihitung sebagai bagian dari peminjaman.
- Alasan: aset bisa dipakai bergantian tepat saat peminjam sebelumnya selesai, jadi tidak perlu jeda yang membuang jam pakai.
- Dampak ke kode: JadwalPeminjaman.bentrok memakai isBefore (ketat), bukan isAfter yang dinegasikan.
- Tes yang membuktikan: BatasBentrokTest.selesaiSamaDenganMulaiTidakBentrok

## A-07: kuota dan penempatan jadwal
- Pertanyaan: Apakah DIAJUKAN dihitung dalam kuota? Apakah DITOLAK atau DIBATALKAN masih menempati jadwal?
- Keputusan: DIAJUKAN tidak dihitung dalam kuota (hanya DISETUJUI dan DIPINJAM). DITOLAK dan DIBATALKAN tidak menempati jadwal.
- Alasan: pengajuan belum tentu disetujui, jadi belum memegang laptop. Pengajuan yang ditolak atau dibatalkan tidak akan memakai aset, jadi slot waktunya harus bisa dipakai peminjam lain.
- Dampak ke kode: JadwalPeminjaman.ajukan menghitung kuota hanya dari status DISETUJUI dan DIPINJAM. JadwalPeminjaman.bentrok melewati peminjaman berstatus DITOLAK atau DIBATALKAN.
- Tes yang membuktikan: KeputusanMinggu09Test (pengajuanBerstatusDiajukanTidakDihitungDalamKuota, peminjamanDitolakTidakMenempatiJadwal, peminjamanDibatalkanTidakMenempatiJadwal)