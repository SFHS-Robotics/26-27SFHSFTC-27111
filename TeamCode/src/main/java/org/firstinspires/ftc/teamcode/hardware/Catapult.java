package org.firstinspires.ftc.teamcode.hardware;

import static com.pedropathing.ivy.groups.Groups.sequential;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
public class Catapult {
    private final DcMotorEx catapult1;
    private final DcMotorEx catapult2;
    private final ElapsedTime catapultTimer;

    private static final double SHOOT_4_POWER          = -1.00;
    private static final double SHOOT_3_POWER          = -0.96;
    private static final double SHOOT_2_POWER          = -0.89;
    private static final double SHOOT_1_POWER          = -0.85;
    private static final double CATAPULT_DOWN_POWER    =  1.0;
    private static final double CATAPULT_HOLD_POWER    =  0.0;
    private static final double catapultRunDuration    = 250;
    private static final double catapultReturnDuration = 300;

    private enum CatapultModes { UP, DOWN, HOLD }
    private CatapultModes pivotMode = CatapultModes.HOLD;

    public Catapult(HardwareMap hardwareMap) {
        catapult1 = hardwareMap.get(DcMotorEx.class, "catapult1");
        catapult2 = hardwareMap.get(DcMotorEx.class, "catapult2");

        catapult1.setDirection(DcMotor.Direction.FORWARD);
        catapult2.setDirection(DcMotor.Direction.REVERSE);
        catapultTimer = new ElapsedTime();
    }

    // 1. Full cycle: Fire -> Return Down -> Hold continuously
    public Command fireAndHold() {
        return sequential(
                fire(),
                returnDown()
        );
    }

    // 2. Shoot upward for 250ms
    public Command fire() {
        return Command.build()
                .setStart(() -> {
                    catapultTimer.reset();
                    pivotMode = CatapultModes.UP;
                    setPower(SHOOT_4_POWER);
                })
                .setDone(() -> catapultTimer.milliseconds() >= catapultRunDuration)
                .setEnd(endCondition -> stop())
                .requiring(this);
    }

    // 3. Return downward for 300ms
    public Command returnDown() {
        return Command.build()
                .setStart(() -> {
                    catapultTimer.reset();
                    pivotMode = CatapultModes.DOWN;
                    setPower(CATAPULT_DOWN_POWER);
                })
                .setDone(() -> catapultTimer.milliseconds() >= catapultReturnDuration)
                .setEnd(endCondition -> stop())
                .requiring(this);
    }

    // 4. Loop continuously holding position until interrupted by the next command
    public Command hold() {
        return Command.build()
                .setStart(() -> pivotMode = CatapultModes.HOLD)
                .setExecute(() -> setPower(CATAPULT_HOLD_POWER))
                .setDone(() -> false) // Runs every loop forever until overridden
                .setEnd(endCondition -> stop())
                .requiring(this);
    }

    public void setPower(double power) {
        catapult1.setPower(power);
        catapult2.setPower(power);
    }

    public void stop() {
        setPower(0);
    }
}
