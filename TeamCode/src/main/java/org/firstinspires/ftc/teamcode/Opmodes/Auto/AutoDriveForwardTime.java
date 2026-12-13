package org.firstinspires.ftc.teamcode.Opmodes.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystems.Drive;

@Disabled
@Autonomous(name = "AutoDriveForward", group = "Autonomous")
public class AutoDriveForwardTime extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {

        Drive drive = new Drive(hardwareMap);
        ElapsedTime timer = new ElapsedTime();

        waitForStart();
        timer.startTime();
        while (opModeIsActive() && !isStopRequested()) {
            while (timer.seconds() <= 0.8) {
                drive.BackRightDCMotor.setPower(0.8);
                drive.FrontRightDCMotor.setPower(0.8);
                drive.BackLeftDCMotor.setPower(0.8);
                drive.FrontLeftDCMotor.setPower(0.8);
            }
            drive.stopDrive();

        }

    }
}
