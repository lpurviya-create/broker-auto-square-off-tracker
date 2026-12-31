package com.indiantrading.brokersquareofftracker.data.seed

import org.junit.Assert.*
import org.junit.Test

class SeedDataVerificationTest {

    @Test
    fun testRequiredBrokersPresent() {
        val brokers = SeedDataProvider.getBrokers()
        val brokerCodes = brokers.map { it.code }

        // Must include: m.Stock, Zerodha Kite, Angel One, Upstox, Groww, Dhan
        assertTrue(brokerCodes.contains("MSTOCK"))
        assertTrue(brokerCodes.contains("ZERODHA"))
        assertTrue(brokerCodes.contains("ANGEL_ONE"))
        assertTrue(brokerCodes.contains("UPSTOX"))
        assertTrue(brokerCodes.contains("GROWW"))
        assertTrue(brokerCodes.contains("DHAN"))
        assertTrue(brokerCodes.contains("ICICI_DIRECT"))
        assertTrue(brokerCodes.contains("KOTAK_SECURITIES"))

        // Check m.Stock buffer is approximately 5.83%
        val mStock = brokers.first { it.code == "MSTOCK" }
        assertEquals(5.83, mStock.circuitBufferPercentage, 0.05)
        assertEquals("03:15 PM", mStock.equityCutoffTime)
        assertEquals(50.0, mStock.autoSquareOffFeeInr, 0.01)

        // Check Zerodha Kite
        val zerodha = brokers.first { it.code == "ZERODHA" }
        assertEquals(2.50, zerodha.circuitBufferPercentage, 0.05)
        assertEquals("03:20 PM", zerodha.equityCutoffTime)
    }

    @Test
    fun testUserBenchmarkScenarioInDatabase() {
        val events = SeedDataProvider.getSquareOffEvents()
        
        // Find user's exact scenario: SUZLON short sold at 106, UC 120, m.Stock squared off at 113
        val suzlonEvent = events.firstOrNull { 
            it.stockSymbol == "SUZLON" && it.brokerCode == "MSTOCK" 
        }

        assertNotNull("User benchmark event for SUZLON and m.Stock must exist in database", suzlonEvent)
        assertEquals(106.00, suzlonEvent!!.sellingPrice, 0.01)
        assertEquals(120.00, suzlonEvent.upperCircuitPrice, 0.01)
        assertEquals(113.00, suzlonEvent.actualSquareOffPrice, 0.01)
        assertEquals(7.00, suzlonEvent.diffSellToSquareOffInr, 0.01)
        assertEquals(7.00, suzlonEvent.distanceSquareOffToUcInr, 0.01)
        assertEquals(5.83, suzlonEvent.distanceSquareOffToUcPercent, 0.05)
        assertTrue(suzlonEvent.verificationStatus.isOfficiallyVerified)
    }

    @Test
    fun testRMSPoliciesCompleteness() {
        val policies = SeedDataProvider.getRmsPolicies()
        assertTrue("Policies list should have comprehensive entries", policies.size >= 6)
        
        // Verify auction warning exists
        val auctionWarnings = policies.filter { it.auctionPenaltyWarning.isNotBlank() }
        assertTrue("At least one policy should detail auction penalty", auctionWarnings.isNotEmpty())
    }
}
