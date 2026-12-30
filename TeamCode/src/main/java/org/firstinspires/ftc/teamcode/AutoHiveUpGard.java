package org.firstinspires.ftc.teamcode;


import static com.qualcomm.robotcore.hardware.DcMotor.RunMode.RUN_TO_POSITION;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
///TODO C:\Users\Marie Krieger\AndroidStudioProjects\FTC-APEX-code
/// use to get the code dont do update project at home
@Autonomous(name="AutoHiveUpG", group="Robot")

//todo the line that is the same as the hive fram.
public class AutoHiveUpGard extends LinearOpMode {
//todo 1053 forward
//    strafeRight 960 about one field tile.
//   strafeLeft 951


    boolean sense = true;
    boolean toggle;
    // todo maybe 3500/60 * 28

    double velocity = Constants.ShooterConstants.TargetVelocity;

    double quick_speed_maybe = 2700 / 60 * 28;

    private AnalogInput laserAnalog;
    private Servo intakeS1 = null;
    int count = 0;
//

    // Sensor scale: 3.3V corresponds to 1000 mm
    private static final double MAX_VOLTS = 3.3;
    private static final double MAX_DISTANCE_MM = 1000.0;

    double target_distance;
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotorEx bLD = null;
    private DcMotorEx bRD = null;
    private DcMotorEx fLD = null;
    private DcMotorEx fRD = null;


    private DcMotorEx intake = null;


double intakepower = 1;

    private Servo pollenServo = null;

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
    private DcMotorEx pollenShooter = null;



    static final double FORWARD_SPEED = 0.5;
    static final double TURN_SPEED = 0.4;


    public void runOpMode() {
        telemetry.addData("Status", "Ready to run");    //
        telemetry.update();


        intake = hardwareMap.get(DcMotorEx.class, "intake");
        laserAnalog = hardwareMap.get(AnalogInput.class, "laserAnalogInput");
        intakeS1 = hardwareMap.get(Servo.class, "InS1");
        fLD = hardwareMap.get(DcMotorEx.class, "fld");
        fRD = hardwareMap.get(DcMotorEx.class, "frd");
        bLD = hardwareMap.get(DcMotorEx.class, "bld");
        bRD = hardwareMap.get(DcMotorEx.class, "brd");
        pollenShooter = hardwareMap.get(DcMotorEx.class, "pS");

        pollenServo = hardwareMap.get(Servo.class,"sorterP");




        fLD.setDirection(DcMotor.Direction.REVERSE);
        fRD.setDirection(DcMotor.Direction.FORWARD);
        bLD.setDirection(DcMotor.Direction.REVERSE);
        bRD.setDirection(DcMotor.Direction.FORWARD);
        intake.setDirection(DcMotor.Direction.FORWARD);
        pollenShooter.setDirection(DcMotor.Direction.REVERSE);



        waitForStart();
intakeS1.setPosition(1);

        double volts = laserAnalog.getVoltage();
        double distanceMM = (volts / MAX_VOLTS) * MAX_DISTANCE_MM;
        double distanceCM = (distanceMM) / 10;
        if (distanceCM < Constants.IntakeConstants.DistanceCM)
            telemetry.addData("count", count);
        if (distanceCM < Constants.IntakeConstants.DistanceCM) {

            if (sense == true) {
                count += 1;
                sense = false;
            }
            if (sense == false) ;

        } else {
            sense = true;


        }
        if (count == 4) {
            telemetry.addData("Count4", "four pollen");
            telemetry.update();
            count = 0;
       //  intake.setPower(0);
//            back(0.5,558,4);
//            straferight(0.5,125,4);
//            turnLeft(0.5,439,4);
//            // shooterside(quick_speed_maybe,1000000000,4);
//            shootertest(quick_speed_maybe,1000000000,4);
//            turnRight(0.5,359,4);
//            straferight(0.5,3766 ,9);
//
//            forward(0.5,279,4);
//            back(0.5,90,4);

        }

        if (count == 1) {
            telemetry.addData("Count1", "one pollen");
            telemetry.update();

        }


        if (count == 2) {
            telemetry.addData("Count2", "two pollen");
            telemetry.update();
//            intake.setPower(intakepower);
//            straferight(0.5,269,4);
//            strafeleft(0.5,289,4);
//            intake.setPower(0);


        }


        if (count == 3) {
            telemetry.addData("Count3", "three pollen");
            telemetry.update();
//            intake.setPower(intakepower);
//            back(0.5,269,4);
//            forward(0.5,280,4);
//            sleep(1000);
//            intake.setPower(0);

        }





        telemetry.addData("intakepower", intakepower);
        telemetry.addData("Voltage (V)", "%.3f", volts);
        telemetry.addData("Distance (mm)", "%.1f", distanceCM);
        telemetry.addData("count", count);
        telemetry.update();


        //Auto_flower();
        //Auto();
//        shooter();
//        back(0.4, 538,3);
//        strafeleft(0.5,);
//        back(0.5, 538,3);
//        strafeleft(0.5, 0.8);
//        straferight(0.2, 0.4);
        //  forward(0.2, 179,3);

//todo dont go as far when trying to shoot for the garden try to stay closer to the wall the strafe then turn then shoot.
      shootertest(velocity, 100000000, 6);

      back(0.5,125,4);
      turnRight(0.5,838,4);
      strafeleft(0.5,1575,4);
       intake.setPower(1);
forward(0.3,2690,9);
straferight(0.5,269,4);
strafeleft(0.5,289,4);
//back(0.5,269,4);
//forward(0.5,280,4);


//  todo      back(0.5,269,4);
//        straferight(0.5,90,4);
//         turnLeft(0.5,439,4);
//todo push test

         back(0.5,558,4);
            straferight(0.5,125,4);
          turnLeft(0.5,439,4);
           // shooterside(quick_speed_maybe,1000000000,4);
        shootertest(quick_speed_maybe,1000000000,4);
            turnRight(0.5,359,4);
             straferight(0.5,3766 ,9);

forward(0.5,279,4);
back(0.5,90,4);

/// TODO: 2026-12-08  

//        back(0.5,5918,2);
//        sleep(1000);
//        straferight(0.5,538,2);
//     sleep(3000);
//        strafeleft(0.5,538,3);
//        sleep(100);
//forward(0.5,538,4);
//        sleep(100);
//        turnLeft(0.5,538,3);



//back(0.2,538,10);
//turnRight(119,0.2,10);
//strafeleft(0.2,1,10);
//forward(0.2,538,10);
//        straferight(30,0.2,10);
//turnLeft(60,0.2,10);
//shootertest(quick_speed_maybe, 100000000, 7);


      //  shootertest(velocity, 1000000000, 30);





    }

    //    public void forward(double speed,
//                        double ticks,
//                        double timeoutS) {
//        int newTarget;
//        int newTarget2;
//        int newTarget3;
//        int newTarget4;
//
//        //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
//        if (opModeIsActive()) {
//            newTarget = fLD.getCurrentPosition() - (int) (ticks);
//            fLD.setTargetPosition(newTarget);
//            newTarget2 = fRD.getCurrentPosition() - (int) (ticks);
//            fRD.setTargetPosition(newTarget2);
//            newTarget3 = bLD.getCurrentPosition() - (int) (ticks);
//            bLD.setTargetPosition(newTarget3);
//            newTarget4 = bRD.getCurrentPosition() - (int) (ticks);
//            bRD.setTargetPosition(newTarget4);
//
//            fLD.setPower(Math.abs(speed));
//            fRD.setPower(Math.abs(speed));
//            bLD.setPower(Math.abs(speed));
//            bRD.setPower(Math.abs(speed));
//
//
//
//
//
//
//            fLD.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            fRD.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            bLD.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            bRD.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            runtime.reset();
//            while (opModeIsActive() &&
//                    (runtime.seconds() < timeoutS) &&
//                    (fLD.isBusy()) && bLD.isBusy()) {
//
//                telemetry.addData("Running to", " %7d", newTarget);
//                telemetry.addData("Running to", " %7d", newTarget2);
//                telemetry.addData("Running to", " %7d", newTarget3);
//                telemetry.addData("Running to", " %7d", newTarget4);
//                telemetry.addData("FLD ", fLD.getCurrentPosition());
//                telemetry.addData("FRD ", fRD.getCurrentPosition());
//                telemetry.addData("BLD ", bLD.getCurrentPosition());
//                telemetry.addData("BRD ", bRD.getCurrentPosition());
//                telemetry.update();
//
//
//            }
//           set_all_motors_zero();
//
//        }
    //  }
//    public void forward(double speed,
//                        double driveTime) {
//
//        //DcMotor.RunMode runToPosition = RUN_TO_POSITION;
//        if (opModeIsActive()) {
//
//            fLD.setPower(-Math.abs(speed));
//            fRD.setPower(-Math.abs(speed));
//            bLD.setPower(-Math.abs(speed));
//            bRD.setPower(-Math.abs(speed));
//
//            fLD.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            fRD.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            bLD.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            bRD.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            runtime.reset();
//            while (opModeIsActive() &&
//                    (runtime.seconds() < driveTime)) {
//                telemetry.addData("Runtime", runtime.milliseconds());
//                telemetry.update();
//
//            }
//            set_all_motors_zero();
//
//        }
    //}


//    public void shooter() {
//        pollenShooter.setPower(1);
//        sleep(2000);
//        pollenSorterServo.setPosition(0.2);
//        sleep(3000);
//        //sleep(500);
//        //pollenSorterServo.setPosition(0.8);
//        //sleep(1000);
//        // pollenSorterServo.setPosition(0.2);
//        //  sleep(500);
//        //  pollenSorterServo.setPosition(0.8);
//        //     sleep(1000);
//        // pollenSorterServo.setPosition(0.2);
//        //  sleep(500);
//        //  pollenSorterServo.setPosition(0.8);
//        //     sleep(1000);
//        // pollenSorterServo.setPosition(0.2);
//        //  sleep(500);
//        //  pollenSorterServo.setPosition(0.8);
//        //     sleep(1000);
//        // pollenSorterServo.setPosition(0.2);
//        pollenShooter.setPower(0);
//        pollenSorterServo.setPosition(0.8);
//
//
//    }


    public void set_all_motors_zero() {

        fLD.setPower(0);
        fRD.setPower(0);
        bRD.setPower(0);
        bLD.setPower(0);
    }

    public void straferight(double speed,
                            double ticks,
                            double timeoutS) {
        int newTarget;

        newTarget = fLD.getCurrentPosition() + (int) (ticks);
        fLD.setTargetPosition(newTarget);
        newTarget = fRD.getCurrentPosition() - (int) (ticks);
        fRD.setTargetPosition(newTarget);
        newTarget = bLD.getCurrentPosition() - (int) (ticks);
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
            telemetry.addData("Currently at ", fLD.getCurrentPosition());
            telemetry.addData("Currently at ", fRD.getCurrentPosition());
            telemetry.addData("Currently at ", bLD.getCurrentPosition());
            telemetry.addData("Currently at ", bRD.getCurrentPosition());
            telemetry.update();
        }
        set_all_motors_zero();


    }


    public void strafeleft(double speed, double ticks,
                           double timeoutS) {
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

        fLD.setPower(Math.abs(speed));
        fRD.setPower(Math.abs(speed));
        bLD.setPower(Math.abs(speed));
        bRD.setPower(Math.abs(speed));

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (fLD.isBusy())) {
            telemetry.addData("Running to", " %7d", newTarget);
            telemetry.addData("Currently at ", fLD.getCurrentPosition());
            telemetry.addData("Currently at ", fRD.getCurrentPosition());
            telemetry.addData("Currently at ", bLD.getCurrentPosition());
            telemetry.addData("Currently at ", bRD.getCurrentPosition());
            telemetry.update();
        }
        set_all_motors_zero();


    }


    public void turnLeft(double speed,
                         double ticks,
                         double timeoutS) {
        int newTarget;

        newTarget = fLD.getCurrentPosition() - (int) (ticks);
        fLD.setTargetPosition(newTarget);
        newTarget = fRD.getCurrentPosition() + (int) (ticks);
        fRD.setTargetPosition(newTarget);
        newTarget = bLD.getCurrentPosition() - (int) (ticks);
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
            telemetry.addData("Currently at ", fLD.getCurrentPosition());
            telemetry.addData("Currently at ", fRD.getCurrentPosition());
            telemetry.addData("Currently at ", bLD.getCurrentPosition());
            telemetry.addData("Currently at ", bRD.getCurrentPosition());
            telemetry.update();
        }
        set_all_motors_zero();


    }


//        public void Auto() {
//}


//        public void Auto_flower () {

     //   }
    public void intakevoid() {
        //todo idk if works yet.

        intake.setPower(1);
        sleep(9000);
        intake.setPower(0);


    }
    public void turnRight(double speed,
                          double ticks,
        double timeoutS){
        int newTarget;

        newTarget = fLD.getCurrentPosition() + (int) (ticks);
        fLD.setTargetPosition(newTarget);
        newTarget = fRD.getCurrentPosition() - (int) (ticks);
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

        fLD.setPower(Math.abs(speed));
        fRD.setPower(Math.abs(speed));
        bLD.setPower(Math.abs(speed));
        bRD.setPower(Math.abs(speed));

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (fLD.isBusy())) {
            telemetry.addData("Running to", " %7d", newTarget);
            telemetry.addData("Currently at ", fLD.getCurrentPosition());
            telemetry.addData("Currently at ", fRD.getCurrentPosition());
            telemetry.addData("Currently at ", bLD.getCurrentPosition());
            telemetry.addData("Currently at ", bRD.getCurrentPosition());
            telemetry.update();
        }
        set_all_motors_zero();


    }
    public void back(double speed,
                              double ticks,
                              double timeoutS){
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

        fLD.setPower(Math.abs(speed));
        fRD.setPower(Math.abs(speed));
        bLD.setPower(Math.abs(speed));
        bRD.setPower(Math.abs(speed));

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (fLD.isBusy())) {
            telemetry.addData("Running to", " %7d", newTarget);
            telemetry.addData("Currently at ", fLD.getCurrentPosition());
            telemetry.addData("Currently at ", fRD.getCurrentPosition());
            telemetry.addData("Currently at ", bLD.getCurrentPosition());
            telemetry.addData("Currently at ", bRD.getCurrentPosition());
            telemetry.update();
        }
        set_all_motors_zero();


    }
//    public void Auto_flower_shoot_again () {
//        //todo idk if works
//        shooter();
//        forward(0.4, 0.6);
//        strafeleft(0.5, 1.4);
//        sleep(2000);
//        turnLeft(0.3, 0.4);
//        sleep(2000);
//        //todo idk if intakeS1.setPosition(0.2); is the right one it might be intakeS1.setPosition(0.8);
//        intakeS1.setPosition(0.2);
//        //  intakeS1.setPosition(0.8);
//        sleep(2000);
//        forward(0.5,0.3,3);
//        sleep(2000);
//        intakevoid();
//        forward(0.2,538,3);
//        sleep(2000);
//        turnRight(0.3,0.4);
//        sleep(2000);
//        straferight(0.5, 1.4);
//        forward(0.2, 0.6,3);
//        sleep(2000);
//        shooter();
//        sleep(2000);
//        forward(0.2,538,3);
//        strafeleft(0.5, 1.4);
//        forward(0.5, 538,3);
//        strafeleft(0.5, 0.8);
//        straferight(0.2, 0.4);
//    }
   public void forward(double speed,
    double ticks,
    double timeoutS){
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

        fLD.setPower(Math.abs(speed));
        fRD.setPower(Math.abs(speed));
        bLD.setPower(Math.abs(speed));
        bRD.setPower(Math.abs(speed));

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (fLD.isBusy())) {
            telemetry.addData("Running to", " %7d", newTarget);
            telemetry.addData("Currently at ", fLD.getCurrentPosition());
            telemetry.addData("Currently at ", fRD.getCurrentPosition());
            telemetry.addData("Currently at ", bLD.getCurrentPosition());
            telemetry.addData("Currently at ", bRD.getCurrentPosition());
            telemetry.update();
            telemetry.update();
        }
        set_all_motors_zero();


    }
    public void shootertest(double Velocity,
                            double ticks,
                            double timeoutS){
        count=0;
        int newTarget;

        newTarget = pollenShooter.getCurrentPosition() - (int) (ticks);
        pollenShooter.setTargetPosition(newTarget);

        pollenShooter.setMode(RUN_TO_POSITION);
        runtime.reset();

        pollenShooter.setVelocity(Math.abs(Velocity));
        intake.setPower(0.5);
sleep(3000);
pollenServo.setPosition(1);

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (pollenShooter.isBusy())) {
            telemetry.addData("Running to Velocity", " %5d", newTarget);
            telemetry.addData("Currently Velocity at", pollenShooter.getVelocity()*60/28);
            telemetry.update();
        }
        set_all_motors_zero();
intake.setPower(0);
pollenServo.setPosition(0);


    }

    public void shooterside(double Velocity,
                            double ticks,
                            double timeoutS){
        count=0;
        int newTarget;

        newTarget = pollenShooter.getCurrentPosition() - (int) (ticks);
        pollenShooter.setTargetPosition(newTarget);

        pollenShooter.setMode(RUN_TO_POSITION);
        runtime.reset();

        pollenShooter.setVelocity(Math.abs(Velocity));
        intake.setPower(0.7);
        sleep(3000);
        pollenServo.setPosition(1);

        while (opModeIsActive() &&
                (runtime.seconds() < timeoutS) &&
                (pollenShooter.isBusy())) {
            telemetry.addData("Running to Velocity", " %5d", newTarget);
            telemetry.addData("Currently Velocity at", pollenShooter.getVelocity()*60/28);
            telemetry.update();
        }
        set_all_motors_zero();
        intake.setPower(0);
        pollenServo.setPosition(0);


    }

}








