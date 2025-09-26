package com.example.expart

import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.ext.junit.rules.ActivityScenarioRule

import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Rule

import org.junit.Assert.*


@RunWith(AndroidJUnit4::class)
class ScenarioTest {

    @get:Rule
    val activityScenarioRule = ActivityScenarioRule(MainActivity::class.java)
s
    /**
     * QG-01 TestCase number 1
     */
    @Test
    fun caseNumber1() {
        val gamePage = GamePage(
            question = "What color is the sky?", choices = listOf(
            "blue", "green", "red", "yellow"
            )
        )

        gamePage.assertAskedQuestionState()

        gamePage.clickFirstChoice()
        gamePage.assertFirstChoiceMadeState()

        gamePage.clickCheck()
        gamePage.assertAnswerCheckedStateFirstIsCorrect()
    }

    /**
     * QGTC-02 TestCase number 2
     */

    @Test

    fun caseNumber2(){
        var gamePage = GamePage(
            question = "What color is the sky?", choices = listOf(
                "blue", "green", "red", "yellow"
            )
        )

        gamePage.assertAskedQuestionState()

        gamePage.clickFirstChoice()
        gamePage.assertFirstChoiceMadeState()

        gamePage.clickSecondChoice()
        gamePage.assertSecondChoiceMadeState()

        gamePage.clickCheck()
        gamePage.assertAnswerCheckedStateFirstIsCorrectSecondIsNot()

        gamePage.clickNext()


        gamePage = GamePage(
            question = "What color is the grass?", choices = listOf(
                "green", "blue", "yellow", "red"
            )
        )
        gamePage.assertAskedQuestionState()
    }
}