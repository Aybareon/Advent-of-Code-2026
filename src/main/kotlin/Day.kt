package com.jsousa.personal

import java.io.File
import java.io.FileReader
import java.nio.channels.FileChannel.open
import java.nio.charset.Charset

sealed class Day {
    abstract fun init(inputFilePath: String)
    abstract fun exercise1() : Long
    abstract fun exercise2() : Long

    object Day1 : Day() {

        var idNumbers : MutableList<Long> = mutableListOf()
        var occurrenceMap : MutableMap<Long, Long> = mutableMapOf()

        override fun init(inputFilePath: String) {
            val inputFile = File(inputFilePath).readLines()
            for (inputLine in inputFile) {
                idNumbers.add(inputLine.trim().toLong())
            }
            println("init successfully")

            createOccurrenceMap(idNumbers)
        }
        override fun exercise1(): Long {
            println("exercise1")
            if (idNumbers.isEmpty()) {
                println("no ids, can't calculate")
                return -1L
            }

            val mostOccurringIds = findMostOccurringNumbers(idNumbers, 3)
            println("exercise1 | Most occurring IDs: $mostOccurringIds")
            val answer = mostOccurringIds.fold(1L) { acc, id -> acc * id }
            println("exercise1 | Answer: $answer")
            return answer
        }


        override fun exercise2() : Long {
            println("exercise2")
            if (idNumbers.isEmpty()) {
                println("no ids, can't calculate")
                return -1L
            }

            val leastOccurringIds = findLeastOccurringNumbers(idNumbers, 3)
            println("exercise2 | Least occurring IDs: $leastOccurringIds")
            val answer = leastOccurringIds.fold(1L) { acc, id -> acc * id }
            println("exercise2 | Answer: $answer")
            return answer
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
            var sortedOccurrences = occurrenceMap.entries.sortedByDescending { it.value }.map { it.key }
            return sortedOccurrences.subList(0, topMostOccurring).toList()
        }

        private fun findLeastOccurringNumbers(idList : List<Long>, topLeastOccurring : Int) : List<Long> {
            var sortedOccurrences = occurrenceMap.entries.sortedBy { it.value }.map { it.key }
            return sortedOccurrences.subList(0, topLeastOccurring).toList()
        }


    }
}
