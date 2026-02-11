package br.com.rodrigobn.rest_spring_boot_kotlin.exceptions

import java.util.Date

class ExceptionResponse(
    val timestamp: Date,
    val message: String?,
    val details: String
)