package org.firstinspires.ftc.teamcode.Actions;

import androidx.annotation.NonNull;

import org.firstinspires.ftc.teamcode.Subsystems.Drive;
import org.firstinspires.ftc.teamcode.Subsystems.Intake;
import org.firstinspires.ftc.teamcode.Subsystems.Shooter;
import org.firstinspires.ftc.teamcode.Subsystems.Stopper;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.util.ElapsedTime;

public class CustomActions {
    Shooter shooter = Shooter.instance;
    Intake intake = Intake.instance;
    Stopper turretGate = Stopper.instance;
    public Drive drive = Drive.instance;
    public static CustomActions instance;
    public ElapsedTime runTime = new ElapsedTime();
    boolean timerStarted;
    boolean reset = timerStarted;


    //P2P p2p = new P2P(new Vector2d(0,0), 0);

    public CustomActions(HardwareMap hardwareMap) {
        instance = this;
    }

    public void update() {


        shooter.update();
        intake.update();
        turretGate.update();

    }

    public Action turretGateOpen = new Action() {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            turretGate.state = Stopper.State.OPEN;
            intake.state = Intake.State.FEED;
            //shooter.ShooterIncreaseSpeed();
            //return !turretGate.isTargetReached;
            return false;
        }
    };
    public Action turretGateClose = new Action() {
        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            turretGate.state = Stopper.State.CLOSE;
            intake.state = Intake.State.FORWARD;
            //return !turretGate.isTargetReached;
            return false;
        }
    };





}
