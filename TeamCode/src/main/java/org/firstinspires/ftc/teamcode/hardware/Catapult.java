package org.firstinspires.ftc.teamcode.hardware;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Catapult{
    private final DcMotorEx catapult1;
    private final DcMotorEx catapult2;
    public Catapult(HardwareMap hardwareMap) {
        catapult1 = hardwareMap.get(DcMotorEx.class, "catapult1");
        catapult2 = hardwareMap.get(DcMotorEx.class, "catapult2");


        catapult1.setDirection(DcMotor.Direction.FORWARD);
        catapult2.setDirection(DcMotor.Direction.REVERSE);

    }

    // Hardware



    private ElapsedTime catapultTimer = new ElapsedTime();



    // Helper method to set both motors at once
    public void setPower(double power) {
        catapult1.setPower(power);
        catapult2.setPower(power);
    }


    // Safety method
    public void stop() {
        setPower(0);
    }
}
