fun main() {
    val arr1 = intArrayOf(1, 3, 2, 9, 5)
    val arr2 = intArrayOf(3, 7, -3, 5, 9, 5)

    val hasil1 = sortManual(arr1)
    val hasil2 = sortManual(arr2)

    // Cetak manual
    print("Input: 1, 3, 2, 9, 5     -> Output: ")
    cetakArray(hasil1)

    print("Input: 3, 7, -3, 5, 9, 5 -> Output: ")
    cetakArray(hasil2)
}

fun sortManual(arr: IntArray): IntArray {
    val n = arr.size
    for (i in 0 until n - 1) {
        for (j in 0 until n - i - 1) {
            // Jika angka kiri lebih besar, tukar posisinya
            if (arr[j] > arr[j + 1]) {
                val temp = arr[j]
                arr[j] = arr[j + 1]
                arr[j + 1] = temp
            }
        }
    }
    return arr
}

// Logika cetak ke layar tanpa joinToString()
fun cetakArray(arr: IntArray) {
    for (i in 0 until arr.size) {
        print(arr[i])
        // Tambahkan koma jika bukan elemen terakhir
        if (i < arr.size - 1) print(", ")
    }
    println() // enter
}