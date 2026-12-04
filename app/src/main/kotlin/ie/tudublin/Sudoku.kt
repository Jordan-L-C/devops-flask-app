package ie.tudublin

class Sudoku(rows: List<String>) {
    private val grid = IntArray(81)
    private var solved = false
    private var gaveUp = false

    var iterations = 0
        private set

    companion object {
        const val MAX_ITERATIONS = 2_000_000
    }

    init {
        require(rows.size == 9 && rows.all { it.length == 9 && it.all { c -> c.isDigit() } }) {
            "Board must be 9 rows of 9 digits (use 0 for empty cells)"
        }
        for (i in 0..8) {
            for (j in 0..8) grid[9 * i + j] = rows[i][j] - '0'
        }
    }

    // Returns true if solved, false if unsolvable or it gave up
    fun solve(): Boolean {
        placeNumber(0)
        return solved
    }

    // A copy, so code outside the class can't change the real grid
    fun getGrid(): IntArray = grid.copyOf()

    private fun placeNumber(pos: Int) {
        if (solved || gaveUp) return

        iterations++
        if (iterations > MAX_ITERATIONS) {
            gaveUp = true
            return
        }

        if (pos == 81) {
            solved = true
            return
        }
        if (grid[pos] > 0) {
            placeNumber(pos + 1)
            return
        }
        for (n in 1..9) {
            if (checkValidity(n, pos % 9, pos / 9)) {
                grid[pos] = n
                placeNumber(pos + 1)
                if (solved || gaveUp) return
                grid[pos] = 0
            }
        }
    }

    private fun checkValidity(v: Int, x: Int, y: Int): Boolean {
        for (i in 0..8) {
            if (grid[y * 9 + i] == v || grid[i * 9 + x] == v) return false
        }
        val startX = (x / 3) * 3
        val startY = (y / 3) * 3
        for (i in startY until startY + 3) {
            for (j in startX until startX + 3) {
                if (grid[i * 9 + j] == v) return false
            }
        }
        return true
    }
}
