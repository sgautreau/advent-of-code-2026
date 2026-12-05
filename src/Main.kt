import solutions.AdventDayOneSolver
import solutions.AdventDayThreeSolver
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
    AdventDayTwoSolver.TESTS_1.forEachIndexed { i, (input, output) ->
        val answer = day2Solver.getPartOneSolution(input)
        check(answer == output) {
            "Day 2 Part 1 test $i input did not match expected output. Expected $output got $answer"
        }
    }

    println("Day 2 Part 1 Solution: ${day2Solver.getPartOneSolution(AdventDayTwoSolver.PUZZLE_INPUT)}")
    println("Day 2 Part 2 Solution: ${day2Solver.getPartTwoSolution(AdventDayTwoSolver.PUZZLE_INPUT)}")

    val day3Solver = AdventDayThreeSolver()
    AdventDayThreeSolver.TESTS_1.forEachIndexed { i, (input, output) ->
        val answer = day3Solver.getPartOneSolution(input)
        check(answer == output) {
            "Day 3 Part 1 test $i input did not match expected output. Expected $output got $answer"
        }
    }

    println("Day 3 Part 1 Solution: ${day3Solver.getPartOneSolution(AdventDayThreeSolver.PUZZLE_INPUT)}")

    AdventDayThreeSolver.TESTS_2.forEachIndexed { i, (input, output) ->
        val answer = day3Solver.getPartTwoSolution(input)
        check(answer == output) {
            "Day 3 Part 2 test $i input did not match expected output. Expected $output got $answer"
        }
    }


    println("Day 3 Part 2 Solution: ${day3Solver.getPartTwoSolution(AdventDayThreeSolver.PUZZLE_INPUT)}")
}