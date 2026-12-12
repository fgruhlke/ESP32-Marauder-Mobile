package com.marauder.mobile

import com.marauder.mobile.data.SecurityStrength
import com.marauder.mobile.data.wifiSecurity
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Pins the `sec` → label/strength mapping to the firmware's `WIFI_SECURITY_*`
 * constants (esp32_marauder/WiFiScan.h). If the firmware renumbers these, this
 * test should fail so the app mapping is updated in lock-step.
 */
class WifiSecurityTest {

    @Test
    fun `labels mirror the firmware WIFI_SECURITY constants`() {
        assertEquals("Open", wifiSecurity(0).label)
        assertEquals("WEP", wifiSecurity(1).label)
        assertEquals("WPA", wifiSecurity(2).label)
        assertEquals("WPA2", wifiSecurity(3).label)
        assertEquals("WPA3", wifiSecurity(4).label)
        assertEquals("WPA/WPA2", wifiSecurity(5).label)
        assertEquals("WPA2-EAP", wifiSecurity(6).label)
        assertEquals("WPA3-EAP", wifiSecurity(7).label)
        assertEquals("WAPI", wifiSecurity(8).label)
    }

    @Test
    fun `unknown code 255 falls back`() {
        assertEquals("?", wifiSecurity(255).label)
        assertEquals(SecurityStrength.UNKNOWN, wifiSecurity(255).strength)
        assertEquals(SecurityStrength.UNKNOWN, wifiSecurity(99).strength)
    }

    @Test
    fun `strength buckets flag the weak ones`() {
        assertEquals(SecurityStrength.OPEN, wifiSecurity(0).strength)   // Open
        assertEquals(SecurityStrength.WEAK, wifiSecurity(1).strength)   // WEP
        assertEquals(SecurityStrength.WEAK, wifiSecurity(2).strength)   // WPA
        assertEquals(SecurityStrength.WEAK, wifiSecurity(5).strength)   // WPA/WPA2 mixed
        assertEquals(SecurityStrength.OK, wifiSecurity(3).strength)     // WPA2
        assertEquals(SecurityStrength.STRONG, wifiSecurity(4).strength) // WPA3
        assertEquals(SecurityStrength.STRONG, wifiSecurity(7).strength) // WPA3-EAP
    }
}
