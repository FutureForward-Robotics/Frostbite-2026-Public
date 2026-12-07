package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.field.Alliance;
import org.firstinspires.ftc.teamcode.field.Route;
import org.firstinspires.ftc.teamcode.field.Waypoint;
import org.firstinspires.ftc.teamcode.field.Waypoints;
import org.firstinspires.ftc.teamcode.opmodes.ForwardOpMode;

@Autonomous
public class BottomRed1Tilt extends ForwardOpMode {
    private Robot robot;
    private Route route;
    private Command routine;

    private static Waypoint parkControl = Waypoint.red("parkControl", 11.8, 58, 0);

    @Override
    protected void configure() {
        robot = new Robot(hardwareMap, Alliance.RED, Waypoints.bottomStart);
        route = robot.drive.route(Alliance.RED, Waypoints.bottomStart);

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
                new WaitCommand(6000),
                // drive to park
                robot.drive.follow(park)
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
