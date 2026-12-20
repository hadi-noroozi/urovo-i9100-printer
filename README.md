# KOZEN P3 Printer Test

A minimal Android app that tests the built-in thermal printer on the KOZEN P3 by printing the digit **1**.

## Build APK with GitHub Actions

1. Open the repository's **Actions** tab.
2. Select **Build KOZEN P3 Printer APK**.
3. Run the workflow (or wait for the push-triggered build).
4. Open the latest successful run.
5. Under **Artifacts**, download `kozen-p3-printer-debug`.
6. Extract the ZIP and install `app-debug.apk` on the KOZEN P3.

## Implementation

This project uses the KOZEN POI printer API, not the UROVO `android.device.PrinterManager` API:
- `com.pos.sdk.printer.POIPrinterManager`
- `com.pos.sdk.printer.models.TextPrintLine`
- `com.pos.sdk.printer.models.PrintLine`

The printer SDK JAR is downloaded during CI from the public KOZEN P3 sample project:
https://github.com/GarveyXiong/QuickStartKS/tree/Kozen

The sample project lists P3 among its supported terminals and demonstrates this exact POI printer API.

## Test

Open the app and tap **چاپ عدد ۱**. The app displays printer state and asynchronous print completion/errors.

A successful CI build only confirms compilation. Actual printer operation must be verified on the KOZEN P3 firmware.
