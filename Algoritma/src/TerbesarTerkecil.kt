fun main() {
    val arr1 = intArrayOf(1, 3, 2, 9, 5)
    val arr2 = intArrayOf(3, 7, -3, 5, 9, 5)

    println("Input List: 1, 3, 2, 9, 5     | Pilihan: 'A' -> Output: ${cariNilai(arr1, 'A')}")
    println("Input List: 3, 7, -3, 5, 9, 5 | Pilihan: 'B' -> Output: ${cariNilai(arr2, 'B')}")
}

fun cariNilai(arr: IntArray, pilihan: Char): Int {
    var hasil = arr[0]

    for (i in 1 until arr.size) {
        if (pilihan == 'A') {
            if (arr[i] > hasil) hasil = arr[i]
        } else if (pilihan == 'B') {
            if (arr[i] < hasil) hasil = arr[i]
        }
    }
    return hasil
}