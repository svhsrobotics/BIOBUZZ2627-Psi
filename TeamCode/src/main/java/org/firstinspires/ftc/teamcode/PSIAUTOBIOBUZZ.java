package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous

public class PSIAUTOBIOBUZZ extends OpMode {

    public void init(){

    }
    public void loop(){}
    @Override
    public void start(){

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

        //shoot 4 preloaded POLLEN
        shoooterA.setPower(1.0);
        shoooterB.setPower(1.0);
        //wait 4 seconds b4 stopping servos
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        //before moving into zone
        double yStick = 0;
        double x = -0.5;
        double rx = 0;

        double speed2  = Math.max(Math.abs(yStick) + Math.abs(x) + Math.abs(rx), 1.0);

        frontLeft.setPower ((yStick + x + rx) / speed2);
        backLeft.setPower  ((yStick - x + rx) / speed2);
        frontRight.setPower((yStick - x - rx) / speed2);
        backRight.setPower ((yStick + x - rx) / speed2);

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

}
