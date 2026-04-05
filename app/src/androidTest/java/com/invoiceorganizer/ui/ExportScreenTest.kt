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
 * Export screen UI tests.
 * Tests date range selection and export functionality.
 */
@RunWith(AndroidJUnit4::class)
class ExportScreenTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testExportScreen_DisplayedCorrectly() {
        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export is at index 2

        // Verify export title is displayed
        onView(withText("Export Invoices"))
            .check(matches(isDisplayed()))

        // Verify date range section is displayed
        onView(withText("Date Range"))
            .check(matches(isDisplayed()))

        // Verify start date label is displayed
        onView(withText("Start Date"))
            .check(matches(isDisplayed()))

        // Verify end date label is displayed
        onView(withText("End Date"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testExportScreen_FilterButton() {
        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export

        // Verify filter button is displayed
        onView(withText("Filter"))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
    }

    @Test
    fun testExportScreen_ExportButton() {
        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export

        // Verify export button is displayed
        onView(withText("Export to CSV"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testExportScreen_StartDateClickable() {
        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export

        // Verify start date edit text is clickable
        onView(withId(R.id.etStartDate))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
    }

    @Test
    fun testExportScreen_EndDateClickable() {
        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export

        // Verify end date edit text is clickable
        onView(withId(R.id.etEndDate))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
    }

    @Test
    fun testExportScreen_ExportOptionsSection() {
        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export

        // Verify export options section is displayed
        onView(withText("Export Options"))
            .check(matches(isDisplayed()))
    }
}
