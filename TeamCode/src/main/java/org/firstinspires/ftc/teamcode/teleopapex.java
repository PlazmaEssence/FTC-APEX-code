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

@Disabled
@TeleOp(name="TeleOpApex", group="Robot")

public class teleopapex extends LinearOpMode {
    //    todo private DcM otor intakeMotor;
    //    todo private boolean toggle = false;
//    todo private boolean toggle2 = false;
//    todo private CRServo servoLeft;
//    todo private CRServo servoRight;
    int count = 4;
    boolean sense = true;

    private AnalogInput laserAnalog;

    private DcMotor frontLeftDrive = null;
    private DcMotor frontRightDrive = null;
    private boolean toggle = false;
    private DcMotor backLeftDrive = null;
    private DcMotor backRightDrive = null;
    private DcMotor intake;
 private Servo pollenG = null;
    private DcMotorEx shooter;
    // final double strafe;
private boolean toggle1 = false;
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
//     if(gamepad2.yWasPressed()){
//           toggle1 = !toggle1;
//        }
//if(toggle1){
//    pollenG.setPosition(1);
//}
//else{
//    pollenG.setPosition(0);
//}    backRightDrive.setPower(FORWARD_SPEED);
//        backLeftDrive.setPower(FORWARD_SPEED);



        laserAnalog = hardwareMap.get(AnalogInput.class, "laserAnalogInput");
        frontLeftDrive = hardwareMap.get(DcMotor.class, "fld");
        intake = hardwareMap.get(DcMotor.class, "intake");
        frontRightDrive = hardwareMap.get(DcMotor.class, "frd");
        backLeftDrive = hardwareMap.get(DcMotor.class, "bld");
        backRightDrive = hardwareMap.get(DcMotor.class, "brd");
        pollenG = hardwareMap.get(Servo.class,"InS1");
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
            telemetry.addData("Voltage (V)", "%.3f", volts);
            telemetry.addData("Distance (mm)", "%.1f", distanceMM);
            telemetry.update();
            if (gamepad2.bWasPressed()) {
                toggle = !toggle;

            } else {
                frontLeftDrive.setPower(0);
                frontRightDrive.setPower(0);
                backRightDrive.setPower(0);
                backLeftDrive.setPower(0);
            }


            if(gamepad2.yWasPressed()){
                toggle1 = !toggle1;
            }
            if(toggle1){
                pollenG.setPosition(0);
            }
            else{
                pollenG.setPosition(1);
            }









            double backLeftPower;
            double backRightPower;
            double frontLeftPower;
            double frontRightPower;

            double drive = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double rotate = -gamepad1.right_stick_x;
            frontLeftPower = Range.clip(drive + strafe - rotate, -0.9, 0.9);
            frontRightPower = Range.clip(drive - strafe + rotate, -0.9, 0.9);
            backLeftPower = Range.clip(drive - strafe - rotate, -0.9, 0.9);
            backRightPower = Range.clip(drive + strafe + rotate, -0.9, 0.9);

            backLeftDrive.setPower(backLeftPower);
            backRightDrive.setPower(backRightPower);
            frontLeftDrive.setPower(frontLeftPower);
            frontRightDrive.setPower(frontRightPower);


            if (distanceMM < 75) {

                if (sense == true) {
                    count += 1;
                    sense = false;
                }
                if (sense == false);

            } else {
                sense = true;

            }



            if (gamepad2.right_trigger_pressed) {
                toggle = !toggle;
            }
            if (toggle) {
                intake.setPower(0.8);
                shooter.setVelocity(0);
            } else {
                intake.setPower(0);
                shooter.setVelocity(2796);
            }
            if (count == 4)
            {
                telemetry.addData("Count4", "four pollen");
               telemetry.update();
               sleep(3000);
                count = 0;
            }

            if (count == 1){
               telemetry.addData("Count1", "one pollen");
               telemetry.update();
             }




            if (count == 2){
                telemetry.addData("Count2", "two pollen");
                telemetry.update();
            }


            if (count == 3){
                telemetry.addData("Count3", "three pollen");
                telemetry.update();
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


