class Day1 : Day() {
    companion object {
        val OCCURRENCE_COUNT = 3
    }
    var idNumbers : MutableList<Long> = mutableListOf()
    var occurrenceMap : MutableMap<Long, Long> = mutableMapOf()

    override fun init(resourcesFile: String) {
        val input = object {}.javaClass.getResourceAsStream(resourcesFile)?.bufferedReader()?.readLines()
        if (input != null) {
            for (inputLine in input) {
                idNumbers.add(inputLine.trim().toLong())
            }

            createOccurrenceMap(idNumbers)
        }
    }
    override fun exercise1(): Long {
        println("exercise1")

        val preconditionsStatus = validatePreConditions()
        if (preconditionsStatus != 0L) {
            return preconditionsStatus
        }

        val mostOccurringIds =
            findMostOccurringNumbers(
                occurrenceMap.entries.sortedByDescending { it.value }.map { it.key },
                OCCURRENCE_COUNT)
        println("exercise1 | Most occurring IDs: $mostOccurringIds")

        val answer = mostOccurringIds.fold(1L) { acc, id -> acc * id }
        println("exercise1 | Answer: $answer")
        return answer
    }


    override fun exercise2() : Long {
        println("exercise2")
        val preconditionsStatus = validatePreConditions()
        if (preconditionsStatus != 0L) {
            return preconditionsStatus
        }

        val leastOccurringIds =
            findLeastOccurringNumbers(
                occurrenceMap.entries.sortedBy { it.value }.map { it.key },
                OCCURRENCE_COUNT)
        println("exercise2 | Least occurring IDs: $leastOccurringIds")

        val answer = leastOccurringIds.fold(1L) { acc, id -> acc * id }
        println("exercise2 | Answer: $answer")
        return answer
    }

    private fun validatePreConditions(): Long {
        if (idNumbers.isEmpty()) {
            println("no ids, can't calculate")
            return -1L
        }

        if (occurrenceMap.isEmpty()) {
            println("no occurrences map created, can't calculate")
            return -2L
        }

        return 0L
    }

    private fun createOccurrenceMap(idList : List<Long>) {
        for (id in idList) {
            if (occurrenceMap.containsKey(id)) {
                occurrenceMap[id] = occurrenceMap.getValue(id) + 1
            } else {
                occurrenceMap[id] = 1
            }
        }
    }

    private fun findMostOccurringNumbers(idList : List<Long>, topMostOccurring : Int) : List<Long> {
        return idList.subList(0, topMostOccurring).toList()
    }

    private fun findLeastOccurringNumbers(idList : List<Long>, topLeastOccurring : Int) : List<Long> {
        return idList.subList(0, topLeastOccurring).toList()
    }


}