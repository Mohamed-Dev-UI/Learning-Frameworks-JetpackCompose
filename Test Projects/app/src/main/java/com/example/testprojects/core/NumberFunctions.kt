package com.example.testprojects.core

fun Float.round(fractions: Int): Float {
    val numberString = this.toString()
    var result = ""
    var counter = 0
    for ((index, character) in numberString.withIndex()) {
        if (character != '.') {
            result += character
        } else {
            while (counter++ <= fractions) {
                result += numberString[index + counter - 1]
            }
            break
        }
    }
    return result.toFloat()
}