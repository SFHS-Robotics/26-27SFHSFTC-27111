

package org.firstinspires.ftc.teamcode.auto.WaitAndShootPP;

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

import org.firstinspires.ftc.teamcode.hardware.Catapult;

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
  private Pose DriveToPark;
  private Pose DriveToPark_line0_control1;
private Catapult catapult;
  // Path chains
  private Path startPointTODriveToPark;

  public AutoPath(
          final Follower follower,
          HardwareMap hw,
          AutoContext autoContext
  ) throws IOException {
    this.follower = follower;
    // Drawn for the red alliance, and mirrored when the driver picks the other one.
    catapult = new Catapult(hw); // hack to force catapult to shoot without the tracker. TODO:Remove


    tracker = new ProgressTracker(follower, null);
    this.ctx = autoContext
            .drawnFor(Alliance.RED)
            .mirroring(MirrorPolicy.FOLLOW_ALLIANCE);
    AutoSelection.record(ctx); // The alliance it runs for, and whether it's mirrored, for TeleOp


    // Load poses
    startPoint = ctx.pose(p.of(61.000, 134.000, -90));
    DriveToPark = ctx.pose(p.of(14, 125, 0));
    DriveToPark_line0_control1 = ctx.pose(p.of(70.000, 103.000, 0.0));

    follower.setPose(startPoint);
  }

  public void buildPaths() {
    startPointTODriveToPark = curve(
            startPoint,
            DriveToPark_line0_control1,
            DriveToPark
    ).linear(ctx.heading(Math.toRadians(-90)), ctx.heading(Math.toRadians(0)));
  }

  public Command command() {
    buildPaths();
    return Groups.sequential(

            Commands.waitMs(10000),
            Commands.instant(() -> {
              //tracker.registerEvent("FireAndHold", 0.000);
              //tracker.executeEvent("FireAndHold");
              catapult.fireAndHold().schedule(); // hack to schedule it directly
            }),
            Commands.waitMs(500),
            PedroCommands.follow(follower, startPointTODriveToPark)
    );
  }
}


