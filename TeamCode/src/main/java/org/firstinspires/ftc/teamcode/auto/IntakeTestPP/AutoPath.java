/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.7.1.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.auto.IntakeTestPP;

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
    private Pose testmove;
    private Pose park1;
    private Pose Drivetoshot1;
    private Pose finalPark;
    private Pose intakelineup1;
    private Pose intake2;
    private Pose point7;
    private Pose point7_line6_control1;
    private Pose point8;

    // Path chains
    private Path startPointTOtestmove;
    private Path testmoveTOpark1;
    private Path park1TODrivetoshot1;
    private Path Drivetoshot1TOfinalPark;
    private Path finalParkTOintakelineup1;
    private Path intakelineup1TOintake2;
    private Path intake2TOpoint7;
    private Path point7TOpoint8;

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
        startPoint = ctx.pose(p.of(61.000, 134.000, -90));
        testmove = ctx.pose(p.of(61.000, 117.000, 0));
        park1 = ctx.pose(p.of(10.000, 109.000, -90));
        Drivetoshot1 = ctx.pose(p.of(61.000, 117.000, -90));
        finalPark = ctx.pose(p.of(10.000, 109.000, -90));
        intakelineup1 = ctx.pose(p.of(24.000, 94.000, -90));
        intake2 = ctx.pose(p.of(24.000, 52.000, -90));
        point7 = ctx.pose(p.of(61.000, 117.000, -90));
        point7_line6_control1 = ctx.pose(p.of(7.266, 96.441, 0.0));
        point8 = ctx.pose(p.of(10.000, 109.000, -90));

        follower.setPose(startPoint);
    }

    public void buildPaths() {
        startPointTOtestmove = line(startPoint, testmove).tangent();

        testmoveTOpark1 = line(testmove, park1).constant(
                ctx.heading(Math.toRadians(-90))
        );

        park1TODrivetoshot1 = line(park1, Drivetoshot1).constant(
                ctx.heading(Math.toRadians(-90))
        );

        Drivetoshot1TOfinalPark = line(Drivetoshot1, finalPark).constant(
                ctx.heading(Math.toRadians(-90))
        );

        finalParkTOintakelineup1 = line(finalPark, intakelineup1).constant(
                ctx.heading(Math.toRadians(-90))
        );

        intakelineup1TOintake2 = line(intakelineup1, intake2).constant(
                ctx.heading(Math.toRadians(-90))
        );

        intake2TOpoint7 = curve(intake2, point7_line6_control1, point7).constant(
                ctx.heading(Math.toRadians(-90))
        );

        point7TOpoint8 = line(point7, point8).constant(
                ctx.heading(Math.toRadians(-90))
        );
    }

    public Command command() {
        buildPaths();
        return Groups.sequential(
                Groups.race(
                        Commands.waitMs(1000),
                        Groups.sequential(
                                Commands.waitMs(0),
                                Commands.instant(() -> {
                                    tracker.registerEvent("IntakeOn", 0.000);
                                    tracker.executeEvent("IntakeOn");
                                }),
                                Commands.waitMs(1000)
                        )
                ),
                PedroCommands.follow(follower, startPointTOtestmove),
                Groups.race(
                        Commands.waitMs(100),
                        Groups.sequential(
                                Commands.waitMs(10),
                                Commands.instant(() -> {
                                    tracker.registerEvent("IntakeOff", 0.096);
                                    tracker.executeEvent("IntakeOff");
                                }),
                                Commands.waitMs(90)
                        )
                ),
                PedroCommands.follow(follower, testmoveTOpark1),
                PedroCommands.follow(follower, park1TODrivetoshot1),
                Groups.race(
                        Commands.waitMs(100),
                        Groups.sequential(
                                Commands.waitMs(95),
                                Commands.instant(() -> {
                                    tracker.registerEvent("FireAndHold", 0.950);
                                    tracker.executeEvent("FireAndHold");
                                }),
                                Commands.waitMs(5)
                        )
                ),
                PedroCommands.follow(follower, Drivetoshot1TOfinalPark),
                Commands.instant(() -> {
                    tracker.clearPathEvents();
                    tracker.onParametric(0, 0.000, NamedCommands.getCommand("IntakeOn"));
                    tracker.setCurrentPath(finalParkTOintakelineup1);
                }),
                Groups.race(
                        PedroCommands.follow(follower, finalParkTOintakelineup1),
                        Commands.infinite(() -> tracker.update())
                ),
                Commands.instant(() -> {
                    tracker.clearPathEvents();
                    tracker.onParametric(0, 0.950, NamedCommands.getCommand("IntakeOff"));
                    tracker.setCurrentPath(intakelineup1TOintake2);
                }),
                Groups.race(
                        PedroCommands.follow(follower, intakelineup1TOintake2),
                        Commands.infinite(() -> tracker.update())
                ),
                PedroCommands.follow(follower, intake2TOpoint7),
                Groups.race(
                        Commands.waitMs(300),
                        Groups.sequential(
                                Commands.waitMs(285),
                                Commands.instant(() -> {
                                    tracker.registerEvent("FireAndHold", 0.950);
                                    tracker.executeEvent("FireAndHold");
                                }),
                                Commands.waitMs(15)
                        )
                ),
                PedroCommands.follow(follower, point7TOpoint8)
        );
    }
}
