package org.firstinspires.ftc.teamcode.Flywheel;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name="KPtuner", group="Robot")
public class KpTunning extends OpMode {
    Auto_Hive_Pid_Tuning Auto_Hive_Pid_Tuning = new Auto_Hive_Pid_Tuning();

    public static double kV = 0.01;

    public  double Ks = 0.13;
    public  double KP = 0.0;

    public double goalRPM = 2600;
    // I think that goalRPM is 28 but IDK

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incrementIdx  = 2; //start at 0.001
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
            goalRPM = 28;
        }


        double currentStep = increments[incrementIdx];

        if (gamepad1.dpadUpWasPressed()) {KP +=currentStep; }
        if (gamepad1.dpadDownWasPressed()) {KP -=currentStep; }

        double feedForward = (kV * goalRPM) + Ks;
        double error = goalRPM - Auto_Hive_Pid_Tuning.getRPM();
        double feedBack = error * KP;

        Auto_Hive_Pid_Tuning.setModerPower(feedForward + feedBack);

        telemetry.addData("step","%,6f", currentStep);
        telemetry.addData("kP","%.6f", KP );
        telemetry.addData("Error", error);
        telemetry.addData("RPM", Auto_Hive_Pid_Tuning.getRPM());


    }
}
