/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.7.1.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.auto.ShootAndDrivePP;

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
import com.turtletracerlib.auto.Alliance;
import com.turtletracerlib.auto.AutoContext;
import com.turtletracerlib.auto.AutoSelection;
import com.turtletracerlib.auto.MirrorPolicy;
import com.turtletracerlib.pathing.NamedCommands;
import com.turtletracerlib.pathing.ProgressTracker;
import java.io.IOException;

/**
 * Call {@code Scheduler.reset();} in init(), start it with
 * {@code new AutoPath(follower, hardwareMap, ctx).command().schedule();}, and call
 * {@code follower.update();} and {@code Scheduler.execute();} every loop.
 */
public class AutoPath {

    private final Follower follower;
    private final AutoContext ctx; // The driver's alliance, for paths drawn for RED
    private final PoseFactory p = PoseFactory.degrees();
    private ProgressTracker tracker;

    // Poses
    private Pose startPoint;
    private Pose DriveToShoot;
    private Pose DriveToShoot_line0_control1;

    // Path chains
    private Path startPointTODriveToShoot;

    public AutoPath(
            final Follower follower,
            HardwareMap hw,
            AutoContext autoContext
    ) throws IOException {
        this.follower = follower;
        // Drawn for the red alliance, and mirrored when the driver picks the other one.
        this.ctx = autoContext
                .drawnFor(Alliance.RED)
                .mirroring(MirrorPolicy.FOLLOW_ALLIANCE);
        AutoSelection.record(ctx); // The alliance it runs for, and whether it's mirrored, for TeleOp

        tracker = new ProgressTracker(follower, null);

        // Load poses
        startPoint = ctx.pose(p.of(63.000, 10.000, 90));
        DriveToShoot = ctx.pose(p.of(17.007, 102.130, 0));
        DriveToShoot_line0_control1 = ctx.pose(p.of(17.228, 36.816, 0.0));

        follower.setPose(startPoint);
    }

    public void buildPaths() {
        startPointTODriveToShoot = curve(
                startPoint,
                DriveToShoot_line0_control1,
                DriveToShoot
        ).linear(ctx.heading(Math.toRadians(90)), ctx.heading(Math.toRadians(0)));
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
