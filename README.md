# Serenity House Fire TV App

This Android app wraps the current one-screen Serenity House dashboard in a full-screen WebView. The dashboard is bundled into the APK, so it opens without an internet connection.

## What it does
- Adds a **Serenity House** icon to the Fire TV app list.
- Opens directly to the dashboard when selected.
- The remote's **Home** button stays the normal Fire TV Home button.
- **Back** exits the app.
- The on-screen **Edit** page saves only on this TV, not across other TVs.
- It does **not** auto-launch at power-on.

## Build APK in GitHub (free)
1. Create a GitHub repository and upload the **contents** of this project folder, preserving folders (including `.github/workflows`).
2. Open the repo's **Actions** tab, select **Build Fire TV APK**, then **Run workflow**. You may need to enable GitHub Actions for the repository.
3. When the build finishes, click the `Serenity-House-Fire-TV-APK` artifact to download its ZIP. Extract `app-debug.apk`.
4. Transfer the APK to your Fire TV using your preferred sideloading method and approve installation from that source in Fire TV settings.
5. Open **Serenity House** from the Fire TV's Apps screen.

Or open this project in Android Studio, install Android SDK API 35 and JDK 17, then run **Build > Build APK(s)**.

**Important:** This version is a local prototype; editing on a laptop or phone will not synchronize updates to TVs. Before distributing publicly, add a protected shared editor and network data source.
