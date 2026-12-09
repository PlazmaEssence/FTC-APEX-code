package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_TO_POSITION;
import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;



    @TeleOp(name="TeleOpDuncanTrying", group="Robot")

    public class biobuzzTeleopDuncan extends LinearOpMode {
        int count = 0;
        boolean sense = true;
        double intakepower = 1;
        private AnalogInput laserAnalog;
        private Servo flower;
        private Servo shootgate;
        private DcMotor frontLeftDrive;
        private DcMotor frontRightDrive;
        private boolean toggle = false;
        private boolean toggle2 = false;
        private boolean toggle3 = false;
        private boolean toggle4 = false;

        private DcMotor backLeftDrive;
        private DcMotor backRightDrive;
        private DcMotor intake;

        private DcMotorEx shooter;

         {
        
        }


        private ElapsedTime runtime = new ElapsedTime();


        private static final double MAX_VOLTS = 3.3;
        private static final double MAX_DISTANCE_MM = 1000.0;



            @Override
        public void runOpMode() {
            laserAnalog = hardwareMap.get(AnalogInput.class, "laserAnalogInput");
            frontLeftDrive = hardwareMap.get(DcMotor.class, "fld");
            flower = hardwareMap.get(Servo.class, "InS1");
            shootgate = hardwareMap.get(Servo.class, "sorterP");
            intake = hardwareMap.get(DcMotor.class, "intake");
            frontRightDrive = hardwareMap.get(DcMotor.class, "frd");
            backLeftDrive = hardwareMap.get(DcMotor.class, "bld");
            backRightDrive = hardwareMap.get(DcMotor.class, "brd");
            shooter = hardwareMap.get(DcMotorEx.class, "pS");
            shooter.setMode(RUN_USING_ENCODER);
            frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
            intake.setDirection(DcMotor.Direction.FORWARD);
            frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
            backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
            backRightDrive.setDirection(DcMotor.Direction.FORWARD);
            telemetry.addData("Status", "Ready to run");
            telemetry.update();
            waitForStart();
            while (opModeIsActive()) {
                double volts = laserAnalog.getVoltage();
                double distanceMM = (volts / MAX_VOLTS) * MAX_DISTANCE_MM;
                double distanceCM = (distanceMM) / 10;
                telemetry.addData("Voltage (V)", "%.3f", volts);
                telemetry.addData("Distance (mm)", "%.1f", distanceMM);
                telemetry.addData("count", count);
                telemetry.update();
                double backLeftPower;
                double backRightPower;
                double frontLeftPower;
                double frontRightPower;

                double drive = -gamepad1.left_stick_y;
                double strafe = gamepad1.left_stick_x;
                double rotate = -gamepad1.right_stick_x;
                frontLeftPower = Range.clip(drive + strafe - rotate, -1, 1);
                frontRightPower = Range.clip(drive - strafe + rotate, -1, 1);
                backLeftPower = Range.clip(drive - strafe - rotate, -1, 1);
                backRightPower = Range.clip(drive + strafe + rotate, -1, 1);

                backLeftDrive.setPower(backLeftPower);
                backRightDrive.setPower(backRightPower);
                frontLeftDrive.setPower(frontLeftPower);
                frontRightDrive.setPower(frontRightPower);
                if (distanceCM < 8)
                    telemetry.addData("count", count);
                if (distanceCM < 8)
                {

                    if (sense == true) {
                        count += 1;
                        sense = false;
                    }
                    if (sense == false);

                } else {
                    sense = true;

                }
                if (gamepad2.bWasPressed()){
                    toggle2 = !toggle2;}
                if (toggle2){
                    flower.setPosition(0.2);
                } else {
                    flower.setPosition(1);
                }
                if (gamepad2.rightBumperWasPressed()) {
                    toggle3 = !toggle3;}
                    if (toggle3) {
                    intakepower = -1;
                } else {
                    intakepower = 1;
                }if (gamepad2.leftBumperWasPressed()){
                        toggle4 = !toggle4;}
                    if (toggle4){
                        intakepower = 0;
                    }
                if (gamepad2.left_trigger > 0) {
                shootgate.setPosition(1);
                } else {
                    shootgate.setPosition(0);
                }
                if (gamepad2.rightTriggerWasPressed()) {
                    toggle = !toggle;
                }
                if (toggle) {
                    count = 0;
                    shooter.setVelocity(2400);
                } else {
                    shooter.setVelocity(0);
                }
                if (count == 4)
                {
                    shooter.setPower(1);
                    telemetry.addData("Count4", "hello");
                }
                intake.setPower(intakepower);
            }
        }
    }
