package com.invoiceorganizer.ui

import androidx.test.espresso.Espresso
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.BottomNavigationViewActions.selectItem
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.invoiceorganizer.R
import com.invoiceorganizer.ui.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Settings screen UI tests.
 * Tests settings controls and their interactions.
 */
@RunWith(AndroidJUnit4::class)
class SettingsScreenTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testSettingsScreen_DisplayedCorrectly() {
        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings is at index 3

        // Verify settings title is displayed
        onView(withText("Settings"))
            .check(matches(isDisplayed()))

        // Verify camera settings section is displayed
        onView(withText("Camera Settings"))
            .check(matches(isDisplayed()))

        // Verify OCR settings section is displayed
        onView(withText("OCR Settings"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testSettingsScreen_CameraResolutionSpinner() {
        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings

        // Verify camera resolution label is displayed
        onView(withText("Camera Resolution"))
            .check(matches(isDisplayed()))

        // Verify spinner is displayed
        onView(withId(R.id.spinnerCameraResolution))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testSettingsScreen_BatchModeSwitch() {
        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings

        // Verify batch mode label is displayed
        onView(withText("Batch Mode"))
            .check(matches(isDisplayed()))

        // Verify switch is displayed
        onView(withId(R.id.switchBatchMode))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testSettingsScreen_AutoSaveSwitch() {
        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings

        // Verify auto-save label is displayed
        onView(withText("Auto-save after Preview"))
            .check(matches(isDisplayed()))

        // Verify switch is displayed
        onView(withId(R.id.switchAutoSave))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testSettingsScreen_OcrLanguageSpinner() {
        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings

        // Verify OCR language label is displayed
        onView(withText("OCR Language"))
            .check(matches(isDisplayed()))

        // Verify spinner is displayed
        onView(withId(R.id.spinnerOcrLanguage))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testSettingsScreen_AboutButton() {
        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings

        // Verify about button is displayed
        onView(withText("About"))
            .check(matches(isDisplayed()))
            .perform(click())

        // Verify about dialog is shown (title)
        onView(withText("About"))
            .inRoot(androidx.test.espresso.matcher.ViewMatchers.isDialog())
            .check(matches(isDisplayed()))
    }
}
