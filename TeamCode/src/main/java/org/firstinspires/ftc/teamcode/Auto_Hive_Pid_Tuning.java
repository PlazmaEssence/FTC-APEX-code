package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;


public class Auto_Hive_Pid_Tuning  {

    private DcMotorEx sR1;

    private Servo pollon;

    private double encoderCMP = 28;
//todo 37:28
    private double gearRatio = 28;

    private double kV, kS, kp;
//
    public void init(HardwareMap hwMap) {
        sR1 = hwMap.get(DcMotorEx.class, "pS");
        pollon = hwMap.get(Servo.class, "sorterN");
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
