package com.jsousa.personal

import java.io.File
import java.io.FileReader
import java.nio.channels.FileChannel.open
import java.nio.charset.Charset

sealed class Day {
    abstract fun init(inputFilePath: String)
    abstract fun exercise1() : Long
    abstract fun exercise2() : Long
}
