package ie.tudublin

import java.io.File
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.isEmpty()) {
        println("Usage: sudoku <board-file>")
        exitProcess(1)
    }

    val file = File(args[0])
    if (!file.exists()) {
        println("File not found: ${args[0]}")
        exitProcess(1)
    }

    val rows = file.readLines().map { it.trim() }.filter { it.isNotEmpty() }

    val sudoku = try {
        Sudoku(rows)
    } catch (e: IllegalArgumentException) {
        println("Invalid board: ${e.message}")
        exitProcess(1)
    }

    println("Input board:\n")
    printBoard(sudoku.getGrid())

    if (sudoku.solve()) {
        println("Solution:\n")
        printBoard(sudoku.getGrid())
    } else {
        println("Could not find a solution")
    }
}

fun printBoard(grid: IntArray) {
    for (i in 0..8) {
        val row = StringBuilder()
        for (j in 0..8) {
            row.append(grid[i * 9 + j]).append(" ")
            if (j == 2 || j == 5) row.append("| ")
        }
        println(row)
        if (i == 2 || i == 5) println("------+-------+------")
    }
    println()
}
