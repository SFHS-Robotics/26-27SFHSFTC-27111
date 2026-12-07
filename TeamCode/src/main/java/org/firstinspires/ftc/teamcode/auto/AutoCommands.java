package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.turtletracerlib.pathing.NamedCommands;
import org.firstinspires.ftc.teamcode.hardware.Catapult;
import org.firstinspires.ftc.teamcode.hardware.Intake;

public class AutoCommands {
    public static void register(HardwareMap hardwareMap) {
        Catapult catapult = new Catapult(hardwareMap);
        Intake intake = new Intake(hardwareMap);

        // Register the commands so they can be picked up by the visualizer
        NamedCommands.registerCommand("FireAndHold", () -> catapult.fireAndHold().schedule());
        NamedCommands.registerCommand("IntakeOn", () -> intake.intakeOn().schedule());
        NamedCommands.registerCommand("IntakeOff", () -> intake.intakeOff().schedule());
    }
}
