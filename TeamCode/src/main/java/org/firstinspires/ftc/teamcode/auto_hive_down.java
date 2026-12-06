package org.firstinspires.ftc.teamcode;


import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_TO_POSITION;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="auto_hive_down", group="Robot")


public class auto_hive_down extends LinearOpMode {


    boolean sense = true;
    boolean toggle;


    private AnalogInput laserAnalog;
    private Servo intakeS1 = null;
    int count = 0;

int velocity = (2400/60*28);
// Sensor scale: 3.3V corresponds to 1000 mm
    private static final double MAX_VOLTS = 3.3;
    private static final double MAX_DISTANCE_MM = 1000.0;

    double target_distance;
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor bLD = null;
    private DcMotor bRD = null;
    private DcMotor fLD = null;
    private DcMotor fRD = null;

    private DcMotorEx test = null;
    private DcMotor intake = null;


    private Servo pollenSorterServo = null;
    private Servo nectarSorterServo = null;
    double bLP;
    double bRP;
    double fLP;
    double fRP;

    boolean tNS = false;
    boolean tShootP = false;
    boolean toggle3 = false;
    boolean toggle4 = false;
    boolean pShootmanual = false;
    boolean tPS = false;
    double drive;
    double strafe;
    double rotate;

    // boolean toggle = false;
    private DcMotor pollenShooter = null;
    private DcMotor nectarShooter = null;


    static final double FORWARD_SPEED = 0.5;
    static final double TURN_SPEED = 0.4;


    public void runOpMode() {
        telemetry.addData("Status", "Ready to run");
        telemetry.update();

        test = hardwareMap.get(DcMotorEx.class,"pS");
        intake = hardwareMap.get(DcMotor.class, "intake");
        laserAnalog = hardwareMap.get(AnalogInput.class, "laserAnalogInput");
        intakeS1 = hardwareMap.get(Servo.class, "InS1");
        fLD = hardwareMap.get(DcMotor.class, "fld");
        fRD = hardwareMap.get(DcMotor.class, "frd");
        bLD = hardwareMap.get(DcMotor.class, "bld");
        bRD = hardwareMap.get(DcMotor.class, "brd");
        pollenShooter = hardwareMap.get(DcMotor.class, "pS");
        nectarShooter = hardwareMap.get(DcMotor.class, "nS");
        pollenSorterServo = hardwareMap.get(Servo.class, "sorterP");
        nectarSorterServo = hardwareMap.get(Servo.class, "sorterN");


        fLD.setDirection(DcMotor.Direction.REVERSE);
        fRD.setDirection(DcMotor.Direction.FORWARD);
        bLD.setDirection(DcMotor.Direction.REVERSE);
        bRD.setDirection(DcMotor.Direction.FORWARD);
        intake.setDirection(DcMotor.Direction.FORWARD);
        pollenShooter.setDirection(DcMotor.Direction.REVERSE);
        nectarShooter.setDirection(DcMotor.Direction.FORWARD);

        fLD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        fRD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bLD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bRD.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);



        waitForStart();


test.setVelocity(velocity);
 sleep(2000);
        nectarSorterServo.setPosition(1);
        sleep(1000);
 test.setVelocity(0);
        nectarSorterServo.setPosition(0);
 backward(0.8,538,4);

strafeleft(0.8,4,538);
intakeS1.setPosition(0);
       sleep(1000);

        intake(0.2,338,4,1);

      intake.setPower(1);
        sleep(2000);
intake.setPower(0);
        backward(0.8,338,4);
intakeS1.setPosition(1);
sleep(1000);
forward(0.8,290,4);
turn(0.8,160,160,4);
test.setVelocity(velocity);
sleep(2000);

        nectarSorterServo.setPosition(1);
        sleep(1000);

        nectarSorterServo.setPosition(0);
        test.setVelocity(0);
        turn(0.8,-90,-90,2);
        strafeleft(0.8,5,520*4);
    }

    public void backward(double speed,
                        double ticks, double driveTime) {

        //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
        if (opModeIsActive()) {

            fLD.setPower(Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(Math.abs(speed));



            int newTarget;

            newTarget = fLD.getCurrentPosition() - (int) (ticks);
            fLD.setTargetPosition(newTarget);

            newTarget = fRD.getCurrentPosition() - (int) (ticks);
            fRD.setTargetPosition(newTarget);

            newTarget = bLD.getCurrentPosition() - (int) (ticks);
            bLD.setTargetPosition(newTarget);

            newTarget = bRD.getCurrentPosition() - (int) (ticks);
            bRD.setTargetPosition(newTarget);

            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            while (opModeIsActive() &&
                    (runtime.seconds() < driveTime)&&(fLD.isBusy())) {
                telemetry.addData("Runtime", runtime.seconds());
                telemetry.update();

            }
            set_all_motors_zero();

        }
    }

    public void forward(double speed,
                        double ticks, double driveTime) {

        //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
        if (opModeIsActive()) {

            fLD.setPower(Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(Math.abs(speed));



            int newTarget;

            newTarget = fLD.getCurrentPosition() + (int) (ticks);
            fLD.setTargetPosition(newTarget);

            newTarget = fRD.getCurrentPosition() + (int) (ticks);
            fRD.setTargetPosition(newTarget);

            newTarget = bLD.getCurrentPosition() + (int) (ticks);
            bLD.setTargetPosition(newTarget);

            newTarget = bRD.getCurrentPosition() + (int) (ticks);
            bRD.setTargetPosition(newTarget);

            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            while (opModeIsActive() &&
                    (runtime.seconds() < driveTime)&&(fLD.isBusy())) {
                telemetry.addData("Runtime", runtime.milliseconds());
                telemetry.update();

            }
            set_all_motors_zero();

        }
    }


    public void shooter() {
        pollenShooter.setPower(1);
        sleep(1000);
        pollenSorterServo.setPosition(0.2);
        sleep(3000);
        pollenShooter.setPower(0);
        pollenSorterServo.setPosition(0.8);
    }

    public void set_all_motors_zero() {
        fLD.setPower(0);
        fRD.setPower(0);
        bRD.setPower(0);
        bLD.setPower(0);
    }


    public void strafeleft(double speed, double driveTime, double ticks){

        if (opModeIsActive()) {

            fLD.setPower(Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(Math.abs(speed));


            int newTarget;

            newTarget = fLD.getCurrentPosition() - (int) (ticks);
            fLD.setTargetPosition(newTarget);

            newTarget = fRD.getCurrentPosition() + (int) (ticks);
            fRD.setTargetPosition(newTarget);

            newTarget = bLD.getCurrentPosition() + (int) (ticks);
            bLD.setTargetPosition(newTarget);

            newTarget = bRD.getCurrentPosition() - (int) (ticks);
            bRD.setTargetPosition(newTarget);

            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            while (opModeIsActive() &&
                    (runtime.seconds() < driveTime)&&(fLD.isBusy())) {
                telemetry.addData("Runtime", runtime.milliseconds());
                telemetry.update();

            }
            set_all_motors_zero();


        }
    }

    public void strafeRight(double speed, double driveTime, double ticks) {


        if (opModeIsActive()) {

            fLD.setPower(-Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(-Math.abs(speed));


            int newTarget;

            newTarget = fLD.getCurrentPosition() + (int) (ticks);
            fLD.setTargetPosition(newTarget);

            newTarget = fRD.getCurrentPosition() - (int) (ticks);
            fRD.setTargetPosition(newTarget);

            newTarget = bLD.getCurrentPosition() -(int) (ticks);
            bLD.setTargetPosition(newTarget);

            newTarget = bRD.getCurrentPosition() + (int) (ticks);
            bRD.setTargetPosition(newTarget);

            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            while (opModeIsActive() &&
                    (runtime.seconds() < driveTime)&&
                    (fLD.isBusy())) {
                telemetry.addData("Runtime", runtime.milliseconds());
                telemetry.update();

            }
            set_all_motors_zero();
        }


    }

    public void test1(double velocity,
                      double ticks,
                      double timeoutS) {
        int newTarget;

        newTarget = test.getCurrentPosition() + (int) (ticks);
        test.setTargetPosition(newTarget);

        test.setMode(RUN_TO_POSITION);

        runtime.reset();

        test.setVelocity(velocity);

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (test.isBusy())) {
            telemetry.addData("Running to", " %7d", newTarget);
            telemetry.addData("Currently at ", test.getCurrentPosition());
            telemetry.addData("velocity", test.getVelocity()*60/28);
            telemetry.update();
        }
        set_all_motors_zero();


    }




    //  pollenSorterServo.setPosition(1);

    public void turn(double speed,
                         double ticks,double ticks1, double driveTime) {

        //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
        if (opModeIsActive()) {

            fLD.setPower(Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(Math.abs(speed));



            int newTarget;

            newTarget = fLD.getCurrentPosition() - (int) (ticks);
            fLD.setTargetPosition(newTarget);

            newTarget = fRD.getCurrentPosition() + (int) (ticks);
            fRD.setTargetPosition(newTarget);

            newTarget = bLD.getCurrentPosition() - (int) (ticks1);
            bLD.setTargetPosition(newTarget);

            newTarget = bRD.getCurrentPosition() + (int) (ticks1);
            bRD.setTargetPosition(newTarget);

            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            while (opModeIsActive() &&
                    (runtime.seconds() < driveTime)&&(fLD.isBusy())) {
                telemetry.addData("Runtime", runtime.seconds());
                telemetry.update();

            }
            set_all_motors_zero();

        }
    }







    public void movment(double speed,
                        double ticks,
                        double timeoutS
                        ) {
        int newTarget;
        if (opModeIsActive()) {
            newTarget = fLD.getCurrentPosition() + (int) (ticks);
            fLD.setTargetPosition(newTarget);
            newTarget = fRD.getCurrentPosition() + (int) (ticks);
            fRD.setTargetPosition(newTarget);
            newTarget = bLD.getCurrentPosition() + (int) (ticks);
            bLD.setTargetPosition(newTarget);
            newTarget = bRD.getCurrentPosition() + (int) (ticks);
            bRD.setTargetPosition(newTarget);


            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            fLD.setPower(Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(Math.abs(speed));
            while (opModeIsActive() &&
                    (runtime.seconds() < timeoutS) &&
                    (fLD.isBusy())) {
                telemetry.addData("Running to", " %7d", newTarget);
                telemetry.addData("fLD postion", fLD.getCurrentPosition());
                telemetry.addData("fRD postion", fRD.getCurrentPosition());
                telemetry.addData("bRD postion", bRD.getCurrentPosition());
                telemetry.addData("bLD postion ", bLD.getCurrentPosition());
                telemetry.update();


            }
            fLD.setPower(0);
            fRD.setPower(0);
            bLD.setPower(0);
            bRD.setPower(0);
            sleep(250);




        }

    }

    public void intake(double speed,
                        double ticks, double driveTime, double power) {

        //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
        if (opModeIsActive()) {

            fLD.setPower(Math.abs(speed));
            fRD.setPower(Math.abs(speed));
            bLD.setPower(Math.abs(speed));
            bRD.setPower(Math.abs(speed));
            intake.setPower(power);


            int newTarget;

            newTarget = fLD.getCurrentPosition() + (int) (ticks);
            fLD.setTargetPosition(newTarget);

            newTarget = fRD.getCurrentPosition() + (int) (ticks);
            fRD.setTargetPosition(newTarget);

            newTarget = bLD.getCurrentPosition() + (int) (ticks);
            bLD.setTargetPosition(newTarget);

            newTarget = bRD.getCurrentPosition() + (int) (ticks);
            bRD.setTargetPosition(newTarget);

            fLD.setMode(RUN_TO_POSITION);
            fRD.setMode(RUN_TO_POSITION);
            bLD.setMode(RUN_TO_POSITION);
            bRD.setMode(RUN_TO_POSITION);
            runtime.reset();

            while (opModeIsActive() &&
                    (runtime.seconds() < driveTime)&&(fLD.isBusy())) {
                telemetry.addData("Runtime", runtime.milliseconds());
                telemetry.update();
            }
            set_all_motors_zero();
intake.setPower(0);
        }
    }




}