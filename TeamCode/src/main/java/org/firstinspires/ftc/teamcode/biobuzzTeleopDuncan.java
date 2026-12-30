package org.firstinspires.ftc.teamcode;

import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_TO_POSITION;
import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_USING_ENCODER;
import static org.firstinspires.ftc.teamcode.Prism.GoBildaPrismDriver.LayerHeight;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;
import org.firstinspires.ftc.teamcode.Prism.Color;
import org.firstinspires.ftc.teamcode.Prism.GoBildaPrismDriver;
import org.firstinspires.ftc.teamcode.Prism.PrismAnimations;

import java.util.concurrent.TimeUnit;



@TeleOp(name="PICK_THIS_TELEOP_FOR_COMP_PLS", group="Robot")

public class biobuzzTeleopDuncan extends LinearOpMode {
    GoBildaPrismDriver prism;

    PrismAnimations.Solid solid = new PrismAnimations.Solid(Color.GREEN);
    PrismAnimations.RainbowSnakes rainbowSnakes = new PrismAnimations.RainbowSnakes();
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
    private boolean toggle6 = false;

    private DcMotor backLeftDrive;
    private DcMotor backRightDrive;
    private DcMotor intake;

    private DcMotorEx shooter;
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
        prism = hardwareMap.get(GoBildaPrismDriver.class,"prism");

        /*
         * Here you can customize the specifics of different animations. Each animation has its
         * own set of parameters that you can customize to create something unique! Each animation
         * has carefully selected default parameters. So you do not need to set each parameter
         * for every animation!
         */
        solid.setBrightness(100);
        solid.setStartIndex(0);
        solid.setStopIndex(12);
        rainbowSnakes.setNumberOfSnakes(2);
        rainbowSnakes.setSnakeLength(3);
        rainbowSnakes.setSpacingBetween(6);
        rainbowSnakes.setSpeed(0.5f);

        telemetry.addData("Device ID: ", prism.getDeviceID());
        telemetry.addData("Firmware Version: ", prism.getFirmwareVersionString());
        telemetry.addData("Hardware Version: ", prism.getHardwareVersionString());
        telemetry.addData("Power Cycle Count: ", prism.getPowerCycleCount());
        telemetry.update();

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
            telemetry.addData("intakepower", intakepower);
            telemetry.addData("Voltage (V)", "%.3f", volts);
            telemetry.addData("Distance (mm)", "%.1f", distanceMM);
            telemetry.addData("count", count);
            telemetry.update();
            double bkLeftPower;
            double bkRightPower;
            double ftLeftPower;
            double ftRightPower;
            double drive = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double rotate = -gamepad1.right_stick_x;
            ftLeftPower = Range.clip(drive + strafe - rotate, -0.9, 0.9);
            ftRightPower = Range.clip(drive - strafe + rotate, -0.9, 0.9);
            bkLeftPower = Range.clip(drive - strafe - rotate, -0.9, 0.9);
            bkRightPower = Range.clip(drive + strafe + rotate, -0.9, 0.9);
            if (gamepad1.aWasPressed()) {
                toggle6 = !toggle6;
            }
            if (toggle6) {
                bkLeftPower = bkLeftPower / 2;
                bkRightPower = bkRightPower / 2;
                ftRightPower = ftRightPower / 2;
                ftLeftPower = ftLeftPower / 2;
            }
            backLeftDrive.setPower(bkLeftPower);
            backRightDrive.setPower(bkRightPower);
            frontLeftDrive.setPower(ftLeftPower);
            frontRightDrive.setPower(ftRightPower);
            if (distanceCM < 8)
                telemetry.addData("count", count);
            if (distanceCM < 8) {

                if (sense == true) {
                    count += 1;
                    sense = false;
                }
                if (sense == false) ;

            } else {
                sense = true;


            }
            if (gamepad2.bWasPressed()) {
                toggle2 = !toggle2;
            }
            if (toggle2) {
                flower.setPosition(0.2);
            } else {
                flower.setPosition(1);
            }
            if (gamepad2.right_trigger > 0) {
                intakepower = 0;
            } else {
                intakepower = 1;
            }
            if (gamepad2.left_trigger > 0) {
                shootgate.setPosition(1);
                intakepower = 0.5;
                count = 0;

            } else {
                shootgate.setPosition(0);
            }
            if (gamepad2.rightBumperWasPressed()) {
                toggle = !toggle;
            }
            if (toggle) {
                shooter.setVelocity(2600 / 60 * 28);
            } else {
                shooter.setVelocity(0);
            }
            if (count == 4) {
                telemetry.addData("Count4", "four pollen");
                telemetry.update();
                count = 0;
                PrismAnimations.Solid solid = new PrismAnimations.Solid(Color.RED);
            } else {
                PrismAnimations.Solid solid = new PrismAnimations.Solid(Color.GREEN);
            }

            if (count == 1) {
                telemetry.addData("Count1", "one pollen");
                telemetry.update();
            }


            if (count == 2) {
                telemetry.addData("Count2", "two pollen");
                telemetry.update();
            }


            if (count == 3) {
                telemetry.addData("Count3", "three pollen");
                telemetry.update();
            }
            intake.setPower(intakepower);
            telemetry.addLine("Press A to insert and update the created animations.");
            telemetry.addLine("Press X to clear current animations.");
            telemetry.addLine("Press D-Pad Down to save current animations to Artboard #0");
            telemetry.addLine();
            telemetry.addData("Run Time (Hours): ",prism.getRunTime(TimeUnit.HOURS));
            telemetry.addData("Run Time (Minutes): ",prism.getRunTime(TimeUnit.MINUTES));
            telemetry.addData("Number of LEDS: ", prism.getNumberOfLEDs());
            telemetry.addData("Current FPS: ", prism.getCurrentFPS());
            telemetry.update();
            prism.insertAndUpdateAnimation(GoBildaPrismDriver.LayerHeight.LAYER_0, solid);
        }
    }
}