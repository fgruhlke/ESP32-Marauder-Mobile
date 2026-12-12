package com.marauder.mobile.data

/**
 * Human-readable WiFi security for an access point's `sec` code.
 *
 * The firmware fills `AccessPoint.sec` from `WiFiScan::getSecurityType()`, which
 * parses the beacon's RSN/WPA information elements into Marauder's own
 * `WIFI_SECURITY_*` constants (see `WiFiScan.h`) — NOT the ESP-IDF
 * `wifi_auth_mode_t` enum. The mapping below mirrors those constants exactly, so
 * the labels match what the device shows on its own screen.
 */
enum class SecurityStrength {
    /** No encryption at all. */
    OPEN,

    /** Broken or legacy (WEP, bare WPA, WPA/WPA2 mixed — a downgrade path). */
    WEAK,

    /** Current baseline (WPA2 and its enterprise/WAPI peers). */
    OK,

    /** Modern (WPA3). */
    STRONG,

    /** Code the firmware didn't recognise. */
    UNKNOWN,
}

data class WifiSecurity(val label: String, val strength: SecurityStrength)

/** Map a firmware `sec` code to a display label + strength bucket. */
fun wifiSecurity(sec: Int): WifiSecurity = when (sec) {
    0 -> WifiSecurity("Open", SecurityStrength.OPEN)                 // WIFI_SECURITY_OPEN
    1 -> WifiSecurity("WEP", SecurityStrength.WEAK)                  // WIFI_SECURITY_WEP
    2 -> WifiSecurity("WPA", SecurityStrength.WEAK)                  // WIFI_SECURITY_WPA
    3 -> WifiSecurity("WPA2", SecurityStrength.OK)                   // WIFI_SECURITY_WPA2
    4 -> WifiSecurity("WPA3", SecurityStrength.STRONG)              // WIFI_SECURITY_WPA3
    5 -> WifiSecurity("WPA/WPA2", SecurityStrength.WEAK)            // WIFI_SECURITY_WPA_WPA2_MIXED
    6 -> WifiSecurity("WPA2-EAP", SecurityStrength.OK)             // WIFI_SECURITY_WPA2_ENTERPRISE
    7 -> WifiSecurity("WPA3-EAP", SecurityStrength.STRONG)         // WIFI_SECURITY_WPA3_ENTERPRISE
    8 -> WifiSecurity("WAPI", SecurityStrength.OK)                  // WIFI_SECURITY_WAPI
    else -> WifiSecurity("?", SecurityStrength.UNKNOWN)             // WIFI_SECURITY_UNKNOWN (255) / anything else
}
