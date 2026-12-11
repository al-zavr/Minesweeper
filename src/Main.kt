import kotlin.random.Random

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
            val newX = x + i
            val newY = y + j

            if (newX in 0..z && newY in 0..z && matrix[newX][newY] == -1) {
                count++
            }
        }
    }

    matrix[x][y] = count
}

fun fillField(matrix: Array<IntArray>, n: Int, firstX: Int, firstY: Int) {
    var count = n
    while (count > 0) {
        val x = (0..matrix.lastIndex).random()
        val y = (0..matrix.lastIndex).random()

        if ((x == firstX && y == firstY) || matrix[x][y] == -1) {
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
    var isFirstMove = true
    var openCell = 0
    val n: Int
    val size: Int

    while (true) {
        print("Введите размер поля: ")
        val inputSize = readln().toIntOrNull()
        print("Введите количество мин: ")
        val inputN = readln().toIntOrNull()

        if (inputSize == null || inputN == null || inputSize <= 0 || inputN <= 0 || inputN >= (inputSize * inputSize)) {
            println("Некорректные данные, попробуйте снова")
            continue
        }

        size = inputSize
        n = inputN
        break
    }

    val matrixPlayer = Array(size) { CharArray(size) { '-' } }
    val matrixField = Array(size) { IntArray(size) { 0 } }

    matrixPrint(matrixPlayer)

    while (isPlay) {
        print("Введите команду (o - открыть, f - флаг, r - заново, q - выход): ")
        val command = readln().trim().lowercase()

        when (command) {
            "o", "о" -> {
                print("Введите строку (1..$size): ")
                val inputX = readln().toIntOrNull()
                print("Введите столбец (1..$size): ")
                val inputY = readln().toIntOrNull()

                if (inputX == null || inputY == null || inputX !in 1..size || inputY !in 1..size) {
                    println("Координаты должны быть от 1 до $size")
                    continue
                }

                val x = inputX - 1
                val y = inputY - 1

                if (matrixPlayer[x][y] == 'F') {
                    println("Сначала снимите флаг")
                    continue
                } else if (matrixPlayer[x][y] != '-') {
                    println("Эта клетка уже открыта")
                    continue
                }

                if (isFirstMove) {
                    fillField(matrixField, n, x, y)
                    isFirstMove = false
                }

                if (matrixField[x][y] == -1) {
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
                print("Введите строку (1..$size): ")
                val inputX = readln().toIntOrNull()
                print("Введите столбец (1..$size): ")
                val inputY = readln().toIntOrNull()

                if (inputX == null || inputY == null || inputX !in 1..size || inputY !in 1..size) {
                    println("Координаты должны быть от 1 до $size")
                    continue
                }

                val x = inputX - 1
                val y = inputY - 1

                if (matrixPlayer[x][y] == 'F') {
                    matrixPlayer[x][y] = '-'
                    matrixPrint(matrixPlayer)
                } else if (matrixPlayer[x][y] != '-') {
                    println("Нельзя поставить флаг на открытую клетку")
                    continue
                } else {
                    matrixPlayer[x][y] = 'F'
                    matrixPrint(matrixPlayer)
                }
            }

            "r" -> {
                for (i in 0 until size) {
                    for (j in 0 until size) {
                        matrixPlayer[i][j] = '-'
                        matrixField[i][j] = 0
                    }
                }
                openCell = 0
                isFirstMove = true
                println("Игра перезапущена!")
                matrixPrint(matrixPlayer)
            }

            "q" -> {
                println("Выход из игры")
                isPlay = false
            }

            else -> {
                println("Введите команду еще раз")
            }
        }
    }
}