package solutions

import solutions.AdventDayTwoSolver.Waypoints.Companion.toWaypoint
import java.util.Locale.getDefault

class AdventDayTwoSolver : AdventDaySolver<String, Int, String, Int> {
  override fun getPartOneSolution(input: String): Int {
    val program = input.toCharArray().map { it.toWaypoint() }
    var currPos = Waypoints.R
    var sum = 0
    for (waypoint in program) {
      sum += (currPos distanceTo waypoint)
      currPos = waypoint
    }
    return sum
  }

  override fun getPartTwoSolution(input: String): Int {
    val counts = input.groupingBy { it.toWaypoint() }.eachCount()
    var currPos: Waypoints = Waypoints.R
    var sum = 0

    val reversedWaypoints =
      setOf(Waypoints.R, Waypoints.V, Waypoints.B, Waypoints.G, Waypoints.Y, Waypoints.O)
    for (waypoint in reversedWaypoints) {
      val waypointCount = counts.getOrDefault(waypoint, 0)
      if (waypointCount > 0) {
        sum += currPos distanceTo waypoint
        sum += (waypointCount - 1) * (waypoint distanceTo waypoint)
        currPos = waypoint
      }
    }

    return sum
  }

  private enum class Waypoints {
    R,
    O,
    Y,
    G,
    B,
    V,
    ;

    infix fun distanceTo(other: Waypoints): Int =
      when {
        this == other -> 6
        this > other -> 6 - (this - other)
        else -> other - this
      }

    operator fun minus(other: Waypoints): Int =
      this.ordinal - other.ordinal

    companion object {
      fun Char.toWaypoint(): Waypoints =
        Waypoints.valueOf(uppercase(getDefault()))
    }
  }

  companion object {
    const val PART_1_TEST_INPUT_1 = "roygbv"
    const val PART_1_EXPECTED_TEST_OUTPUT_1 = 11
    const val PART_1_TEST_INPUT_2 = "vbgyor"
    const val PART_1_EXPECTED_TEST_OUTPUT_2 = 30
    const val PART_1_TEST_INPUT_3 = "vvvvvv"
    const val PART_1_EXPECTED_TEST_OUTPUT_3 = 35
    const val PUZZLE_INPUT =
      "brrgoooogrovgvrovoobovrrorogbbvbovrvvoobgvobrvorgbvorgbvooorrbbvbboorvrbrbbgoogorvogrgvvobvbovogvrogooobbgoggroorrobrvobvbborbboovobvgvgvobovrrovvgggrorobvrggorgoggrrovobgrborrorggrgvoborrbggvorgvgooobooogbrrgvvvgbovvbgrgobrvvogbrvvoggvgogbogbogvbrvorbvorvoobobvgobvgbvrgorbobrogggrgogovrobbrgrgrgogbgogvovbvboorgbvgbvvbogvrgggvorvoggvbrrrrgbvbgbboobborbovgogvoobgbgrborgooogvvrrbvovobbvgvgvbovovgbrvbggvrogrovvbgbvbgobobbrbrorrbobvbbgorogggoggggovrbbobvvrvvbbrogobgvrvrbrvgvvggoorrbbogbvrrrbbogrggoborgrobvoobbgvbgbgogvvbvbvbvrrvorbrbbbggvgbggggbvobobogrvvbrgrobvvgoggbbvrgbbrogrooobvoogoovbvovbvobovbgoobvogvovborvrvrorgooorbogggoooggogbrvvgovrbbvborovbbvrrbvvgoggrgvoggbrbobgoggorgbgvgggooovooroorobgooggbobogvoooggogorggorgovgovgoboooggbgoggbgogobrggrovgbrovrgvovvvorogoobgovbrvvogbvbrgborooogrbbovgrbborvorgvgbbooogrvgborvbgvvvrrboorggoggrorogbvroggobovvgbgvvbgrvrobovvrggbovvvrobboogovvgbgogvgbbgobbbbgbg"
  }
}