🤖 FTC AI Ball Tracking Autonomous

(TensorFlow Lite + Java)

🇬🇧 English
📌 Overview

This project is an FTC Autonomous program that uses Artificial Intelligence (TensorFlow Lite) to detect a ball using camera images and automatically drive the robot toward it.

It is similar to Limelight, but fully implemented in FTC Java SDK and runs directly on the Control Hub / Robot Controller phone.

🎯 Features

✅ AI-based ball detection using images

✅ Fully legal for FTC competitions

✅ Written in Java

✅ Uses TensorFlow Lite Object Detection

✅ Automatic robot movement toward the ball

✅ Beginner-friendly & competition-ready

🧠 How It Works

Camera captures live image

TensorFlow Lite model detects the ball

Ball position (X, width, height) is calculated

Java code computes steering error

Motors automatically adjust direction

Robot stops when close enough

📷 Hardware Requirements

FTC Control Hub or Robot Controller Phone

USB Webcam (REV / Logitech C270, C920)

2 DC Motors (differential drive)

🧩 Software Requirements

FTC SDK 9.x+

Android Studio

TensorFlow Lite model (.tflite)

📂 Project Structure
TeamCode/
 └── src/main/
     ├── java/org/firstinspires/ftc/teamcode/
     │   └── AI_Ball_Auto.java
     └── assets/
         ├── ball_model.tflite
         └── labels.txt

🧠 AI Model

Trained using ball images

Single label: ball

Exported as TensorFlow Lite (INT8 recommended)

You can train it using:

Roboflow

Teachable Machine

⚙️ Key Parameters
KP = 0.003        // Turning sensitivity
FORWARD = 0.3     // Forward speed
STOP_AREA = 20000 // Stop distance threshold

🚦 Autonomous Logic
If ball is detected:
    Turn toward the ball
    Drive forward
    Stop when close
Else:
    Slowly rotate to search

⚠️ FTC Rules Compliance

✅ AI allowed

✅ Offline models allowed

❌ Internet usage NOT allowed

❌ External processors NOT allowed

📈 Future Improvements

PID controller

Odometry integration

Multiple object selection

Ball color + AI hybrid detection

📜 License

MIT License – free to use, modify, and share.

🇹🇷 Türkçe
📌 Genel Bakış

Bu proje, FTC Autonomous için geliştirilmiş, kamera görüntüsünden top tanıyan ve robota otomatik olarak topa gitme yeteneği kazandıran bir Yapay Zekâ (TensorFlow Lite) sistemidir.

Limelight benzeri, ancak tamamen FTC Java SDK ile yazılmıştır ve Control Hub üzerinde çalışır.

🎯 Özellikler

✅ Fotoğrafla AI top tanıma

✅ FTC kurallarına tam uyumlu

✅ Java ile yazılmıştır

✅ TensorFlow Lite Object Detection

✅ Otomatik yönlenme ve ilerleme

✅ Eğitim + yarış için uygun

🧠 Nasıl Çalışır?

Kamera görüntü alır

AI model topu tanır

Topun konumu hesaplanır

Java kodu dönüş hatasını bulur

Motorlar otomatik ayarlanır

Topa yaklaşınca robot durur

📷 Gerekli Donanım

FTC Control Hub / RC Phone

USB Kamera (REV / Logitech)

2 DC motorlu sürüş sistemi

🧩 Gerekli Yazılım

FTC SDK 9.x+

Android Studio

.tflite AI modeli

📂 Dosya Yapısı
TeamCode/
 └── src/main/
     ├── java/.../AI_Ball_Auto.java
     └── assets/
         ├── ball_model.tflite
         └── labels.txt

🧠 AI Model Bilgisi

Top fotoğraflarıyla eğitilmiştir

Etiket: ball

TensorFlow Lite formatındadır

⚙️ Ayarlanabilir Değerler
KP = 0.003        // Dönüş hassasiyeti
FORWARD = 0.3     // İleri hız
STOP_AREA = 20000 // Topa ulaştı mesafesi

🚦 Autonomous Mantığı
Top görülürse:
    Yönünü düzelt
    İleri git
    Yaklaşınca dur
Top yoksa:
    Yavaşça dön ve ara

⚠️ FTC Kuralları

✔ Yapay zekâ serbest

✔ Offline model serbest

✖ İnternet yasak

✖ Harici bilgisayar yasak

📈 Geliştirilebilir

PID kontrol

Odometri

Çoklu top seçimi

OpenCV + AI hibrit sistem

📜 Lisans

MIT – Serbest kullanım ve geliştirme.

🚀 İstersen Sonraki Adımlar

✔ Kod içi yorumları daha detaylı yapabilirim

✔ PID versiyonunu ekleyebilirim

✔ Roboflow eğitim ayarlarını README’ye koyabilirim

✔ OpenCV yedek sistemi ekleyebilirim

Hangisini istiyorsun, GitHub repo’yu tam yarışlık yapalım 💪🤖
