package org.firstinspires.ftc.teamcode;



import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

public class HardwareMapConfig {


    private static final double MAX_VOLTS = 3.3;
    private static final double MAX_DISTANCE_MM = 1000.0;

    double target_distance;
    private ElapsedTime runtime = new ElapsedTime();
    private static DcMotorEx bLD = null;
    private static DcMotorEx bRD = null;
    private static DcMotorEx fLD = null;
    private static DcMotorEx fRD = null;


    private static DcMotorEx intake = null;


    double intakepower = 1;

    boolean sense = true;
    boolean toggle;
    // todo maybe 3500/60 * 28

    double velocity = 2500 / 60 * 28;

    double quick_speed_maybe = 3000 / 60 * 28;

    private static AnalogInput laserAnalog;
    private static Servo intakeS1 = null;
    int count = 0;


    // Sensor scale: 3.3V corresponds to 1000 mm


    private static Servo pollenServo = null;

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
    private static DcMotorEx pollenShooter = null;


    public static void init(HardwareMap hwMap) {


        intake = hwMap.get(DcMotorEx.class, "intake");
        laserAnalog = hwMap.get(AnalogInput.class, "laserAnalogInput");
        intakeS1 = hwMap.get(Servo.class, "InS1");
        fLD = hwMap.get(DcMotorEx.class, "fld");
        fRD = hwMap.get(DcMotorEx.class, "frd");
        bLD = hwMap.get(DcMotorEx.class, "bld");
        bRD = hwMap.get(DcMotorEx.class, "brd");
        pollenShooter = hwMap.get(DcMotorEx.class, "pS");

        pollenServo = hwMap.get(Servo.class, "sorterP");
    }
}
