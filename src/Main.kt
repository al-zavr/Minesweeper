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

fun matrixPrint(matrix: Array<IntArray>) {
    for (i in 0..matrix.lastIndex) {
        for (j in 0..matrix.lastIndex) {
            if (matrix[i][j] == -1) {
                print("* ")
            }

            print("${matrix[i][j]} ")
        }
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
    var matrixPlayer = Array(size) { CharArray(size) {'-'} }
    var matrixField = Array(size) { IntArray(size) {0} }

    while(true) {
        print("Введите размер ")
        size = readln().toInt()
        print("Введите количество мин: ")
        n = readln().toInt()

        if (size <= 0 || n <= 0 || n >= (size * size)) {
            continue
        }

        matrixPlayer = Array(size) { CharArray(size) {'-'} }
        matrixField = Array(size) { IntArray(size) {0} }

        break
    }

    fillField(matrixField, n)

    while (isPlay) {
        print("Введите команду: o или f ")
        val command = readln().trim().lowercase()
        when (command) {
            "o" -> {
                print("Введите строку: ")
                val x = readln().toInt()
                print("Введите столбец: ")
                val y = readln().toInt()

                if (x !in 0..size-1 || y !in 0..size-1) {
                    continue
                }

                if (matrixPlayer[x][y] == 'F' || matrixPlayer[x][y] == 'f') {
                    println("Сначала снимите флаг")
                    continue
                }

                else if (matrixPlayer[x][y] != '-') {
                    println("Введите координаты снова")
                    continue
                }

                else if (matrixField[x][y] == -1) {
                    println("Вы проиграли")
                    matrixPrint(matrixField)
                    isPlay = false
                }

                else {
                    matrixPlayer[x][y] = matrixField[x][y].digitToChar()
                    matrixPrint(matrixPlayer)
                    openCell++

                    if (isWin(size, n, openCell)) {
                        isPlay = false
                        println("Поздравляем, вы победили")
                    }
                }
            }
            "f" -> {
                print("Введите строку: ")
                val x = readln().toInt()
                print("Введите столбец: ")
                val y = readln().toInt()

                if (x !in 0..size-1 || y !in 0..size-1) {
                    continue
                }
            }
            else -> {
                println("Введите команду еще раз")
            }
        }
    }
}