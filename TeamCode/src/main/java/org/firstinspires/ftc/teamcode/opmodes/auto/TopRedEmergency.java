package org.firstinspires.ftc.teamcode.opmodes.auto;

import static org.firstinspires.ftc.teamcode.field.Waypoints.topPark;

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
public class TopRedEmergency extends ForwardOpMode{
    private Robot robot;

    private Route route;

    private Command routine;
    @Override
    protected void configure(){
        robot = new Robot(hardwareMap, Alliance.RED, Waypoints.topEmergencyStart);
        route = robot.drive.route(Alliance.RED, Waypoints.topEmergencyStart);

        Path park = route.lineTo(topPark);

        routine = new SequentialCommandGroup(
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
