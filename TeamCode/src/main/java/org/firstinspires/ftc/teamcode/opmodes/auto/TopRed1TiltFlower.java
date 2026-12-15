package org.firstinspires.ftc.teamcode.opmodes.auto;

import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.robocol.Command;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.field.Alliance;
import org.firstinspires.ftc.teamcode.field.Route;
import org.firstinspires.ftc.teamcode.field.Waypoint;
import org.firstinspires.ftc.teamcode.field.Waypoints;
import org.firstinspires.ftc.teamcode.opmodes.ForwardOpMode;

@Autonomous
public class TopRed1TiltFlower extends ForwardOpMode {

    private Robot robot;

    private Route route;

    private SequentialCommandGroup routine;

    private static Waypoint collectControl1 = Waypoint.red("collectControl1", 52.26, 85.15, 0);

    private static Waypoint collectControl2 = Waypoint.red("collectControl2", 45.04, 127.53, 0);

    private static Waypoint parkControl = Waypoint.red("parkControl", 16.95, 110.18, 0);

    @Override
    protected void configure() {
        robot = new Robot(hardwareMap, Alliance.RED, Waypoints.topStart);
        route = robot.drive.route(Alliance.RED, Waypoints.topStart);

        Path flower = route.curveTo(Waypoints.topFlowerCollecting, collectControl1, collectControl2);
        Path park = route.curveTo(Waypoints.topPark, parkControl);

        routine = new SequentialCommandGroup(
                robot.shooter.spinUp(),
                new WaitCommand(3000),
                robot.transfer.undeployBlocker(),
                robot.transfer.feed(),
                robot.drive.follow(flower),
                new WaitCommand(4000),
                robot.drive.follow(park)
        );
    }
    @Override
    public void initialize_loop() {
        super.initialize_loop();
        Pose expected = Waypoints.topStart.pose(Alliance.RED);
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
