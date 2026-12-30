# KFS PRO PRIMECHARTS — Android starter

This is the initial Android app shell for KFS PRO PRIMECHARTS.

## Current build contents
- Android app ID: `com.kfs.primecharts`
- XAUUSD demo screen
- Timeframe selector: 1M, 5M, 15M, 30M, 1H, 4H
- Demo candlestick-style chart (sample values only)
- SMC, FVG, Liquidity and Order Block UI toggles
- Signal panel currently displays WAIT; it does not generate real trading signals

## Build an APK with Android Studio
1. Open this folder in Android Studio.
2. Install JDK 17 and Android SDK Platform 35 when prompted.
3. Wait for Gradle sync to finish.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. The debug APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## Build APK in GitHub Actions
1. Create a new GitHub repository and upload the contents of this folder to its `main` branch.
2. Open the repository's **Actions** tab.
3. Select **Build KFS PRO PRIMECHARTS APK** and press **Run workflow** (or push a commit to `main`).
4. Open the completed workflow run and download the `KFS-PRO-PRIMECHARTS-debug-apk` artifact.

## Important limitations
- The chart is demo-only. No live broker/market feed is connected.
- PrimeCharts API access has not been supplied or verified.
- The uploaded Pine Script logic has not yet been fully ported to Kotlin. The app does not provide live BUY/SELL, Entry, SL or TP signals.
- Do not use this demo build for trading decisions.
