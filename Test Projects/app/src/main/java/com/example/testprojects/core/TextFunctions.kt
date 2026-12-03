package com.example.testprojects.core

import java.util.Locale

fun capitalizeEachWordAfter(sentence: String, delimiters: MutableList<String>): String {
    if (delimiters.isEmpty()) return sentence

    var text = sentence.split(delimiters[0])
    text = text.map { word ->
        word.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(
                Locale.ROOT
            ) else it.toString()
        }
    }
    val newText = text.joinToString(separator = delimiters[0])

    delimiters.removeAt(0)
    return capitalizeEachWordAfter(newText, delimiters)
}