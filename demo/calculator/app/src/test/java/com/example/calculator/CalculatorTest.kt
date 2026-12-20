package com.example.calculator

import com.example.calculator.Calculator.Operation
import com.example.calculator.Calculator.Result
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit-тесты логики. Запускаются за секунду, эмулятор не нужен:
 * правый клик по файлу -> Run.
 */
class CalculatorTest {

    private fun value(left: String, right: String, op: Operation) =
        Calculator.evaluate(left, right, op)

    @Test
    fun складывает() {
        assertEquals(Result.Value(7), value("3", "4", Operation.ADD))
    }

    @Test
    fun вычитает_с_отрицательным_результатом() {
        assertEquals(Result.Value(-1), value("3", "4", Operation.SUBTRACT))
    }

    @Test
    fun умножает() {
        assertEquals(Result.Value(12), value("3", "4", Operation.MULTIPLY))
    }

    @Test
    fun делит_нацело_с_отбрасыванием_остатка() {
        assertEquals(Result.Value(2), value("7", "3", Operation.DIVIDE))
    }

    @Test
    fun понимает_отрицательные_числа() {
        assertEquals(Result.Value(-12), value("-3", "4", Operation.MULTIPLY))
    }

    @Test
    fun не_падает_на_пустом_поле() {
        assertEquals(Result.InvalidInput, value("", "4", Operation.ADD))
    }

    @Test
    fun не_падает_на_буквах() {
        assertEquals(Result.InvalidInput, value("abc", "4", Operation.ADD))
    }

    @Test
    fun ловит_деление_на_ноль() {
        assertEquals(Result.DivisionByZero, value("5", "0", Operation.DIVIDE))
    }

    @Test
    fun ноль_допустим_в_остальных_операциях() {
        assertEquals(Result.Value(5), value("5", "0", Operation.ADD))
    }
}
