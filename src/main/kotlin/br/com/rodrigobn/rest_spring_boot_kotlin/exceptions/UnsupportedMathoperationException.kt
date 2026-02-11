package br.com.rodrigobn.rest_spring_boot_kotlin.exceptions

class UnsupportedMathoperationException(
    exception: String?
): RuntimeException(exception)