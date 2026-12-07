package org.firstinspires.ftc.teamcode.hardware;

import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class Intake {
    private final DcMotorEx intake;
    private static final double INTAKE_IN_POWER  =  1.0;
    private static final double INTAKE_OUT_POWER = -1.0;



    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
    }

    // 1. Full cycle: Fire -> Return Down -> Hold continuously


    // 2. Shoot upward for 250ms
    public Command intakeOn() {
        return Command.build()
                .setStart(() -> {

                    intake.setPower(INTAKE_IN_POWER);
                })
                .setDone(() -> false)
                .setEnd(endCondition -> stop())
                .requiring(intake);
    }
    public Command intakeOff() {
        return Command.build()
                .setStart(() -> {

                    intake.setPower(0);
                })
                .setDone(() -> false)
                .setEnd(endCondition -> stop())
                .requiring(intake);
    }

    // 3. Return downward for 300ms


    // 4. Loop continuously holding position until interrupted by the next command



    public void stop() {
        intake.setPower(0);
    }
}
