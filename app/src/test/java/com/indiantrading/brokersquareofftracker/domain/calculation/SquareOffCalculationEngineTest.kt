package com.indiantrading.brokersquareofftracker.domain.calculation

import com.indiantrading.brokersquareofftracker.data.seed.SeedDataProvider
import org.junit.Assert.*
import org.junit.Test

class SquareOffCalculationEngineTest {

    private val brokers = SeedDataProvider.getBrokers()
    private val mStock = brokers.first { it.code == "MSTOCK" }
    private val zerodha = brokers.first { it.code == "ZERODHA" }
    private val dhan = brokers.first { it.code == "DHAN" }

    @Test
    fun testUserScenario_mStock_suzlonCalculation() {
        // User scenario: Selling at ₹106, Upper Circuit ₹120, m.Stock buffer ~5.83%
        val result = SquareOffCalculationEngine.calculate(
            stockSymbol = "SUZLON",
            sellingPrice = 106.00,
            upperCircuitPrice = 120.00,
            broker = mStock,
            quantity = 100,
            userActualSquareOffPrice = 113.00
        )

        // Distance from sell price to Upper Circuit: 120 - 106 = 14
        assertEquals(14.00, result.distanceToUcInr, 0.01)
        assertEquals(11.67, result.distanceToUcPercent, 0.05)

        // Estimated square-off: 120 - (120 * 0.0583) = 120 - 7.00 = 113.00
        assertEquals(113.00, result.estimatedSquareOffPrice, 0.1)

        // Estimated loss per share: 113.00 - 106.00 = 7.00
        assertEquals(7.00, result.estimatedLossPerShareInr, 0.1)
        assertEquals(700.00, result.estimatedTotalLossInr, 10.0)

        // User actual comparison: Actual was 113.00, gap to UC should be 120 - 113 = 7.00
        assertNotNull(result.diffActualToUcInr)
        assertEquals(7.00, result.diffActualToUcInr!!, 0.01)
        assertEquals(5.83, result.diffActualToUcPercent!!, 0.05)
        assertEquals(700.00, result.actualTotalLossInr!!, 1.0)

        // Strict constraint verification: Is flagged as estimated rule
        assertTrue(result.isEstimatedRule)
        assertTrue(result.classificationLabel.contains("DYNAMIC RMS ESTIMATE"))
        assertTrue(result.disclaimer.contains("estimated square-off price"))
    }

    @Test
    fun testZerodhaCircuitBufferComparison() {
        // Zerodha has ~2.5% buffer
        val result = SquareOffCalculationEngine.calculate(
            stockSymbol = "SUZLON",
            sellingPrice = 106.00,
            upperCircuitPrice = 120.00,
            broker = zerodha,
            quantity = 100
        )

        // 120 - (120 * 0.025) = 120 - 3.00 = 117.00
        assertEquals(117.00, result.estimatedSquareOffPrice, 0.1)
        assertEquals(11.00, result.estimatedLossPerShareInr, 0.1)

        // Auction Penalty test: 120 * 1.20 = 144.00
        assertEquals(144.00, result.maxAuctionEstimatedPrice, 0.01)
        // Auction loss per share: 144 - 106 = 38.00
        assertEquals(38.00, result.auctionPenaltyExposurePerShare, 0.01)
        assertEquals(3800.00, result.totalAuctionRiskExposureInr, 1.0)
    }

    @Test(expected = IllegalArgumentException::class)
    fun testInvalidUpperCircuit_throwsException() {
        // Upper Circuit lower than selling price should fail
        SquareOffCalculationEngine.calculate(
            stockSymbol = "INVALID",
            sellingPrice = 120.00,
            upperCircuitPrice = 100.00,
            broker = mStock
        )
    }

    @Test
    fun testDhanTightBufferCalculation() {
        // Dhan has ~2.05% buffer
        val result = SquareOffCalculationEngine.calculate(
            stockSymbol = "NHPC",
            sellingPrice = 90.00,
            upperCircuitPrice = 100.00,
            broker = dhan,
            quantity = 50
        )

        // 100 - (100 * 0.0205) = 97.95
        assertEquals(97.95, result.estimatedSquareOffPrice, 0.1)
        assertEquals(10.00, result.distanceToUcInr, 0.01)
    }
}
