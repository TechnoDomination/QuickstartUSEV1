package org.firstinspires.ftc.teamcode.Subsystems;

//import com.acmerobotics.roadrunner.SleepAction;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

public class Intake {
    public static Intake instance;
    public DcMotorEx IntakeMotorRight;
    public DcMotorEx IntakeMotorLeft;
    public State state = State.OFF;
    public boolean isTargetReached = false;
    private static ElapsedTime timer = new ElapsedTime();
    public static final double NEW_P = 50;
    public static final double NEW_I = 0.0;
    public static final double NEW_D = 0.0;
    public static final double NEW_F = 0.51954758;
    PIDFCoefficients pidfNew = new PIDFCoefficients(NEW_P, NEW_I, NEW_D, NEW_F);

    public Intake(HardwareMap hardwareMap) {
        IntakeMotorRight = hardwareMap.get(DcMotorEx.class, "IntakeMotorRight");
        IntakeMotorLeft = hardwareMap.get(DcMotorEx.class, "IntakeMotorLeft");
        IntakeMotorRight.setDirection(DcMotorSimple.Direction.FORWARD);
        IntakeMotorLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        IntakeMotorRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        IntakeMotorLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        IntakeMotorRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        IntakeMotorLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        IntakeMotorRight.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfNew);
        IntakeMotorLeft.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, pidfNew);
        instance = this;
    }

    public void setVelocityRPM(double targetRPM) {
        // Prevent setting a velocity above the motor's capability.
        // Convert RPM to ticks per second.
        double targetVelocityTPS = (targetRPM / 60) * 28;
        IntakeMotorRight.setVelocity(targetVelocityTPS);
        IntakeMotorLeft.setVelocity(targetVelocityTPS);
        //ShooterMotorRight.setVelocity(targetVelocityTPS);
    }

    public void stopMotor() {
        IntakeMotorRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        IntakeMotorRight.setPower(0.0);
    }

    public enum State {
        OFF,
        FORWARD,
        FEED,
        BACKWARD,
        SLOWDOWN,
        REST,
        FULLSPEED
    }

    public void update() {

        switch (state) {
            case OFF:
                IntakeMotorRight.setPower(0);
                IntakeMotorLeft.setPower(0);
                break;
            case FORWARD:
                setVelocityRPM(1150);
                break;
            case FEED:
                setVelocityRPM(1800);
                break;
            case BACKWARD:
                setVelocityRPM(-1000);
                break;
            case SLOWDOWN:
                setVelocityRPM(100);
                break;
            case REST:
                setVelocityRPM(0);
                break;
            case FULLSPEED:
                setVelocityRPM(6000);
                break;
        }

        if (IntakeMotorRight.getCurrent(CurrentUnit.AMPS) > 7.5)
        {
            state = State.SLOWDOWN;
            timer.reset();
        }

        if (state == State.SLOWDOWN && timer.seconds() > 0.5){
            state = State.FORWARD;
        }




        /*if ((state == State.FORWARD) && ((IntakeMotor.getCurrent(CurrentUnit.AMPS) > 5 || IntakeMotor.getCurrent(CurrentUnit.AMPS) > 5))){
            state = State.REST;
            new SleepAction(0.1);
            IntakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            state = State.FORWARD;
        }*/


        if (state == State.OFF && IntakeMotorRight.getPower() == 0) {
            isTargetReached = true;
        } else if (state == State.FORWARD && IntakeMotorRight.getVelocity() >= 200) {
            isTargetReached = true;
        } else if (state == State.FEED && IntakeMotorRight.getVelocity() >= 450) {
            isTargetReached = true;
        } else if (state == State.BACKWARD && IntakeMotorRight.getVelocity() >= 200) {
            isTargetReached = true;
        } else {
            isTargetReached = false;
        }

    }

    public String getIntakeTelemetry(){
        String telemetry = "";
        telemetry = telemetry + "\n Intake Motor Amps = " + IntakeMotorRight.getCurrent(CurrentUnit.AMPS);
        telemetry = telemetry + "\n Intake Velocity = " + IntakeMotorRight.getVelocity();
        telemetry = telemetry + "\n Shooter RPM = " +((IntakeMotorRight.getVelocity()/28) * 60);
        telemetry = telemetry + "\n ";
        return telemetry;
    }
}
