package solutions

sealed interface AdventDaySolver<I1, O1, I2, O2> {
    fun getPartOneSolution(input: I1): O1
    fun getPartTwoSolution(input: I2): O2
}