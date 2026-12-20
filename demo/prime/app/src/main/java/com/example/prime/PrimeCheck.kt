package com.example.prime

/**
 * Та же схема, что в калькуляторе: вычисления отдельно от экрана.
 * Класс ничего не знает про Android, поэтому проверяется обычными unit-тестами.
 */
object PrimeCheck {

    /** Исходы остались того же вида: либо ответ, либо причина отказа. */
    sealed class Result {
        data class Verdict(val isPrime: Boolean) : Result()
        object InvalidInput : Result()
    }

    /** Принимает то, что набрано в поле, строкой — разбор ввода тоже часть задачи. */
    fun evaluate(input: String): Result {
        val n = input.trim().toLongOrNull() ?: return Result.InvalidInput
        return Result.Verdict(isPrime(n))
    }

    private fun isPrime(n: Long): Boolean {
        if (n < 2) return false
        if (n % 2 == 0L) return n == 2L
        var divisor = 3L
        while (divisor * divisor <= n) {
            if (n % divisor == 0L) return false
            divisor += 2
        }
        return true
    }
}
