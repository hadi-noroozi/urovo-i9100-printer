# UROVO i9100 Printer Test

A minimal Android app to test the built-in UROVO POS thermal printer by printing the digit **1**.

## Build APK with GitHub Actions (no Android Studio required)

1. Open the repository's **Actions** tab.
2. Select **Build UROVO i9100 APK**.
3. If prompted, enable GitHub Actions for this repository.
4. Open the latest successful run.
5. Under **Artifacts**, download `urovo-i9100-printer-debug`.
6. Extract the ZIP and install `app-debug.apk` on the UROVO i9100.

A push to `master` or `main` also triggers the build automatically.

## What the test app does

- Opens `android.device.PrinterManager`.
- Checks printer status.
- Prints the digit `1` on the built-in printer.
- Displays the returned status or any runtime error.

## SDK source

The build downloads the official UROVO Android SDK sample repository and uses the SDK JAR referenced by its PrinterManager sample:
`Samples/PrinterManager/libs/platform_sdk_v4.1.0326.jar`.

## Important

This is a diagnostic first build. A successful APK build does not prove that the installed firmware exposes the same printer API at runtime. Test on the actual i9100 before connecting this app to the Harajineh receipt page.
