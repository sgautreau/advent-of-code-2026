import solutions.AdventDayOneSolver
import solutions.AdventDayTwoSolver

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val day1Solver = AdventDayOneSolver()
    check(day1Solver.getPartOneSolution(AdventDayOneSolver.PART_ONE_TEST_INPUT) == AdventDayOneSolver.PART_ONE_EXPECTED_OUTPUT) {
        "Day 1 Part 1 test input did not match expected output"
    }

    println("Day 1 Part 1 Solution: ${day1Solver.getPartOneSolution(AdventDayOneSolver.PUZZLE_INPUT)}")
    println("Day 1 Part 2 Solution: ${day1Solver.getPartTwoSolution(AdventDayOneSolver.PUZZLE_INPUT)}")

    val day2Solver = AdventDayTwoSolver()
    check(day2Solver.getPartOneSolution(AdventDayTwoSolver.PART_1_TEST_INPUT_1) == AdventDayTwoSolver.PART_1_EXPECTED_TEST_OUTPUT_1) {
        "Day 2 Part 1 test 1 input did not match expected output"
    }
    check(day2Solver.getPartOneSolution(AdventDayTwoSolver.PART_1_TEST_INPUT_2) == AdventDayTwoSolver.PART_1_EXPECTED_TEST_OUTPUT_2) {
        "Day 2 Part 1 test 2 input did not match expected output"
    }
    check(day2Solver.getPartOneSolution(AdventDayTwoSolver.PART_1_TEST_INPUT_3) == AdventDayTwoSolver.PART_1_EXPECTED_TEST_OUTPUT_3) {
        "Day 2 Part 1 test 3 input did not match expected output"
    }

    println("Day 2 Part 1 Solution: ${day2Solver.getPartOneSolution(AdventDayTwoSolver.PUZZLE_INPUT)}")
    println("Day 2 Part 2 Solution: ${day2Solver.getPartTwoSolution(AdventDayTwoSolver.PUZZLE_INPUT)}")


}