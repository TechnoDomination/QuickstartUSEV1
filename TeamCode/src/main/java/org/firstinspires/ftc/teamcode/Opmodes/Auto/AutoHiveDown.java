package org.firstinspires.ftc.teamcode.Opmodes.Auto;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.PedroPathingStorePose;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;


@Autonomous(name = "AutoPark", group = "Autonomous")
public class AutoHiveDown extends LinearOpMode {

    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();

    private final Pose startPose = p.of(0, 0, 0);
    private final Pose secondPose = p.of(17,0,0);
    //private final Pose lastPose = p.of(30,-60,0);

    private Path goToSecondPos() {
        return line(startPose, secondPose).linear(startPose, secondPose);
    }
   /* private Path goFromFirstToLast() {
        return curve(startPose, secondPose, lastPose).linear(startPose, lastPose);
    }*/


    private Command autoRoutine() {
        return sequential(
                waitMs(500),
                follow(follower, goToSecondPos())
        );
    }

    @Override
    public void runOpMode() throws InterruptedException {

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        Scheduler.reset();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive() && !isStopRequested())  {
            follower.update();
            Scheduler.execute();
            telemetry.addData("X", follower.pose().x());
            telemetry.addData("Y", follower.pose().y());
            telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
            telemetry.addData("Follower Mode", follower.mode());
            telemetry.update();

            // Store current pose every loop tick
            PedroPathingStorePose.endXVal = follower.pose().x();
            PedroPathingStorePose.endYVal = follower.pose().y();
            PedroPathingStorePose.endHeadingVal = follower.pose().heading();
            telemetry.addData("End x:" , PedroPathingStorePose.endXVal);
            telemetry.addData("End y:" , PedroPathingStorePose.endYVal);
            telemetry.addData("End heading:" , PedroPathingStorePose.endHeadingVal);
            telemetry.update();
        }
    }
}

