class Day2 : Day() {

    companion object {
        val WAYPOINTS = "roygbv".toCharArray()
        val MAX_DISTANCE_WAYPOINTS = "rvbgyo".toCharArray()
    }

    var programInput : MutableList<Char> = mutableListOf()

    override fun init(resourcesFile: String) {
        val inputReader = object {}.javaClass.getResourceAsStream(resourcesFile)?.bufferedReader() ?: return

        var eofReached = false
        while (!eofReached) {
            val character = inputReader.read()
            if (character == -1) {
                eofReached = true
            } else {
                programInput.add(character.toChar())
            }
        }
    }

    override fun exercise1(): Long {
        println("exercise1")

        println("exercise1 | pre computing distances")
        val distances: Map<Char, Map<Char, Long>> = precomputeDistances()
        //printDistances(distances)

        println("exercise1 | calculating distances")
        val distanceCovered = calculateDistanceCovered(programInput, distances)

        println("exercise1 | distance covered: $distanceCovered")

        return distanceCovered
    }

    private fun precomputeDistances() : Map<Char, MutableMap<Char, Long>> {
        val distances : MutableMap<Char, MutableMap<Char, Long>> = mutableMapOf()
        for (waypoint in WAYPOINTS) {
            val waypointDistances = mutableMapOf<Char, Long>()
            for (targetWaypoint in WAYPOINTS) {
                if (waypoint == targetWaypoint) {
                    waypointDistances[targetWaypoint] = WAYPOINTS.size.toLong()
                } else {
                    waypointDistances[targetWaypoint] = (WAYPOINTS.indexOf(targetWaypoint) - WAYPOINTS.indexOf(waypoint)).mod(WAYPOINTS.size).toLong()
                }
            }
            distances[waypoint] = waypointDistances
        }

        return distances
    }

    private fun calculateDistanceCovered(waypointInstructions : MutableList<Char>, precomputedDistances: Map<Char, Map<Char, Long>>) : Long {
        var currentWaypoint = WAYPOINTS.first()
        val distanceCovered = waypointInstructions.fold(0L) { accumulatedDistance, nextWaypoint ->
            val distanceToNextWaypoint = accumulatedDistance + (precomputedDistances[currentWaypoint]?.get(nextWaypoint) ?: 0L)
            currentWaypoint = nextWaypoint
            distanceToNextWaypoint
        }
        return distanceCovered
    }

    private fun printDistances(distances : Map<Char, Map<Char, Long>>) {
        println("Computed distances:")
        // print
        for (distance in distances.entries) {
            println("distances for ${distance.key}")
            for (waypointDistance in distance.value.entries) {
                println("distance for ${distance.key} to ${waypointDistance.key} = ${waypointDistance.value}")
            }
        }
    }

    override fun exercise2(): Long {
        println("exercise2")

        // The easiest way I can think of is to order/sort the program input
        // We can then run the same thing as we did in exercise 1
        // Another option would be to count the number of waypoints by type.
        // The example "vrvbvg" that becomes "rvvvbg" would then have:
        // r - 1
        // v - 3
        // b - 1
        // g - 1
        // The distance then becomes
        //  (w - 1) * NUMBER_OF_WAYPOINTS for each of the present waypoints + the distance between themselves.
        // While there may be a way to make this more efficient than the alternative,
        // I think the algorithm becomes a bit messy, so I'll go with the sorting alternative.
        val precomputedDistances = precomputeDistances()
        val waypointInstructions = programInput

        waypointInstructions.sortWith { ch, ch1 ->
            if (MAX_DISTANCE_WAYPOINTS.indexOf(ch) < MAX_DISTANCE_WAYPOINTS.indexOf(ch1)) {
                -1
            } else if (MAX_DISTANCE_WAYPOINTS.indexOf(ch) > MAX_DISTANCE_WAYPOINTS.indexOf(ch1)) {
                1
            } else {
                0
            }
        }

        //println("exercise2 | rearranged input: $waypointInstructions")

        val distanceCovered = calculateDistanceCovered(waypointInstructions, precomputedDistances)
        println("exercise2 | distance covered: $distanceCovered")
        return distanceCovered
    }
}
