package org.firstinspires.ftc.teamcode;

public class Constants {

    public static class IntakeConstants {
        public static double DistanceCM = 8;
    }

    public static class ShooterConstants {
        public static double TargetVelocity = 2600 * ConversionConstants.RPMtoTICKS; // 2600 rpm in ticks
    }

    public static class ConversionConstants {
        public static double RPMtoTICKS = 28.0/60.0; //converts rpm to ticks when multiplied
    }


}
