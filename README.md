# Sky-Drive + SANTHOSH NEURON AI Android Companion

This folder is an Android Studio companion app for the original Sky-Drive research project. It does not replace or remove the original CARLA, VR, multi-agent, HAIM-DRL references, VLM-RL references, or accident replay source.

## Build Android APK
- Android Studio with JDK 17 and Android SDK Platform 35.
- Open this `android_app` folder in Android Studio and allow Gradle sync.
- Build > Build Bundle(s) / APK(s) > Build APK(s).
- The app uses a local-network HTTP endpoint. It does not need a paid API key.

## Run Sky-Drive server with AI endpoints
On the computer where the Sky-Drive multi-agent server will run:
1. Install Node.js 14+.
2. `cd multi_agent_architecture`
3. `npm install`
4. `node server_socket.js`
5. If binding to a LAN interface is needed, set `HOST=0.0.0.0 PORT=3000` before starting. Ensure firewall permits TCP 3000 on the trusted LAN only.
6. Connect the Android app to `http://COMPUTER_LAN_IP:3000`.

New endpoints:
- `GET /api/health`
- `GET /api/telemetry/latest`
- `POST /api/ai/analyze` with optional telemetry JSON
- `POST /api/ai/chat` with `{ "message": "analyze safety" }`

The advisor is offline and deterministic/rule-based: collision/safety flag, TTC thresholds and lane departure indicators. It is not a generative LLM, not a certified autonomous driving controller, and must not control real vehicles. It can only analyze fields actually sent by the CARLA client; check your client telemetry schema before relying on a field.

## Original Sky-Drive requirements remain separate
The root README recommends Ubuntu 20.04, Python 3.7+ and CARLA 0.9.13 for VR/multi-agent support. The accident video replay subproject separately documents CARLA 0.9.15, Python 3.10 and a CUDA/PyTorch stack. The Android APK is a companion dashboard; CARLA simulation and original Python training/replay workloads still run on a suitable computer, not on the phone.

## AI model limitation
No LLM weights/runtime are bundled. This update adds a functional local rule-based AI advisor service and Android client. Adding a generative offline model requires choosing a model/runtime and verifying its device/server hardware and license.
