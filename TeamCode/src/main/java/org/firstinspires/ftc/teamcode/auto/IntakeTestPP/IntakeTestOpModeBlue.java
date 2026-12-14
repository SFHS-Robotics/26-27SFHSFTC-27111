package org.firstinspires.ftc.teamcode.auto.IntakeTestPP;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.turtletracerlib.auto.Alliance;
import com.turtletracerlib.auto.AutoContext;

import org.firstinspires.ftc.teamcode.OpModeStorage;
import org.firstinspires.ftc.teamcode.auto.AutoCommands;
import org.firstinspires.ftc.teamcode.auto.IntakeTestPP.AutoPath;
import org.firstinspires.ftc.teamcode.hardware.Catapult;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.io.IOException;

@Autonomous(name = "Intake Test Blue", group = "Autonomous")
@Configurable // Panels support (optional)
@Disabled
public class IntakeTestOpModeBlue extends com.qualcomm.robotcore.eventloop.opmode.OpMode {

    private Follower follower;
    private Command autoCommand;
    private TelemetryManager panelsTelemetry;
    private Catapult catapult;
    private AutoContext ctx;

    @Override
    public void init() {
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

        // 1. Reset Ivy's scheduler so nothing carries over from previous runs
        Scheduler.reset();

        // 2. Register all Turtle Tracer event marker commands BEFORE building AutoPath
        AutoCommands.register(hardwareMap);

        // 3. Initialize Pedro Pathing follower
        follower = Constants.create(hardwareMap);

        // 4. Build the exported Turtle Tracer Ivy command (do NOT schedule yet)
        this.ctx = AutoContext.forAlliance(Alliance.BLUE, Alliance.RED);


        try {
            AutoPath autoPath = new AutoPath(follower, hardwareMap,     AutoContext.forAlliance(Alliance.BLUE, Alliance.RED)); // 1st arg is the allience the opmode is for, 2nd arg is the one the path was made for
            autoCommand = autoPath.command();
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize AutoPath", e);
        }

        panelsTelemetry.debug("Status", "Initialized");
        panelsTelemetry.update(telemetry);
    }

    @Override
    public void start() {
        // 5. Schedule the command ONLY when Play is pressed
        if (autoCommand != null) {
            autoCommand.schedule();
        }
    }

    @Override
    public void loop() {
        // 6. Update loop
        follower.update();
        Scheduler.execute();

        // Telemetry
        panelsTelemetry.debug("X", follower.pose().x());
        panelsTelemetry.debug("Y", follower.pose().y());
        panelsTelemetry.debug("Heading", follower.pose().heading());
        panelsTelemetry.update(telemetry);
    }

    @Override
    public void stop() {
        //reset the queue
        if (follower != null) {
            OpModeStorage.autonomousEndPose = follower.pose();
            OpModeStorage.autoContext = ctx;
        }
        Scheduler.reset();
    }
}
