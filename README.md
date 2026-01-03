🤖 FTC AI Ball Tracker

Elite Autonomous Vision System • TensorFlow Lite • Java








⚡ Limelight-style tracking, powered by on-device AI.

🧠 Detection Accuracy
pie title AI Ball Detection
  "Correct" : 92
  "False Positive" : 5
  "Missed" : 3


Test: Indoor FTC field • REV USB Cam • 300+ frames

🚀 Performance (Control Hub)
bar
  title FPS vs Model Type
  x-axis Model
  y-axis FPS
  "INT8 TFLite" : 22
  "FP16 TFLite" : 14

🧩 System Architecture
flowchart LR
  Camera -->|Frames| TFLite
  TFLite -->|BBox + Score| JavaLogic
  JavaLogic -->|PID| Motors

⚙️ Core Logic
Detect → Center → Steer → Drive → Stop
No target → Slow rotate & search

🛠 Tech Stack

Java (FTC SDK 9.x+)

TensorFlow Lite (INT8)

VisionPortal

REV / Logitech USB Camera

📂 Structure
TeamCode/
 ├── AI_Ball_Auto.java
 └── assets/
     ├── ball_model.tflite
     └── labels.txt

🎛 Tunables
KP = 0.003        // steering sensitivity
FORWARD = 0.3     // drive speed
STOP_AREA = 20000 // stop threshold

✅ FTC Compliance

✔ AI allowed (offline)

✔ On-device inference

✖ Internet

✖ External processors

🏁 Roadmap

PID (I/D) + Odometry

Multi-object priority

OpenCV + AI hybrid fallback

Auto-calibration (lighting)

📜 License

MIT — use, modify, win 🏆
