package com.example.calculator

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Тесты интерфейса: нажимают кнопки на экране так же, как человек.
 * Нужен эмулятор или телефон.
 */
@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Before
    fun openScreen() {
        ActivityScenario.launch(MainActivity::class.java)
    }

    private fun enter(first: String, second: String) {
        onView(withId(R.id.arg1)).perform(clearText(), typeText(first), closeSoftKeyboard())
        onView(withId(R.id.arg2)).perform(clearText(), typeText(second), closeSoftKeyboard())
    }

    @Test
    fun кнопка_плюс_показывает_сумму() {
        enter("12", "30")
        onView(withId(R.id.add)).perform(click())
        onView(withId(R.id.answer)).check(matches(withText("42")))
    }

    @Test
    fun кнопка_деления_сообщает_о_нуле() {
        enter("8", "0")
        onView(withId(R.id.divide)).perform(click())
        onView(withId(R.id.answer)).check(matches(withText("Div by zero")))
    }

    @Test
    fun пустое_поле_даёт_сообщение_об_ошибке() {
        enter("", "5")
        onView(withId(R.id.mul)).perform(click())
        onView(withId(R.id.answer)).check(matches(withText("Input Error")))
    }
}
