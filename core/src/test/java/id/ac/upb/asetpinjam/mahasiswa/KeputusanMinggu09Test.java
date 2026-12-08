package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tes keputusan saya di minggu 9: kuota dan penempatan jadwal. */
class KeputusanMinggu09Test {

    private JadwalPeminjaman jadwal;
    private int kuota;

    @BeforeEach
    void siapkan() {
        kuota = Varian.aktif().kuotaLaptop;
        jadwal = new JadwalPeminjaman(kuota);
    }

    @Test
    void pengajuanBerstatusDiajukanTidakDihitungDalamKuota() {
        var p = TestSupport.peminjam("P1");
        for (int i = 0; i < kuota; i++) {
            jadwal.tambah(pinjam("a" + i, p, TestSupport.laptop("L-" + i), 9, 11));
        }
        Peminjaman baru = pinjam("baru", p, TestSupport.laptop("L-baru"), 9, 11);
        assertThatCode(() -> jadwal.ajukan(baru)).doesNotThrowAnyException();
    }

    @Test
    void peminjamanDitolakTidakMenempatiJadwal() {
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        jadwal.tambah(lama);
        lama.ubahStatus(StatusPeminjaman.DITOLAK);
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void peminjamanDibatalkanTidakMenempatiJadwal() {
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        jadwal.tambah(lama);
        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        lama.ubahStatus(StatusPeminjaman.DIBATALKAN);
        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }
}