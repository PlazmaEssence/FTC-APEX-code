package org.firstinspires.ftc.teamcode.Flywheel;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Constants;

//THE KV IS WHAT HE GOT BTW
public class Auto_Hive_Pid_Tuning  {

    private DcMotorEx sR1;

    private Servo pollon;

    private double encoderCMP = 28;
//todo 37:28
    private double gearRatio = 1;

   // not 0.13 i dont think
   private double kS=0.13, Kv = 0.000488 , kp;

//
    public void init(HardwareMap hwMap) {

        sR1 = hwMap.get(DcMotorEx.class, "pS");
        pollon = hwMap.get(Servo.class, "sorterP");
        sR1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        sR1.setDirection(DcMotorSimple.Direction.REVERSE);

    }

public void setModerPower(double power){
      sR1.setPower(power);
    }
public double getTicksPerSec(){
        return sR1.getVelocity();
}
public double getRPM(){
      return ((getTicksPerSec()/encoderCMP) * 60) / gearRatio;
}

}
