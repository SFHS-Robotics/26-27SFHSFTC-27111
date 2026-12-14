package org.firstinspires.ftc.teamcode;
//Make sure this matches your file location

import com.pedropathing.math.Pose;
import com.turtletracerlib.auto.Alliance;
import com.turtletracerlib.auto.AutoContext;
import com.turtletracerlib.auto.AutoSelection;

public class OpModeStorage {
    public static Pose autonomousEndPose = new Pose(0, 0, 0);
    // default pose to avoid null errors
    public static AutoContext autoContext = null;

    // Safe helper for TeleOp if Auto didn't run
    public static Pose mirrorPose(Pose pose) {
        if (autoContext != null) {
            return autoContext.pose(pose);
        }
        // Fallback if TeleOp is run standalone without Auto
        return pose;
    }

    public static Alliance getAlliance() {
        return autoContext != null ? autoContext.alliance() : AutoSelection.alliance();
    }
}