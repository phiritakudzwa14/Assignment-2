# S69558671 — Split the Bill

This is a complete, ready-to-run Android Studio project. No copy-pasting between files needed.

## Build the APK online (no Android Studio install needed)
This project includes a GitHub Actions workflow (`.github/workflows/build.yml`) that builds the debug APK for you in the cloud.

1. Create a free account at github.com if you don't have one.
2. Create a new **public or private repository** (e.g. `S69558671-splitbill`).
3. Upload this entire `S69558671` folder's contents into that repo (drag-and-drop on the repo's "Add file → Upload files" page works fine, or use `git push` if you're comfortable with git).
4. Go to the **Actions** tab of your repo. A workflow run should start automatically (or click "Run workflow" if not).
5. Wait for it to go green (a few minutes).
6. Click into the completed run → scroll to **Artifacts** → download `app-debug-apk`. Unzip it to get `app-debug.apk`.

That APK is exactly what "Build → Build APK(s)" in Android Studio would have produced — use it in your submission ZIP as normal.

## To run it locally instead
1. Open Android Studio.
2. **File → Open** → select the `S69558671` folder (the one containing `settings.gradle`) — not "New Project".
3. Let Gradle sync (first time may take a few minutes, and it may prompt you to create/update the Gradle wrapper — accept that).
4. Click **Run ▶** with an emulator or device connected.

The app: welcome screen → "Split the Bill" button → enter bill amount, number of people, pick service quality → Calculate → shows the 18% tip and each person's share in Rand. Exit buttons on both screens close the app.

## What satisfies the assignment spec
- App/package name: `S69558671`
- Student number + purpose comment before imports in every `.java` file
- No splash screen — first screen is the actual welcome screen
- Properly labelled widgets (`etBillAmount`, `btnCalculate`, etc.)
- OO + inheritance: `RestaurantBill extends Bill`
- Arrays: `shares[]` in `MainActivity2.calculateSplit()`
- String manipulation: Rand-formatted output via `String.format`
- Spinner + string-array resource for service quality
- Unique icon: included as a vector drawable (`ic_bill_logo.xml`, launcher icon `ic_launcher_background/foreground.xml`) — no external download needed
- EXIT button on both screens

## Final packaging for submission (per TUT102 Part 2)
1. In Android Studio: **Build → Build Bundle(s) / APK(s) → Build APK(s)**. The `.apk` will appear in `app/build/outputs/apk/debug/`.
2. Create a folder on your desktop called `69558671_a1`.
3. Copy into it (COPY, not move):
   - the `.apk` file
   - `MainActivity.java` and `MainActivity2.java` (from `app/src/main/java/com/unisa/s69558671/splitbill/`)
4. Right-click the folder → Send to → Compressed (zipped) folder.
5. Open the ZIP and confirm both files are there and extractable.
6. Upload the ZIP: myUNISA → ICT2612 → Assignments → Assignment 02.

Due today (06 July 2026) — don't leave the zip check for the last minute.
