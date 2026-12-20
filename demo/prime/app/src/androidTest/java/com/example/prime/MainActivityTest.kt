package com.example.prime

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

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Before
    fun openScreen() {
        ActivityScenario.launch(MainActivity::class.java)
    }

    private fun check(input: String) {
        onView(withId(R.id.editText)).perform(clearText(), typeText(input), closeSoftKeyboard())
        onView(withId(R.id.checkBtn)).perform(click())
    }

    @Test
    fun простое_число_подтверждается() {
        check("13")
        onView(withId(R.id.answer)).check(matches(withText("prime")))
    }

    @Test
    fun составное_число_отклоняется() {
        check("12")
        onView(withId(R.id.answer)).check(matches(withText("not prime")))
    }

    @Test
    fun пустое_поле_даёт_ошибку() {
        check("")
        onView(withId(R.id.answer)).check(matches(withText("error")))
    }
}
