package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name="tuner", group="Robot")
public class tuner extends OpMode {







        Auto_Hive_Pid_Tuning Auto_Hive_Pid_Tuning = new Auto_Hive_Pid_Tuning();

        public static double kS = 0.13;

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

            double currentStep = increments[incrementIdx];

            if (gamepad1.dpadUpWasPressed()) {kS +=currentStep; }
            if (gamepad1.dpadDownWasPressed()) {kS -=currentStep; }


            Auto_Hive_Pid_Tuning.setModerPower(kS);

            telemetry.addData("step","%,6f", currentStep);
            telemetry.addData("kS","%.6f", kS );
            telemetry.addData("RPM", Auto_Hive_Pid_Tuning.getRPM());
            telemetry.addData("Ticks per Sec", Auto_Hive_Pid_Tuning.getTicksPerSec());


        }
    }






