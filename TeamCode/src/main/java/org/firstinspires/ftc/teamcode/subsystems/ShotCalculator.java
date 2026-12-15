package org.firstinspires.ftc.teamcode.subsystems;

import com.pedropathing.math.Pose;

public class ShotCalculator {
    public static final double hiveX = 57.6;
    public static final double topHiveY = 85.66;
    public static final double bottomHiveY = 60.5;
    public static double findAngle(Drive drive) {

        Pose currentPos = drive.pose();
        double x = currentPos.x();
        double y = currentPos.y();
        double currentAngle = currentPos.heading();
        if (currentPos.y() >= 70) {
            double yDistance = bottomHiveY - y;
            double xDistance = hiveX - x;
            double angle = Math.atan2(yDistance , xDistance);
            return angle;
        }
        else {
            double yDistance = topHiveY - y;
            double xDistance = hiveX - x;
            double angle = Math.atan2(yDistance , xDistance);
            return angle;
        }
    }



}
