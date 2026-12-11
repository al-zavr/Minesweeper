import kotlin.random.Random

fun countSweeper(x: Int, y: Int, matrix: Array<IntArray>) {
    if (matrix[x][y] == -1) { return }

    val z = matrix.lastIndex
    var count = 0

    for (i in -1..1) {
        for (j in -1..1) {
            val new_x = x + i
            val new_y = y + j

            if (new_x in 0..z && new_y in 0..z && matrix[new_x][new_y] == -1) {
                count++
            }
        }
    }

    matrix[x][y] = count
}

fun fillField(matrix: Array<IntArray>, n: Int) {
    var count = n
    while (count > 0) {
        val x = (0..matrix.lastIndex).random()
        val y = (0..matrix.lastIndex).random()

        if (matrix[x][y] == -1) {
            continue
        }

        matrix[x][y] = -1
        count--
        countSweeper(x, y, matrix.lastIndex)
    }
}

fun matrixPrint(matrix: Array<CharArray>) {
    for (i in 0..matrix.lastIndex) {
        for (j in 0..matrix[i].lastIndex) {
            print("${matrix[i][j]} ")
        }
        println()
    }
}

fun main() {
    while (true) {
        var isFirst = true
        print("Inter size: ")
        val size = readln().toInt()
        print("Inter count sweeper: ")
        var n = readln().toInt()

        if (size <= 0 && n <= 0 && n > (size * size)) {
            continue
        }

        val matrixPlayer = Array(size) { CharArray(size) {'-'} }
        val matrixField = Array(size) { IntArray(size) {0} }

        if (isFirst) {
            fillField(matrixField, n)
            isFirst = false
        }


    }
}