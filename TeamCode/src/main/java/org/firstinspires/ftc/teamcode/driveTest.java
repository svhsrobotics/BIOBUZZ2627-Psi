package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@SuppressWarnings("ALL")
@TeleOp(name = "driveTest", group = "Drive")
public class driveTest extends LinearOpMode {

    @Override
    public void runOpMode() {

        DcMotor frontLeft    = hardwareMap.get(DcMotor.class, "frontLeft");
        DcMotor backLeft     = hardwareMap.get(DcMotor.class, "backLeft");
        DcMotor frontRight   = hardwareMap.get(DcMotor.class, "frontRight");
        DcMotor backRight    = hardwareMap.get(DcMotor.class, "backRight");
        DcMotor shoooterA    = hardwareMap.get(DcMotor.class, "shooterA");
        DcMotor shoooterB    = hardwareMap.get(DcMotor.class, "shooterB");
        DcMotor Intake       = hardwareMap.get(DcMotor.class, "Intake");


        frontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.FORWARD);
        shoooterA.setDirection(DcMotorSimple.Direction.FORWARD);
        shoooterB.setDirection(DcMotorSimple.Direction.REVERSE);

        waitForStart();

        while (opModeIsActive()) {
            double yStick  = -gamepad1.left_stick_y;
            double x       =  gamepad1.left_stick_x;
            double rx      =  gamepad1.right_stick_x;
            double speed   =  gamepad1.y ? 1 : 1 ;
            double speed2  =  Math.max(Math.abs(yStick) + Math.abs(x) + Math.abs(rx), 1);

            frontLeft.setPower (speed * (yStick + x + rx) / speed2);
            backLeft.setPower  (speed * (yStick - x + rx) / speed2);
            frontRight.setPower(speed * (yStick - x - rx) / speed2);
            backRight.setPower (speed * (yStick + x - rx) / speed2);

            // Shooter control using triggers not letter buttons
            if (gamepad1.right_trigger > 0) {
                double shooterPower = gamepad1.right_trigger * 1;
                shoooterA.setPower(shooterPower);
                shoooterB.setPower(shooterPower);
            } else if (gamepad1.left_trigger > 0) {
                double shooterPower = -gamepad1.left_trigger * 1;
                shoooterA.setPower(shooterPower);
                shoooterB.setPower(shooterPower);
            } else {
                shoooterA.setPower(0);
                shoooterB.setPower(0);
            }

            // Intake control using bumpers not triggers
            if (gamepad1.right_bumper) {
                Intake.setPower(1);
            } else if (gamepad1.left_bumper) {
                Intake.setPower(-1);
            } else {
                Intake.setPower(0);
            }



        }
    }
}