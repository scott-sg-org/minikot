package org.example.minikot

object Utility {

    fun cleanInputAsString(input: String): String {
        return input
    }

    fun cleanInputAsLong(input: String): Long? {
        return try {
            input.toLong()
        } catch (nfe: NumberFormatException) {
            // Should log this
            null
        }
    }

    fun encodeHtml(input: String): String {
        return input
    }
}
