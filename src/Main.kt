import solutions.AdventDayOneSolver
import solutions.AdventDayOneSolver.Companion.PART_ONE_EXPECTED_OUTPUT
import solutions.AdventDayOneSolver.Companion.PART_ONE_TEST_INPUT

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val day1Part1Tester = AdventDayOneSolver.withPuzzleInput(PART_ONE_TEST_INPUT)
    assert(day1Part1Tester.getPartOneSolution() == PART_ONE_EXPECTED_OUTPUT) {
        "Day 1 Part 1 test input did not match expected output"
    }

    val day1Part1Solver = AdventDayOneSolver()
    println("Day 1 Part 1 Solution: ${day1Part1Solver.getPartOneSolution()}")
    println("Day 1 Part 2 Solution: ${day1Part1Solver.getPartTwoSolution()}")

}