package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {
    public static Follower create(HardwareMap h) {
        // return
        return new Follower (
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
    public static MecanumConfig drivetrainConfig = new MecanumConfig(
            c -> {
                c.frontLeftName.set("FrontLeftDCMotor");
                c.backLeftName.set("BackLeftDCMotor");
                c.frontRightName.set("FrontRightDCMotor");
                c.backRightName.set("BackRightDCMotor");

                c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
                c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
                c.manualBrakeMode.set(true);
            }
    );

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odo");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(4.667622123177596);
        c.yPodOffset.set(-6.51629170094888);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.4615601638904504);
                Controller secondaryTranslationalForward = Controller.proportional(0.17053414744280007);
                Controller primaryTranslationalLateral = Controller.proportional(1.6169407279660741);
                Controller secondaryTranslationalLateral = Controller.proportional(0.5974163935314869);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017255254846831287));
                c.brake.set(Controller.proportionalFeedforward(0.014666966619806593));

                c.headingFeedback.set(Controller.proportional(8.009437708005686));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.059258195636669356, 0.006208586107506534));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11206785541403722, 0.04740913362470607));
                c.quadraticBrakeCoefficients.set(Matrix.diag(5.60174222440723E-4, 0.0020255790753419957));

                c.maxAchievableForwardVelocity.set(61.35595229957829);
                c.maxAchievableStrafeVelocity.set(47.48073087623364);
                c.naturalForwardDeceleration.set(55.12321180437577);
                c.naturalStrafeDeceleration.set(91.73323974531169);
            }
    );
}