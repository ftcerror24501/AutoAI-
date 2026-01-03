package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.tfod.Recognition;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.tfod.TfodProcessor;

import java.util.List;

@Autonomous(name = "AI_Ball_Auto", group = "AI")
public class AI_Ball_Auto extends LinearOpMode {

    // 🔧 Motorlar
    DcMotor leftMotor;
    DcMotor rightMotor;

    // 👁️ Vision
    VisionPortal visionPortal;
    TfodProcessor tfod;

    // ⚙️ Ayarlar
    static final double KP = 0.003;     // dönüş hassasiyeti
    static final double FORWARD = 0.3;  // ileri hız
    static final double STOP_AREA = 20000; // topa ulaştı sınırı

    @Override
    public void runOpMode() {

        // 🧱 Motor setup
        leftMotor  = hardwareMap.get(DcMotor.class, "leftMotor");
        rightMotor = hardwareMap.get(DcMotor.class, "rightMotor");

        leftMotor.setDirection(DcMotor.Direction.REVERSE);

        initTfod();
        initVision();

        telemetry.addLine("AI hazır");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {

            List<Recognition> recognitions = tfod.getRecognitions();

            if (!recognitions.isEmpty()) {

                Recognition ball = recognitions.get(0);

                // 🎯 Top merkezi
                double centerX = (ball.getLeft() + ball.getRight()) / 2.0;
                double imageCenter = ball.getImageWidth() / 2.0;

                double error = centerX - imageCenter;
                double turn = error * KP;

                // 📏 Mesafe (alan)
                double area = ball.getWidth() * ball.getHeight();

                telemetry.addData("Top bulundu", true);
                telemetry.addData("X Hatası", error);
                telemetry.addData("Alan", area);

                if (area < STOP_AREA) {
                    leftMotor.setPower(FORWARD - turn);
                    rightMotor.setPower(FORWARD + turn);
                } else {
                    // 🛑 Topa ulaştı
                    leftMotor.setPower(0);
                    rightMotor.setPower(0);
                    telemetry.addLine("TOPA ULASILDI");
                }

            } else {
                // 🔄 Top yok → yavaş dön
                leftMotor.setPower(-0.2);
                rightMotor.setPower(0.2);
                telemetry.addLine("Top aranıyor");
            }

            telemetry.update();
        }

        visionPortal.close();
    }

    // 🧠 TensorFlow init
    private void initTfod() {
        tfod = new TfodProcessor.Builder()
                .setModelAssetName("ball_model.tflite")
                .setModelLabels(new String[]{"ball"})
                .setIsModelTensorFlow2(true)
                .setIsModelQuantized(true)
                .build();
    }

    // 📷 Kamera init
    private void initVision() {
        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(tfod)
                .build();
    }
}
