package com.bruno.ipademo.parsers

import com.bruno.ipademo.models.ActivationCode

object ActivationCodeParser {

    fun parse(code: String): ActivationCode {
        val cleaned = code.removePrefix("LPA:")

        val parts = cleaned.split("$")

        return ActivationCode(
            version = parts[0],
            smdpAddress = parts[1],
            matchingId = parts[2]
        )
    }
}
