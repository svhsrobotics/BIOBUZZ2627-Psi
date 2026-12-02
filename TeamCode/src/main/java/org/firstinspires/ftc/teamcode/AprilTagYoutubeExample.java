package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.teamcode.components.AprilTagDetections;
@Autonomous
public class AprilTagYoutubeExample extends OpMode {
    AprilTagDetections aprilTagWebcam  = new AprilTagDetections();

    @Override
    public void init() {
        aprilTagWebcam.init(hardwareMap,telemetry);
    }

    @Override
    public void loop() {

        aprilTagWebcam.update();
        AprilTagDetection id20 = aprilTagWebcam.getTagBySpecificId(20);
        //telemetry.addData("id20 String",id20.toString());
    }
}
