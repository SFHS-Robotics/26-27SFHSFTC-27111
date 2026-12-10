package org.firstinspires.ftc.teamcode.hardware;

import static com.qualcomm.hardware.rev.RevHubOrientationOnRobot.xyzOrientation;

import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.teamcode.pedro.Constants;

//OmniDrive might get complicated
public class OmniDrivePedro {

    private final ElapsedTime runtime = new ElapsedTime();
    private final String LEFT_FRONT_DRIVE = "left_front_drive";
    private final String LEFT_BACK_DRIVE = "left_back_drive";
    private final String RIGHT_FRONT_DRIVE = "right_front_drive";
    private final String RIGHT_BACK_DRIVE = "right_back_drive";
    private final Telemetry telemetry;
    public DcMotor leftFrontDrive;
    public DcMotor leftBackDrive;
    public DcMotor rightFrontDrive;
    public DcMotor rightBackDrive;
    private Follower follower;

    //IMU is an acronym for something you will have to google, it handles all the positioning stuff for holonomic driving to work
    public IMU imu;

    // chonky ahh constructor
    public OmniDrivePedro(LinearOpMode op) {

        telemetry = op.telemetry;
        leftFrontDrive = op.hardwareMap.get(DcMotor.class, LEFT_FRONT_DRIVE);
        leftBackDrive = op.hardwareMap.get(DcMotor.class, LEFT_BACK_DRIVE);
        rightFrontDrive = op.hardwareMap.get(DcMotor.class, RIGHT_FRONT_DRIVE);
        rightBackDrive = op.hardwareMap.get(DcMotor.class, RIGHT_BACK_DRIVE);
        imu = op.hardwareMap.get(IMU.class, "imu");

        // To drive forward, one motor must be reversed because the axles point in opposite directions

        leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
        leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
        rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
        rightBackDrive.setDirection(DcMotor.Direction.FORWARD); // Originally FORWARD

        leftFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBackDrive.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        double xRotation = 0;  // enter the desired X rotation angle here.
        double yRotation = 0;  // enter the desired Y rotation angle here.
        double zRotation = 0;  // enter the desired Z rotation angle here.
        follower = Constants.create(op.hardwareMap);

        Orientation hubRotation = xyzOrientation(xRotation, yRotation, zRotation);

        //this lets the IMU know all the stuff needed for forward to be forward (IMPORTANT)
        IMU.Parameters parameters = new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        hubRotation
                )
        );
        imu.initialize(parameters); //TODO Parameters may have to be changed for Everybot
    }

    //our field centric drive. it has some simple trig, hope you know what a radian is
    public void driveFirstPerson(double driveY, double driveX, double turn) {
        DrivePowers powers = ManualDrive.fieldCentric(
                driveY,
                driveX,
                turn,
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
        follower.update();
    }
}
