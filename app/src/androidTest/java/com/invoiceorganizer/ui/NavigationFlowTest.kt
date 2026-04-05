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
 * Navigation flow tests for the app.
 * Tests navigation between main screens via bottom navigation.
 */
@RunWith(AndroidJUnit4::class)
class NavigationFlowTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun testNavigation_InvoicesToCamera() {
        // Start on Invoices tab (default)
        onView(withContentDescription("Invoices"))
            .check(matches(isDisplayed()))

        // Navigate to Camera tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(1)) // Camera is at index 1

        // Verify camera is displayed
        onView(withContentDescription("Camera"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testNavigation_InvoicesToExport() {
        // Start on Invoices tab (default)
        onView(withContentDescription("Invoices"))
            .check(matches(isDisplayed()))

        // Navigate to Export tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(2)) // Export is at index 2

        // Verify export screen title is displayed
        onView(withText("Export Invoices"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testNavigation_InvoicesToSettings() {
        // Start on Invoices tab (default)
        onView(withContentDescription("Invoices"))
            .check(matches(isDisplayed()))

        // Navigate to Settings tab
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(3)) // Settings is at index 3

        // Verify settings screen title is displayed
        onView(withText("Settings"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testNavigation_CameraBackToInvoices() {
        // Navigate to Camera first
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(1)) // Camera

        // Navigate back to Invoices
        Espresso.openActionBarOverflowOrOptionsMenu(activityRule.activity.applicationContext)
        onView(withId(R.id.bottom_navigation))
            .perform(BottomNavigationViewActions.selectItem(0)) // Invoices

        // Verify invoices screen is displayed
        onView(withContentDescription("Invoices"))
            .check(matches(isDisplayed()))
    }

    @Test
    fun testBottomNavigation_HasFourItems() {
        // Verify all four navigation items are present
        onView(withContentDescription("Invoices"))
            .check(matches(isDisplayed()))
        
        onView(withContentDescription("Camera"))
            .check(matches(isDisplayed()))
        
        onView(withContentDescription("Export"))
            .check(matches(isDisplayed()))
        
        onView(withContentDescription("Settings"))
            .check(matches(isDisplayed()))
    }
}
