package br.com.rodrigobn.rest_spring_boot_kotlin.exceptions

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(value = HttpStatus.NOT_FOUND)
class ResourceNotFoundException(
    exception: String?
): RuntimeException(exception)