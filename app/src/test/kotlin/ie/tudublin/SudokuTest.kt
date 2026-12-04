package ie.tudublin

import org.junit.jupiter.api.Assertions.assertArrayEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class SudokuTest {

    // Turns 9 strings of 9 digits into the 81-number array that getGrid() returns
    private fun toGrid(rows: List<String>): IntArray =
        rows.joinToString("").map { it - '0' }.toIntArray()

    @Test
    fun solvesPuzzleFromFile() {
        // Same puzzle as puzzle.txt
        val puzzle = listOf(
            "850002400",
            "720000009",
            "004000000",
            "000107002",
            "305000900",
            "040000000",
            "000080070",
            "017000000",
            "000036040",
        )
        val expected = listOf(
            "859612437",
            "723854169",
            "164379528",
            "986147352",
            "375268914",
            "241593786",
            "432981675",
            "617425893",
            "598736241",
        )

        val sudoku = Sudoku(puzzle)

        assertTrue(sudoku.solve(), "puzzle should be solvable")
        assertArrayEquals(toGrid(expected), sudoku.getGrid())
    }

    @Test
    fun solvesSecondPuzzle() {
        val puzzle = listOf(
            "530070000",
            "600195000",
            "098000060",
            "800060003",
            "400803001",
            "700020006",
            "060000280",
            "000419005",
            "000080079",
        )
        val expected = listOf(
            "534678912",
            "672195348",
            "198342567",
            "859761423",
            "426853791",
            "713924856",
            "961537284",
            "287419635",
            "345286179",
        )

        val sudoku = Sudoku(puzzle)

        assertTrue(sudoku.solve(), "puzzle should be solvable")
        assertArrayEquals(toGrid(expected), sudoku.getGrid())
    }

    @Test
    fun unsolvableBoardReturnsFalse() {
        // Two 8s in the first row, so no valid solution exists
        val puzzle = listOf(
            "880002400",
            "720000009",
            "004000000",
            "000107002",
            "305000900",
            "040000000",
            "000080070",
            "017000000",
            "000036040",
        )

        val sudoku = Sudoku(puzzle)

        assertFalse(sudoku.solve(), "an invalid board should not be solved")
    }
}
