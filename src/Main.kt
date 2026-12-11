import kotlin.random.Random

/*
Подсчет количества мин вокруг свободной клетки
Заполнение поля минами
Вывод матрицы
 */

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
    }

    for (i in 0..matrix.lastIndex) {
        for (j in 0..matrix.lastIndex) {
            countSweeper(i, j, matrix)
        }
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

fun isWin(size: Int, n: Int, openCell: Int): Boolean {
    return (openCell == (size * size) - n)
}

fun main() {
    var isPlay = false
    var openCell = 0
    var n = 0
    var size = 0
    var matrixPlayer = Array(size) { CharArray(size) {'-'} }
    var matrixField = Array(size) { IntArray(size) {0} }

    while(true) {
        print("Inter size: ")
        size = readln().toInt()
        print("Inter count sweeper: ")
        n = readln().toInt()

        if (size <= 0 || n <= 0 || n >= (size * size)) {
            continue
        }

        matrixPlayer = Array(size) { CharArray(size) {'-'} }
        matrixField = Array(size) { IntArray(size) {0} }

        break
    }

    fillField(matrixField, n)

    while (!isPlay) {
        print("Введите строку: ")
        val x = readln().toInt()
        print("Введите столбец: ")
        val y = readln().toInt()

        if (x !in 0..size-1 || y !in 0..size-1) {
            continue
        }

        if (isWin(size, n, openCell)) {
            isPlay = true
            println("Поздравляем, вы победили")
        }
    }
}