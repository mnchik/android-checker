package com.example.calculator

/**
 * Вычисления вынесены из экрана в отдельный объект.
 * Так логику можно проверить обычными unit-тестами, без эмулятора.
 */
object Calculator {

    /** Операция, которую выбрал пользователь. */
    enum class Operation(val sign: String) {
        ADD("+"),
        SUBTRACT("−"),
        MULTIPLY("×"),
        DIVIDE("÷")
    }

    /** Результат вычисления: либо число, либо понятная причина отказа. */
    sealed class Result {
        data class Value(val number: Int) : Result()
        object InvalidInput : Result()
        object DivisionByZero : Result()
    }

    /**
     * Принимает то, что набрано в полях, как есть — строками.
     * Проверка ввода тоже часть задачи, а не только арифметика.
     */
    fun evaluate(left: String, right: String, operation: Operation): Result {
        val a = left.trim().toIntOrNull()
        val b = right.trim().toIntOrNull()

        if (a == null || b == null) return Result.InvalidInput
        if (operation == Operation.DIVIDE && b == 0) return Result.DivisionByZero

        val value = when (operation) {
            Operation.ADD -> a + b
            Operation.SUBTRACT -> a - b
            Operation.MULTIPLY -> a * b
            Operation.DIVIDE -> a / b
        }
        return Result.Value(value)
    }
}
