package org.firstinspires.ftc.teamcode.auto;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.turtletracerlib.pathing.NamedCommands;
import org.firstinspires.ftc.teamcode.hardware.Catapult;

public class AutoCommands {
    public static void register(HardwareMap hardwareMap) {
        Catapult catapult = new Catapult(hardwareMap);

        NamedCommands.registerCommand("FireAndHold", catapult::fireAndHold); // AI hallucination failed me
        //NamedCommands.registerCommand("FireAndHold", () -> catapult.fireAndHold().schedule()); - TODO: update this to use vizuallizer marker
    }
}
