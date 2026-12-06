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
        //    todo private DcM otor intakeMotor;
        //    todo private boolean toggle = false;
//    todo private boolean toggle2 = false;
//    todo private CRServo servoLeft;
//    todo private CRServo servoRight;
        int count = 4;
        boolean sense = true;

        private AnalogInput laserAnalog;
        private Servo flower;
        private Servo shootgate;
        private DcMotor frontLeftDrive = null;
        private DcMotor frontRightDrive = null;
        private boolean toggle = false;
        private boolean toggle2 = false;
        private boolean toggle3 = false;

        private DcMotor backLeftDrive = null;
        private DcMotor backRightDrive = null;
        private DcMotor intake;

        private DcMotorEx shooter;
        // final double strafe;

        // {
        //
        //}
//   todo private double intakePower = 0;
//    private double leftServoPower = 0;
//    private double rightServoPower = 0;


        private ElapsedTime runtime = new ElapsedTime();


        static final double FORWARD_SPEED = 0.5;
        static final double TURN_SPEED = 0.4;
        private static final double MAX_VOLTS = 3.3;
        private static final double MAX_DISTANCE_MM = 1000.0;
        double target_distance;


//    todo static final double INTAKE_SPEED = 1.0;
//    todo static final double leftServoSpeed = 1.0;
//    todo static final double rightServoSpeed = 1.0;

        //    @Override
        public void runOpMode() {

//        frontLeftDrive.setPower(FORWARD_SPEED);
//        frontRightDrive.setPower(FORWARD_SPEED);
//        backRightDrive.setPower(FORWARD_SPEED);
//        backLeftDrive.setPower(FORWARD_SPEED);
            laserAnalog = hardwareMap.get(AnalogInput.class, "laserAnalogInput");
            frontLeftDrive = hardwareMap.get(DcMotor.class, "fld");
            flower = hardwareMap.get(Servo.class, "InS1");
            shootgate = hardwareMap.get(Servo.class, "sorterN");
            intake = hardwareMap.get(DcMotor.class, "intake");
            frontRightDrive = hardwareMap.get(DcMotor.class, "frd");
            backLeftDrive = hardwareMap.get(DcMotor.class, "bld");
            backRightDrive = hardwareMap.get(DcMotor.class, "brd");

            shooter = hardwareMap.get(DcMotorEx.class, "pS");
            shooter.setMode(RUN_USING_ENCODER);

//       todo intakeMotor = hardwareMap.get(DcMotor.class, "Intake");
//        servoLeft = hardwareMap.get(CRServo.class, "sL");
//        servoRight = hardwareMap.get(CRServo.class, "sR");

            frontLeftDrive.setDirection(DcMotor.Direction.REVERSE);
            intake.setDirection(DcMotor.Direction.FORWARD);
            frontRightDrive.setDirection(DcMotor.Direction.FORWARD);
            backLeftDrive.setDirection(DcMotor.Direction.REVERSE);
            backRightDrive.setDirection(DcMotor.Direction.FORWARD);


            // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
            // When run, this OpMode should start both motors driving forward. So adjust these two lines based on your first test drive.
            // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
            // Send telemetry message to signify robot waiting;
            telemetry.addData("Status", "Ready to run");    //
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
                    flower.setPosition(0.8);
                } else {
                    flower.setPosition(0);
                }
                if (gamepad2.rightBumperWasPressed()) {
                    toggle3 = !toggle3;}
                    if (toggle3) {
                    intake.setPower(1);
                } else {
                    intake.setPower(0);
                }
                if (gamepad2.left_trigger > 0) {
                shootgate.setPosition(0.3);
                } else {
                    shootgate.setPosition(0);
                }
                if (gamepad2.rightTriggerWasPressed()) {
                    toggle = !toggle;
                }
                if (toggle) {
                    count = 0;
                    shooter.setVelocity(1398);
                } else {
                    shooter.setVelocity(0);
                }
                if (count == 4)
                {
                    shooter.setPower(1);
                    telemetry.addData("Count4", "hello");
                }
            }
        }
        public void forward(double speed,
                            double ticks,
                            double timeoutS) {
            int newTarget;
            //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
            if (opModeIsActive()) {
                newTarget = frontLeftDrive.getCurrentPosition() - (int) (ticks);
                frontLeftDrive.setTargetPosition(newTarget);
                newTarget = frontRightDrive.getCurrentPosition() - (int) (ticks);
                frontRightDrive.setTargetPosition(newTarget);
                newTarget = backLeftDrive.getCurrentPosition() - (int) (ticks);
                backLeftDrive.setTargetPosition(newTarget);
                newTarget = backRightDrive.getCurrentPosition() - (int) (ticks);
                backRightDrive.setTargetPosition(newTarget);


                frontLeftDrive.setMode(RUN_TO_POSITION);
                frontRightDrive.setMode(RUN_TO_POSITION);
                backLeftDrive.setMode(RUN_TO_POSITION);
                backRightDrive.setMode(RUN_TO_POSITION);
                runtime.reset();

                frontLeftDrive.setPower(Math.abs(speed));
                frontRightDrive.setPower(Math.abs(speed));
                backLeftDrive.setPower(Math.abs(speed));
                backRightDrive.setPower(Math.abs(speed));
                while (opModeIsActive() &&
                        (runtime.seconds() < timeoutS) &&
                        (frontLeftDrive.isBusy())) {
                    telemetry.addData("Running to", " %7d", newTarget);
                    telemetry.addData("Currently at ", frontLeftDrive.getCurrentPosition());
                    telemetry.update();


                }
                frontLeftDrive.setPower(0);
                frontRightDrive.setPower(0);
                backLeftDrive.setPower(0);
                backRightDrive.setPower(0);
                sleep(250);

            }
            frontLeftDrive.setPower(0);
            frontRightDrive.setPower(0);
            backLeftDrive.setPower(0);
            backRightDrive.setPower(0);
            sleep(250);
        }
            }
