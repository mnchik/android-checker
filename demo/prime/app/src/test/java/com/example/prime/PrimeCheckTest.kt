package com.example.prime

import com.example.prime.PrimeCheck.Result
import org.junit.Assert.assertEquals
import org.junit.Test

class PrimeCheckTest {

    private fun verdict(input: String) = PrimeCheck.evaluate(input)

    @Test
    fun простое_двузначное() {
        assertEquals(Result.Verdict(true), verdict("97"))
    }

    @Test
    fun составное_двузначное() {
        assertEquals(Result.Verdict(false), verdict("91"))
    }

    @Test
    fun двойка_простое() {
        assertEquals(Result.Verdict(true), verdict("2"))
    }

    @Test
    fun единица_не_простое() {
        assertEquals(Result.Verdict(false), verdict("1"))
    }

    @Test
    fun ноль_и_отрицательные_не_простые() {
        assertEquals(Result.Verdict(false), verdict("0"))
        assertEquals(Result.Verdict(false), verdict("-7"))
    }

    @Test
    fun большое_простое() {
        assertEquals(Result.Verdict(true), verdict("2147483647"))
    }

    @Test
    fun квадрат_простого_не_простое() {
        assertEquals(Result.Verdict(false), verdict("9409"))
    }

    @Test
    fun не_число_это_ошибка() {
        assertEquals(Result.InvalidInput, verdict("abc"))
        assertEquals(Result.InvalidInput, verdict(""))
    }
}
