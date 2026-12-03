/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.7.1.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.auto.ShootAndDrivePPRed;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.path;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.ivy.groups.Groups;
import com.pedropathing.ivy.pedro.PedroCommands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.turtletracerlib.pathing.NamedCommands;
import com.turtletracerlib.pathing.ProgressTracker;
import java.io.IOException;

/**
 * Call {@code Scheduler.reset();} in init(), start it with
 * {@code new AutoPath(follower, hardwareMap).command().schedule();}, and call
 * {@code follower.update();} and {@code Scheduler.execute();} every loop.
 */
public class AutoPath {

    private final Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    private ProgressTracker tracker;

    // Poses
    private Pose startPoint;
    private Pose DriveToShoot;
    private Pose DriveToShoot_line0_control1;

    // Path chains
    private Path startPointTODriveToShoot;

    public AutoPath(final Follower follower, HardwareMap hw) throws IOException {
        this.follower = follower;

        tracker = new ProgressTracker(follower, null);

        // Load poses
        startPoint = p.of(63.000, 10.000, 90);
        DriveToShoot = p.of(17.007, 102.130, 90);
        DriveToShoot_line0_control1 = p.of(17.228, 36.816, 0.0);

        follower.setPose(startPoint);
    }

    public void buildPaths() {
        startPointTODriveToShoot = curve(
                startPoint,
                p.of(17.228, 36.816, 0.0),
                DriveToShoot
        ).constant(Math.toRadians(90));
    }

    public Command command() {
        buildPaths();
        return Groups.sequential(
                Groups.race(
                        Commands.waitMs(1000),
                        Groups.sequential(
                                Commands.waitMs(0),
                                Commands.instant(() -> {
                                    tracker.registerEvent("FireAndHold", 0.000);
                                    tracker.executeEvent("FireAndHold");
                                }),
                                Commands.waitMs(1000)
                        )
                ),
                PedroCommands.follow(follower, startPointTODriveToShoot)
        );
    }
}
