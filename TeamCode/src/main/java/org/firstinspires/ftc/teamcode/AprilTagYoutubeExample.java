package org.firstinspires.ftc.teamcode;

import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.robotcore.internal.usb.VendorProductSerialNumber;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.teamcode.components.AprilTagDetections;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;

import java.util.List;
import java.util.Vector;

@TeleOp
public class AprilTagYoutubeExample extends LinearOpMode {
    int tag2look4 = 20;
    AprilTagDetections aprilTagWebcam = new AprilTagDetections();



    public void runOpMode() {
        aprilTagWebcam.init(hardwareMap, telemetry);
        DcMotor leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        DcMotor leftBack = hardwareMap.get(DcMotor.class, "leftFront");
        DcMotor rightfront = hardwareMap.get(DcMotor.class, "rightFront");
        DcMotor rightBack = hardwareMap.get(DcMotor.class, "rightFront");
       // DcMotor shoooterA = hardwareMap.get(DcMotor.class, "shooterA");
       // DcMotor shoooterB = hardwareMap.get(DcMotor.class, "shooterB");
       // DcMotor Intake = hardwareMap.get(DcMotor.class, "Intake");


        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBack.setDirection(DcMotorSimple.Direction.REVERSE);
        rightfront.setDirection(DcMotorSimple.Direction.FORWARD);
        rightBack.setDirection(DcMotorSimple.Direction.FORWARD);
       // shoooterA.setDirection(DcMotorSimple.Direction.FORWARD);
        //shoooterB.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();
        while (opModeIsActive()) {

            aprilTagWebcam.update();
            if (aprilTagWebcam != null) {
                List id20 = aprilTagWebcam.getDetectedTags();

                for (Object tag : id20) {
                    AprilTagDetection tag2 = (AprilTagDetection) tag;
                    AprilTagPoseFtc pos = tag2.ftcPose;
                    if (pos != null) {
                        telemetry.addData("pos", pos.x);
                    }

                    telemetry.update();
                }
            }

            double yStick = -gamepad1.left_stick_y;
            double x = gamepad1.left_stick_x;
            double rx = gamepad1.right_stick_x;
            double speed = gamepad1.y ? 1 : 1;
            double speed2 = Math.max(Math.abs(yStick) + Math.abs(x) + Math.abs(rx), 1);

            leftFront.setPower(speed * (yStick + x + rx) / speed2);
            leftBack.setPower(speed * (yStick - x + rx) / speed2);
            rightfront.setPower(speed * (yStick - x - rx) / speed2);
            rightBack.setPower(speed * (yStick + x - rx) / speed2);

            // Shooter control using triggers not letter buttons
            if (gamepad1.right_trigger > 0) {
                double shooterPower = gamepad1.right_trigger * 1;
               // shoooterA.setPower(shooterPower);
                //shoooterB.setPower(shooterPower);
            } else if (gamepad1.left_trigger > 0) {
                double shooterPower = -gamepad1.left_trigger * 1;
               // shoooterA.setPower(shooterPower);
                //shoooterB.setPower(shooterPower);
            } else {
               // shoooterA.setPower(0);
                //shoooterB.setPower(0);
            }

            // Intake control using bumpers not triggers
            if (gamepad1.right_bumper) {
                //Intake.setPower(1);
            } else if (gamepad1.left_bumper) {
                //Intake.setPower(-1);
            } else {
                //Intake.setPower(0);
            }


        }
    }

    /*
    @Override
    public void init() {
        aprilTagWebcam.init(hardwareMap, telemetry);
    }

    @Override
    public void loop() {

        aprilTagWebcam.update();
        if (aprilTagWebcam != null) {
            List id20 = aprilTagWebcam.getDetectedTags();

            for (Object tag : id20) {
                AprilTagDetection tag2 = (AprilTagDetection) tag;
                AprilTagPoseFtc pos = tag2.ftcPose;
                telemetry.addData("tag", tag.toString());
            }
        }


    }
*/


}
