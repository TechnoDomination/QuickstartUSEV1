package org.firstinspires.ftc.teamcode.Opmodes.TeleOp;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.SleepAction;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.BallsDistanceSensor;
import org.firstinspires.ftc.teamcode.SmoothGamepad;
import org.firstinspires.ftc.teamcode.Subsystems.Drive;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;
import org.firstinspires.ftc.teamcode.Actions.CustomActions;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.ArrayList;
import java.util.List;
//import org.firstinspires.ftc.teamcode.Subsystems.DoublePark;
//import org.firstinspires.ftc.teamcode.Drive;

@Config
@TeleOp(name = "TeleOp", group = "TeleOp")
public class TeleOpTest extends LinearOpMode {

    private List<Action> runningActions = new ArrayList<>();

    public Servo rgblight = null;
    private DistanceSensor distanceSensor;

    @Override
    public void runOpMode() throws InterruptedException {

         Drive drive = new Drive(hardwareMap);
         Shooter shooter = new Shooter(hardwareMap);
         Intake intake = new Intake(hardwareMap);
         Stopper stopper = new Stopper(hardwareMap);
         CustomActions customActions = new CustomActions(hardwareMap);
         SmoothGamepad smoothGamepad = new SmoothGamepad();
         ElapsedTime timer = new ElapsedTime();
         //BallsDistanceSensor ballsDistanceSensor = new BallsDistanceSensor(hardwareMap);
        //rgblight = hardwareMap.get(Servo.class, "Rgblight");
         boolean isStarted = false;
         boolean distanceSensorEnabled = true;
         double targetRPM;
         double actualRPM;


        telemetry = new MultipleTelemetry(
                telemetry,
                FtcDashboard.getInstance().getTelemetry());

        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {


            if (!isStarted) {
                shooter.state = Shooter.State.BANGBANG_CLOSE;
                intake.state = Intake.State.FORWARD;
                stopper.state = Stopper.State.CLOSE;
                isStarted = true;
                timer.startTime();
            }

            shooter.update();
            intake.update();
            stopper.update();

            drive.update(smoothGamepad.smoothGamepad(-gamepad1.left_stick_y), smoothGamepad.smoothGamepad(gamepad1.left_stick_x), smoothGamepad.smoothGamepad(gamepad1.right_stick_x));

            /*if (distanceSensorEnabled){
                double distance = ballsDistanceSensor.getFilteredDistance();
                ballsDistanceSensor.findBallAmount();
                if (ballsDistanceSensor.ballAmount == 0) {
                    rgblight.setPosition(0);
                } else if (ballsDistanceSensor.ballAmount >= 1 && ballsDistanceSensor.ballAmount < 4) {
                    rgblight.setPosition(0.38);
                } else if (ballsDistanceSensor.ballAmount >= 4) {
                    rgblight.setPosition(0.7);
                    intake.state = Intake.State.OFF;
                }

                if (!ballsDistanceSensor.distanceSensorWorking(distance)){
                    distanceSensorEnabled = false;
                }
            }*/

            //stopper
            if (gamepad1.left_bumper) {
                stopper.state = Stopper.State.CLOSE;
            }
            /*if (gamepad1.right_bumper) {
                stopper.state = Stopper.State.OPEN;
            }*/

            //shooter
            telemetry.addData(" bangbang offset", shooter.bangbangOffset);
            telemetry.update();
            if (gamepad1.y) {
                shooter.bangbangOffset+=0.005;
            }
            if (gamepad1.a) {
                shooter.bangbangOffset-=0.005;
            }

            //intake
            if (gamepad1.dpad_up) {
                intake.state = Intake.State.FORWARD;
            }
            if (gamepad1.dpad_down) {
                intake.state = Intake.State.BACKWARD;
            }
            if (gamepad1.dpad_left) {
                intake.state = Intake.State.OFF;
            }
            if (gamepad1.dpad_right) {
                intake.state = Intake.State.SLOWDOWN;
            }

            TelemetryPacket packet = new TelemetryPacket();

            // update running actions
            List<Action> newActions = new ArrayList<>();
            for (Action action : runningActions) {
                action.preview(packet.fieldOverlay());
                if (action.run(packet)) {
                    newActions.add(action);
                }
            }
            runningActions = newActions;

            if (gamepad1.right_bumper) {
                runningActions.add(new SequentialAction(

                        customActions.turretGateOpen,
                        customActions.
                        new SleepAction(1.5),
                        customActions.turretGateClose

                ));
                //ballsDistanceSensor.ballAmount = 0;
            }

            targetRPM = shooter.targetRPM;
            actualRPM = ((shooter.ShooterMotorLeft.getVelocity()/28) * 60);


            telemetry.addData("Shooter Telemetry: ", shooter.getShooterTelemetry());
            telemetry.addData("Intake Telemetry" , intake.getIntakeTelemetry());
            telemetry.addData("Stopper Telemetry" , stopper.getTurretGateTelemetry());
            telemetry.addData("Shooter target RPM", targetRPM);
            telemetry.addData("Shooter actual RPM", actualRPM);
            telemetry.update();

        }
    }
}
