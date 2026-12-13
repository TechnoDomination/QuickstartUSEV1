package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.NormalizedRGBA;

import org.firstinspires.ftc.robotcore.external.Telemetry;

public class ColorSensor {

    NormalizedColorSensor colorSensor;

    public enum DetectColor {
        YELLOW,
        RED,
        BLUE,
        UNKNOWN
    }

    public ColorSensor(HardwareMap hardwareMap) {
        colorSensor = hardwareMap.get(NormalizedColorSensor.class, "ColorSensor");
        colorSensor.setGain(4);
    }

    public DetectColor getDetectedColor(Telemetry telemetry) {

        //So basically this returns the RGBA values from a value of 0-1
        // A means brightness
        //4 values returned
        NormalizedRGBA color = colorSensor.getNormalizedColors();

        //Makes sure that all the color values are the same no matter the brightness and distance from the sensor
        float normalRedVal, normalGreenVal, normalBlueVal;

        normalRedVal = color.red / color.alpha;
        normalGreenVal = color.green / color.alpha;
        normalBlueVal = color.blue / color.alpha;

        telemetry.addData("red", normalRedVal);
        telemetry.addData("green", normalGreenVal);
        telemetry.addData("blue", normalBlueVal);

        return DetectColor.UNKNOWN;

    }

}
