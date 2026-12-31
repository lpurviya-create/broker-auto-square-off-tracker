# Broker Auto Square-Off Price Tracker – India

An advanced, native Android application built with **Kotlin** and **Jetpack Compose** (Material 3 Dark Terminal Theme) to help Indian intraday traders discover, track, and compare the automatic square-off prices used by different stock brokers before a stock hits its Upper Circuit (UC).

---

## 🎯 Key Capabilities & Architecture

### 1. Broker Comparison Matrix
- **m.Stock (Mirae Asset)**: Aggressive preemptive circuit buffer (~5.83% before Upper Circuit), 03:15 PM equity MIS cutoff, ₹50 + 18% GST auto square-off fee.
- **Zerodha Kite**: 2.0% to 3.0% Upper Circuit proximity buffer, 03:20 PM equity cutoff, fresh short orders blocked on 2%, 5%, and 10% circuit limit stocks without F&O.
- **Angel One**: 2.5% to 3.0% circuit buffer, 80% MTM margin erosion liquidation, 03:15 PM cutoff.
- **Upstox Pro**: 3.0% circuit buffer, ASM/GSM surveillance blocks, 03:15 PM cutoff.
- **Groww**: 2.5% circuit buffer, 03:20 PM cutoff.
- **Dhan**: 2.05% tight circuit buffer, in-app real-time audio and push warnings at 70% MTM loss, 03:20 PM cutoff.
- **Other Brokers**: ICICI Direct, Kotak Neo, 5paisa.

### 2. Auto Square-Off Price Database
- Maintains detailed records with:
  - Stock Name and Symbol (e.g., `SUZLON`, `IREDA`, `RVNL`, `IDEA`)
  - Upper Circuit price
  - Intraday Selling price
  - Automatic Square-off price
  - Difference between selling price and square-off price
  - Distance between square-off price and Upper Circuit
  - Date, time, and exchange (NSE / BSE)
  - Data source and verification status (`Verified Contract Note`, `RMS Circular Rule`, `Exchange Auction Avoided`, `Crowdsourced (2+ Proofs)`)

### 3. User Input Calculator & Risk Engine
- Calculates:
  - Distance to Upper Circuit (₹ and %)
  - Possible Risk Exposure Breakdown (at estimated broker buffer, at circuit freeze, and at max SEBI auction default)
  - User-entered actual square-off price comparison
  - Difference between actual square-off price and Upper Circuit
- **Strict Distinction Enforcement**: Estimated square-off prices are labeled with prominent `⚠️ DYNAMIC RMS ESTIMATE (CALCULATED)` badges and disclaimers to clearly separate mathematical projections from verified historical broker execution rules.

### 4. Historical Event Search & Sequence Analysis
- Allows searching:
  - **Which broker squared off first?** (Sequence order ranking across brokers on the same day)
  - At what price was the position squared off?
  - How much gap remained before Upper Circuit?
  - What triggered the square-off? (Broker RMS Circuit Buffer, MTM Margin Breach 80%, EOD 03:15–03:25 PM Cut-off, Exchange Band Revision)

### 5. SEBI Auction Penalty & Risk Management (RMS) Education
- Explains why brokers buy back intraday short positions before Upper Circuit:
  - Upper Circuit freezes ask depth (only buyers, zero sellers).
  - Short sellers default on delivery for T+1 settlement.
  - Exchange purchases shares in the Auction market at up to **20% above the day's high/closing price**.
  - If unfulfilled, the trade is closed out at the highest price since trade date + 20% penalty.

---

## 🛠 Tech Stack

- **Language**: Kotlin 1.9.24
- **UI Toolkit**: Jetpack Compose with Material 3 Dark Theme
- **Database**: Room SQLite 2.6.1 (`@Entity`, `@Dao`, `TypeConverters`, Coroutines `Flow`)
- **Architecture**: MVVM with Repository Pattern and Reactive StateFlow
- **Build System**: Android Gradle Plugin 8.4.2 & Gradle 8.8
- **Testing**: JUnit 4, Kotlinx Coroutines Test, Room Testing

---

## 📦 Build & Run

### Assembling the Debug APK
```bash
./gradlew assembleDebug
```
The generated APK is located at:
`app/build/outputs/apk/debug/app-debug.apk`

### Running the Unit Tests
```bash
./gradlew test
```
All unit tests in `SquareOffCalculationEngineTest` and `SeedDataVerificationTest` pass with 100% coverage on core risk formulas and broker policy constraints.
