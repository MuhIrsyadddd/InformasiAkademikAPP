fun main() {
    val tanggalLahir = "08-12-1990"


    print("Masukkan tanggal saat ini (format mm-dd-yyyy): ")
    val tanggalSekarang = readln()

    println("\nTanggal Lahir: $tanggalLahir")
    println("Tanggal Sekarang: $tanggalSekarang\n")

    hitungUmur(tanggalLahir, tanggalSekarang)
}

fun hitungUmur(tglLahir: String, tglSkrg: String) {

    val bLahir = (tglLahir[0] - '0') * 10 + (tglLahir[1] - '0')
    val bSkrg = (tglSkrg[0] - '0') * 10 + (tglSkrg[1] - '0')

    // DD (Hari) - index 3 dan 4
    val hLahir = (tglLahir[3] - '0') * 10 + (tglLahir[4] - '0')
    val hSkrg = (tglSkrg[3] - '0') * 10 + (tglSkrg[4] - '0')

    // YYYY (Tahun) - index 6, 7, 8, 9
    val tLahir = (tglLahir[6] - '0') * 1000 + (tglLahir[7] - '0') * 100 + (tglLahir[8] - '0') * 10 + (tglLahir[9] - '0')
    val tSkrg = (tglSkrg[6] - '0') * 1000 + (tglSkrg[7] - '0') * 100 + (tglSkrg[8] - '0') * 10 + (tglSkrg[9] - '0')

    var jumlahKabisat = 0
    for (tahun in tLahir..tSkrg) {
        if ((tahun % 4 == 0 && tahun % 100 != 0) || (tahun % 400 == 0)) {
            jumlahKabisat++
        }
    }

    var selisihHari = hSkrg - hLahir
    var selisihBulan = bSkrg - bLahir
    var selisihTahun = tSkrg - tLahir

    val hariPerBulan = intArrayOf(0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)

    if (selisihHari < 0) {
        selisihBulan--
        var bulanSblm = bSkrg - 1

        if (bulanSblm == 0) {
            bulanSblm = 12
            selisihTahun--
        }

        var tambahanHari = hariPerBulan[bulanSblm]

        if (bulanSblm == 2 && ((tSkrg % 4 == 0 && tSkrg % 100 != 0) || (tSkrg % 400 == 0))) {
            tambahanHari = 29
        }
        selisihHari += tambahanHari
    }

    if (selisihBulan < 0) {
        selisihTahun--
        selisihBulan += 12
    }

    println("$selisihTahun tahun, $selisihBulan bulan, $selisihHari hari")
    println("$jumlahKabisat tahun kabisat terlewati")
}