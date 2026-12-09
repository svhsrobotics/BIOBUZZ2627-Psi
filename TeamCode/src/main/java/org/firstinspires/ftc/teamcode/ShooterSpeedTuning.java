package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp
public class ShooterSpeedTuning extends LinearOpMode {
    public void runOpMode() {
        double speed = 0;
        boolean bumper;
        boolean pause = false;
        DcMotor shoooterA    = hardwareMap.get(DcMotor.class, "shooterA");
        DcMotor shoooterB    = hardwareMap.get(DcMotor.class, "shooterB");
        waitForStart();
        while (opModeIsActive()) {

            if (gamepad1.left_bumper) {
                if (bumper=false) {
                    bumper=true;
                    pause=!pause;
                }
            } else if (bumper=true) {bumper=false;}

            if (!pause) {
            speed = gamepad1.right_stick_y;}
            shoooterA.setPower(gamepad1.right_stick_y);
            shoooterB.setPower(gamepad1.right_stick_y);
            telemetry.addData("right stick to in/decrease speed,left bumper will pause telemetry",null);
            telemetry.addData("motor speed:  ", speed);
        }
    }
}
