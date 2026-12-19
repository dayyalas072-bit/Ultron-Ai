# GitHub-ready Sky-Drive + SANTHOSH NEURON AI

## Build an Android APK using GitHub Actions (phone-friendly)
1. Upload/push the **contents** of this folder to your GitHub repository (the `.github/workflows/android-apk.yml` file must be included at repository root).
2. Open the repository on GitHub.
3. Tap **Actions** → **Build Sky-Drive Neuron AI APK**.
4. Tap **Run workflow** (or push a change under `android_app/` to trigger it).
5. Wait for the run to finish successfully.
6. Open the completed workflow run, scroll to **Artifacts**, and download `sky-drive-neuron-ai-debug-apk`.
7. Extract the artifact ZIP and install `app-debug.apk` on your Android phone. Allow installation from that source if Android asks.

## Android Studio build
Open `android_app/` as the Android Studio project. Use JDK 17 and Android SDK Platform 35. Build > Build APK(s).

## Run the Sky-Drive companion connection
The Android app is a companion client. It calls these endpoints on the Sky-Drive Node server:
- `GET /api/health`
- `GET /api/telemetry/latest`
- `POST /api/ai/analyze`
- `POST /api/ai/chat`

On a computer that can run the original Sky-Drive environment:
1. Install Node.js 18 or later.
2. In `multi_agent_architecture/`, run `npm install`.
3. Start the service with `npm start`. It listens on port 3000 on all network interfaces by default.
4. Ensure the phone and computer are on the same trusted Wi-Fi network; allow inbound TCP port 3000 in the computer firewall.
5. In the Android app, enter `http://COMPUTER_LAN_IP:3000` and tap **CONNECT / CHECK SERVER**.

## Important limits
- GitHub Actions compiles the Android app; it does **not** run CARLA or the Sky-Drive research simulation.
- The original CARLA/Python simulation and accident-video pipeline remain computer-side. They are not executable inside an Android APK.
- The current AI Advisor is deterministic rule-based telemetry analysis/chat, not a generative LLM. A full generative offline model, model weights, and Android inference runtime are not bundled.
- Speech output uses Android TextToSpeech. Speech recognition depends on the phone's installed speech service and may require internet depending on that service.
- The APK produced by GitHub Actions is a debug build, not a Play Store release-signed APK.

## Preserved source
The original Sky-Drive research source folders and their licenses are retained. See the root README and `AI_INTEGRATION_README.md` for project background.
