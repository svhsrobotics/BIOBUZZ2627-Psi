package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.teamcode.components.AprilTagDetections;

import java.util.List;

@Autonomous
public class AprilTagYoutubeExample extends OpMode {
    int tag2look4 = 20;
    AprilTagDetections aprilTagWebcam  = new AprilTagDetections();

    @Override
    public void init() {
        aprilTagWebcam.init(hardwareMap,telemetry);
    }

    @Override
    public void loop() {

        aprilTagWebcam.update();
        if (aprilTagWebcam!=null)
        {
            List id20 = aprilTagWebcam.getDetectedTags();

            for (Object tag : id20) {
                telemetry.addData("id20 String",tag.toString());
            }
        }

    }
}
