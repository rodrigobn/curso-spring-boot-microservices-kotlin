package br.com.rodrigobn.rest_spring_boot_kotlin.features.math.converter

object NumberConverter {
    fun convertToDouble(stringNumber: String?): Double {
        if (stringNumber == null) return 0.0
        val number = stringNumber.replace(",".toRegex(), ".")
        return number.toDouble()
    }

    fun isNumeric(number: String?): Boolean {
        return number != null && number.matches(Regex("[0-9]+"))
    }
}