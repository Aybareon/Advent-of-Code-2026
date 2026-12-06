class Day2 : Day() {

    companion object {
        val WAYPOINTS = "roygbv".toCharArray()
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
        var currentWaypoint = WAYPOINTS.first()
        val distanceCovered = programInput.fold(0L) { accumulatedDistance, nextWaypoint ->
            val distanceToNextWaypoint = accumulatedDistance + (distances[currentWaypoint]?.get(nextWaypoint) ?: 0L)
            currentWaypoint = nextWaypoint
            distanceToNextWaypoint
        }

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
        TODO()
    }
}
