package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.field.Alliance;
import org.firstinspires.ftc.teamcode.field.Route;
import org.firstinspires.ftc.teamcode.field.Waypoint;
import org.firstinspires.ftc.teamcode.field.Waypoints;
import org.firstinspires.ftc.teamcode.opmodes.ForwardOpMode;

@Autonomous
public class BottomRed1TiltFlower extends ForwardOpMode {
    private Robot robot;
    private Route route;
    private Command routine;

    private static Waypoint flowControl = Waypoint.red("flowControl", 16.5, 20.43, 0);
    private static Waypoint topShotControl = Waypoint.red("topShotControl", 36.53, 66.23, 0);
    private static Waypoint parkControl = Waypoint.red("parkControl", 45.21, 84.58, 0);

    @Override
    protected void configure() {
        robot = new Robot(hardwareMap, Alliance.RED, Waypoints.bottomStart);
        route = robot.drive.route(Alliance.RED, Waypoints.bottomStart);

        Path flow = route.curveTo(Waypoints.flowCollect, flowControl);
        Path topShot = route.curveTo(Waypoints.topShot, topShotControl);
        Path park = route.curveTo(Waypoints.park, parkControl);


        routine = new SequentialCommandGroup(
                // ramp up shooter
                robot.shooter.spinUp(),
                new WaitCommand(1000),
                // shoot
                // open the blocker and give the servo time to move, same as the teleop shoot binding
                robot.transfer.undeployBlocker(),
                robot.intake.start(),
                new WaitCommand(750),
                robot.transfer.feed(),
                new WaitCommand(2900),
                // drive to park
                robot.transfer.deployBlocker(),
                robot.drive.follow(flow),
                new WaitCommand(1250),
                // add flowerMech somewhere here
                robot.intake.start(),

                robot.drive.follow(topShot),
                new WaitCommand(3650),
                robot.shooter.spinUp(),
                new WaitCommand(1000),
                robot.transfer.undeployBlocker(),
                robot.intake.start(),
                new WaitCommand(750),
                robot.drive.follow(park),
                new WaitCommand(2850)


        );

    }


    // Before Play, "odometry" must match "expected". If it doesn't, the robot will not drive
    // the path as drawn.
    @Override
    public void initialize_loop() {
        super.initialize_loop();
        Pose expected = Waypoints.bottomStart.pose(Alliance.RED);
        Pose actual = robot.drive.followerPose();
        telemetry.addData("expected", "x %.1f  y %.1f  heading %.0f",
                expected.x(), expected.y(), Math.toDegrees(expected.heading()));
        telemetry.addData("odometry", "x %.1f  y %.1f  heading %.0f",
                actual.x(), actual.y(), Math.toDegrees(actual.heading()));
        telemetry.update();
    }

    @Override
    public void preRun() {
        schedule(routine);
    }
}
