package org.firstinspires.ftc.teamcode;

import android.graphics.Canvas;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.hardware.camera.Camera;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.internal.camera.CameraState;
import org.firstinspires.ftc.robotcore.internal.camera.calibration.CameraCalibration;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagLibrary;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import org.opencv.core.Mat;

import java.io.PrintStream;
import java.nio.channels.ClosedByInterruptException;
import java.util.ArrayList;

@TeleOp
public class AprilTagsTest extends LinearOpMode {

    public void runOpMode() throws InterruptedException {
        AprilTagProcessor April = new AprilTagProcessor.Builder().build();
        WebcamName Webcam = hardwareMap.get(WebcamName.class, "Webcam 1");
        VisionPortal myVisionPortal;

        // Create a VisionPortal, with the specified camera and AprilTag processor, and assign it to a variable.
        myVisionPortal = VisionPortal.easyCreateWithDefaults(Webcam, April);
        //myVisionPortal.setActiveCamera(Webcam);

        myVisionPortal.resumeLiveView();
       myVisionPortal.resumeStreaming();

        waitForStart();
        while (opModeIsActive()) {

             April.getFreshDetections();
            //myVisionPortal.resumeLiveView();
            //myVisionPortal.resumeStreaming();




        }
    }
}
