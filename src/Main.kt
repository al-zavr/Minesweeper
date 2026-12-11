import kotlin.random.Random

/*
Подсчет количества мин вокруг свободной клетки
Заполнение поля минами
Вывод матрицы
 */
fun openedCells(matrixPlayer: Array<CharArray>, matrixField: Array<IntArray>, x: Int, y: Int): Int {
    if (x !in 0..matrixPlayer.lastIndex || y !in 0..matrixPlayer.lastIndex) {
        return 0
    }

    if (matrixPlayer[x][y] != '-') {
        return 0
    }

    matrixPlayer[x][y] = matrixField[x][y].digitToChar()
    var count = 1

    if (matrixField[x][y] == 0) {
        for (i in -1..1) {
            for (j in -1..1) {
                count += openedCells(matrixPlayer, matrixField, x + i, y + j)
            }
        }
    }

    return count
}

fun countSweeper(x: Int, y: Int, matrix: Array<IntArray>) {
    if (matrix[x][y] == -1) {
        return
    }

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

fun matrixPrint(matrix: Array<IntArray>) {
    for (i in 0..matrix.lastIndex) {
        for (j in 0..matrix.lastIndex) {
            if (matrix[i][j] == -1) {
                print("* ")
            } else {
                print("${matrix[i][j]} ")
            }
        }
        println()
    }
}

fun isWin(size: Int, n: Int, openCell: Int): Boolean {
    return (openCell == (size * size) - n)
}

fun main() {
    var isPlay = true
    var openCell = 0
    var n = 0
    var size = 0
    var matrixPlayer = Array(size) { CharArray(size) { '-' } }
    var matrixField = Array(size) { IntArray(size) { 0 } }

    while (true) {
        print("Введите размер ")
        var inputSize = readln().toIntOrNull()
        print("Введите количество мин: ")
        var inputN = readln().toIntOrNull()

        if (inputSize == null || inputN == null || inputSize <= 0 || inputN <= 0 || inputN >= (inputSize * inputSize)) {
            continue
        }

        size = inputSize
        n = inputN

        matrixPlayer = Array(size) { CharArray(size) { '-' } }
        matrixField = Array(size) { IntArray(size) { 0 } }

        break
    }

    fillField(matrixField, n)

    matrixPrint(matrixPlayer)

    while (isPlay) {
        print("Введите команду: o или f ")
        val command = readln().trim().lowercase()
        when (command) {
            "o" -> {
                print("Введите строку: ")
                val x = readln().toIntOrNull()
                print("Введите столбец: ")
                val y = readln().toIntOrNull()

                if (x == null || y == null || x !in 0..size - 1 || y !in 0..size - 1) {
                    continue
                }

                if (matrixPlayer[x][y] == 'F' || matrixPlayer[x][y] == 'f') {
                    println("Сначала снимите флаг")
                    continue
                } else if (matrixPlayer[x][y] != '-') {
                    println("Введите координаты снова")
                    continue
                } else if (matrixField[x][y] == -1) {
                    println("Вы проиграли")
                    matrixPrint(matrixField)
                    isPlay = false
                } else {
                    openCell += openedCells(matrixPlayer, matrixField, x, y)
                    matrixPrint(matrixPlayer)

                    if (isWin(size, n, openCell)) {
                        isPlay = false
                        println("Поздравляем, вы победили")
                    }
                }
            }

            "f" -> {
                print("Введите строку: ")
                val x = readln().toIntOrNull()
                print("Введите столбец: ")
                val y = readln().toIntOrNull()

                if (x == null || y == null || x !in 0..size - 1 || y !in 0..size - 1) {
                    continue
                }

                if (matrixPlayer[x][y] == 'F' || matrixPlayer[x][y] == 'f') {
                    matrixPlayer[x][y] = '-'
                    matrixPrint(matrixPlayer)
                } else if (matrixPlayer[x][y] != '-') {
                    println("Введите координаты снова")
                    continue
                } else {
                    matrixPlayer[x][y] = 'F'
                    matrixPrint(matrixPlayer)
                }
            }

            else -> {
                println("Введите команду еще раз")
            }
        }
    }
}