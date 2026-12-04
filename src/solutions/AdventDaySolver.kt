package solutions

sealed interface AdventDaySolver<O1, O2> {
    fun getPartOneSolution(): O1
    fun getPartTwoSolution(): O2
}