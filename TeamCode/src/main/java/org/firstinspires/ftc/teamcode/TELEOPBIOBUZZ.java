package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


@TeleOp
public class TELEOPBIOBUZZ extends LinearOpMode{
        private static final double SHOOTERSPEED = 1.0;
        private static final double SERVOSPEED = 1.0;
        private static final double INTAKESPEED = 1.0;
        private static final double DEADBAND = 0.05;

       @Override
        public void runOpMode() {

            DcMotor frontLeft    = hardwareMap.get(DcMotor.class, "frontLeft");
            DcMotor backLeft     = hardwareMap.get(DcMotor.class, "backLeft");
            DcMotor frontRight   = hardwareMap.get(DcMotor.class, "frontRight");
            DcMotor backRight    = hardwareMap.get(DcMotor.class, "backRight");
            DcMotor shoooterA    = hardwareMap.get(DcMotor.class, "shooterA");
            DcMotor shoooterB    = hardwareMap.get(DcMotor.class, "shooterB");
            DcMotor Intake       = hardwareMap.get(DcMotor.class, "Intake");

            CRServo servo1       = hardwareMap.get(CRServo.class, "servo1");
            CRServo servo2       = hardwareMap.get(CRServo.class, "servo2");


            frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
            backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
            frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
            backRight.setDirection(DcMotorSimple.Direction.FORWARD);
            shoooterA.setDirection(DcMotorSimple.Direction.FORWARD);
            shoooterB.setDirection(DcMotorSimple.Direction.REVERSE);

            // Servos spin in opposite directions
            servo1.setDirection(CRServo.Direction.FORWARD);
            servo2.setDirection(CRServo.Direction.REVERSE);

            // Set ZeroPowerBehavior to BRAKE so motors stop immediately when inputs released
            frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            shoooterA.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            shoooterB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


            waitForStart();

            while (opModeIsActive()) {
                // Switched stick functions: Right Stick controls Drive & Strafe, Left Stick controls Rotation
                double yStick  = Math.abs(gamepad1.right_stick_y) > DEADBAND ? -gamepad1.right_stick_y : 0.0;
                double x       = Math.abs(gamepad1.right_stick_x) > DEADBAND ?  gamepad1.right_stick_x : 0.0;
                double rx      = Math.abs(gamepad1.left_stick_x)  > DEADBAND ?  gamepad1.left_stick_x  : 0.0;

                // Speeds set to 100% (1.0); speed limiting button removed
                double speed2  = Math.max(Math.abs(yStick) + Math.abs(x) + Math.abs(rx), 1.0);

                frontLeft.setPower ((yStick + x + rx) / speed2);
                backLeft.setPower  ((yStick - x + rx) / speed2);
                frontRight.setPower((yStick - x - rx) / speed2);
                backRight.setPower ((yStick + x - rx) / speed2);

                // Shooter control using bumpers at 100% speed
                if (gamepad1.right_bumper && !gamepad1.left_bumper) {
                    shoooterA.setPower(SHOOTERSPEED);
                    shoooterB.setPower(SHOOTERSPEED);
                } else if (gamepad1.left_bumper && !gamepad1.right_bumper) {
                    shoooterA.setPower(-SHOOTERSPEED);
                    shoooterB.setPower(-SHOOTERSPEED);
                } else {
                    shoooterA.setPower(0.0);
                    shoooterB.setPower(0.0);
                }

                // Servos control using A (forward) and B (backward) buttons at 100% speed
                if (gamepad1.a && !gamepad1.b) {
                    servo1.setPower(SERVOSPEED);
                    servo2.setPower(SERVOSPEED);
                } else if (gamepad1.b && !gamepad1.a) {
                    servo1.setPower(-SERVOSPEED);
                    servo2.setPower(-SERVOSPEED);
                } else {
                    servo1.setPower(0.0);
                    servo2.setPower(0.0);
                }

                // Intake control using triggers at 100% max speed
                double rightTrigger = gamepad1.right_trigger > DEADBAND ? gamepad1.right_trigger : 0.0;
                double leftTrigger  = gamepad1.left_trigger  > DEADBAND ? gamepad1.left_trigger  : 0.0;
                double intakePower  = rightTrigger - leftTrigger;
                Intake.setPower(intakePower);
            }
        }

}
