package br.com.rodrigobn.rest_spring_boot_kotlin.features.math.controller

import br.com.rodrigobn.rest_spring_boot_kotlin.exceptions.UnsupportedMathoperationException
import br.com.rodrigobn.rest_spring_boot_kotlin.features.math.SimpleMath
import br.com.rodrigobn.rest_spring_boot_kotlin.features.math.converter.NumberConverter
import br.com.rodrigobn.rest_spring_boot_kotlin.features.math.converter.NumberConverter.convertToDouble
import br.com.rodrigobn.rest_spring_boot_kotlin.features.math.converter.NumberConverter.isNumeric
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.concurrent.atomic.AtomicInteger

@RestController
class MathController {

    val counter = AtomicInteger()
    private val simpleMath = SimpleMath()

    @RequestMapping(value = ["/sum/{numberOne}/{numberTwo}"])
    fun sum(
        @PathVariable(value = "numberOne") numberOne: String?,
        @PathVariable(value = "numberTwo") numberTwo: String?
    ): Double {
        if (isNumeric(numberOne).not() || isNumeric(numberTwo).not()) throw UnsupportedMathoperationException("Please choose a number")
        return simpleMath.sum(convertToDouble(numberOne), convertToDouble(numberTwo))
    }

    @RequestMapping(value = ["/subtraction/{numberOne}/{numberTwo}"])
    fun subtraction(
        @PathVariable(value = "numberOne") numberOne: String?,
        @PathVariable(value = "numberTwo") numberTwo: String?
    ): Double {
        if (isNumeric(numberOne).not() || isNumeric(numberTwo).not()) throw UnsupportedMathoperationException("Please choose a number")
        return simpleMath.subtract(convertToDouble(numberOne), convertToDouble(numberTwo))
    }

    @RequestMapping(value = ["/multiply/{numberOne}/{numberTwo}"])
    fun multiply(
        @PathVariable(value = "numberOne") numberOne: String?,
        @PathVariable(value = "numberTwo") numberTwo: String?
    ): Double? {
        if (isNumeric(numberOne).not() || isNumeric(numberTwo).not()) throw UnsupportedMathoperationException("Please choose a number")
        return simpleMath.multiply(convertToDouble(numberOne), convertToDouble(numberTwo))
    }

    @RequestMapping(value = ["/divide/{numberOne}/{numberTwo}"])
    fun divide(
        @PathVariable(value = "numberOne") numberOne: String?,
        @PathVariable(value = "numberTwo") numberTwo: String?
    ): Double? {
        if (isNumeric(numberOne).not() || isNumeric(numberTwo).not()) throw UnsupportedMathoperationException("Please choose a number")
        return simpleMath.divide(convertToDouble(numberOne), convertToDouble(numberTwo))
    }

    @RequestMapping(value = ["/square/{numberOne}"])
    fun squareRoot(numberOne: String?): Double {
        if (isNumeric(numberOne).not()) throw UnsupportedMathoperationException("Please choose a number")
        return simpleMath.squareRoot(convertToDouble(numberOne))
    }
}