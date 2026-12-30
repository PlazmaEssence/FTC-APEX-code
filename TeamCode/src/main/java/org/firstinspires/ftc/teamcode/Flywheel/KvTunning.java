package org.firstinspires.ftc.teamcode.Flywheel;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp(name="KVtuner", group="Robot")
public class KvTunning extends OpMode {



    Auto_Hive_Pid_Tuning Auto_Hive_Pid_Tuning = new Auto_Hive_Pid_Tuning();

    public static double kV = 0.01;
    public  double Ks = 0.13;
    public double goalRPM = 2600;
    // I think that goalRPM is 28 but IDK

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incrementIdx  = 4; //start at 0.001
    @Override
    public void init() {
        Auto_Hive_Pid_Tuning.init(hardwareMap);


    }



    public void loop() {


        if (gamepad1.dpadRightWasPressed() && incrementIdx < 4) {
            incrementIdx++;
        }else if (gamepad1.dpadLeftWasPressed() && incrementIdx > 0){
            incrementIdx--;
        }

       if (gamepad1.a) {
           goalRPM = 2600;
       }
       else if (gamepad1.b) {
           goalRPM = 60;
       }
//he is somehow getting 0.048? AND 0.0488?

        double currentStep = increments[incrementIdx];

        if (gamepad1.dpadUpWasPressed()) {kV +=currentStep; }
        if (gamepad1.dpadDownWasPressed()) {kV -=currentStep; }

double power = (kV * goalRPM) + Ks;
        Auto_Hive_Pid_Tuning.setModerPower(power);

        telemetry.addData("step","%,6f", currentStep);
        telemetry.addData("kV","%.6f", kV );
        telemetry.addData("RPM", Auto_Hive_Pid_Tuning.getRPM());
        telemetry.addData("Ticks per Sec", Auto_Hive_Pid_Tuning.getTicksPerSec());

// this is the feed forward
    }
}


