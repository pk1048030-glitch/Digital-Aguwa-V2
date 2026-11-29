package com.example

private fun isTenDigitPhone(value: String) = value.length == 10 && value.all { it in '0'..'9' }

fun validateRegistration(name: String, phone: String, password: String): String? = when {
    name.isBlank() -> "Enter a name"
    !isTenDigitPhone(phone) -> "Enter a 10-digit phone number"
    password.length < 6 -> "Password must contain at least 6 characters"
    else -> null
}

fun validateCandidate(name: String, phone: String, age: String, pin: String): String? = when {
    name.isBlank() -> "Enter a name"
    !isTenDigitPhone(phone.trim()) -> "Enter a 10-digit phone number"
    age.toIntOrNull()?.let { it !in 18..120 } != false -> "Age must be between 18 and 120"
    pin.length != 4 || pin.any { it !in '0'..'9' } -> "Enter a 4-digit PIN"
    else -> null
}
