package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class RobotHardware {

    /* Declare OpMode members. */
    private LinearOpMode myOpMode = null;   // gain access to methods in the calling OpMode.

    // Define Motor and Servo objects  (Make them private so they can't be accessed externally)
    public DcMotor LeftFrontMotor = null;
    public DcMotor RightFrontMotor  = null;
    public DcMotor LeftRearMotor = null;
    public DcMotor RightRearMotor = null;
    public DcMotor IntakeMotor = null;
    public DcMotor PollenMotor = null;
    public DcMotor NectorMotor = null;
    public DcMotor BallPusher = null;

    public Servo NectorOpener = null;
    public Servo PollenOpener = null;
    public Servo IntakeRelease = null;
    public Servo IntakeRelease2 = null;
    public Servo BallMover = null;
    // Create an instance of the sensor
    GoBildaPinpointDriver pinpoint;

    // Define a constructor that allows the OpMode to pass a reference to itself.
    public RobotHardware (LinearOpMode opmode) {
        myOpMode = opmode;
    }

    // Constants
    public double NECTOR_OPEN_VALUE = 0.5;
    public double NECTOR_CLOSED_VALUE = 0.8;
    public double POLLEN_OPEN_VALUE = 0.8;
    public double POLLEN_CLOSED_VALUE = 0.5;
    public double NECTER_SPEED = .52;
    public double POLLEN_SPEED = .48;
    public double INTAKE_LOCK = .1;
    public double INTAKE_UNLOCK = .8;
    public double INTAKE2_UP = 0;
    public double INTAKE2_DOWN = 1;

    /**
     * Initialize all the robot's hardware.
     * This method must be called ONCE when the OpMode is initialized.
     * <p>
     * All of the hardware devices are accessed via the hardware map, and initialized.
     */
    public void init()    {
        // Define and Initialize Motors (note: need to use reference to actual OpMode).
        LeftFrontMotor = myOpMode.hardwareMap.get(DcMotor.class, "LeftFrontMotor");
        RightFrontMotor = myOpMode.hardwareMap.get(DcMotor.class, "RightFrontMotor");
        LeftRearMotor  = myOpMode.hardwareMap.get(DcMotor.class, "LeftRearMotor");
        RightRearMotor = myOpMode.hardwareMap.get(DcMotor.class, "RightRearMotor");
        IntakeMotor = myOpMode.hardwareMap.get(DcMotor.class,"IntakeMotor");
        PollenMotor = myOpMode.hardwareMap.get(DcMotor.class,"PollenMotor");
        NectorMotor = myOpMode.hardwareMap.get(DcMotor.class,"NectorMotor");
        BallPusher = myOpMode.hardwareMap.get(DcMotor.class,"BallPusher");


        NectorOpener = myOpMode.hardwareMap.get(Servo.class, "NectorOpener");
        PollenOpener = myOpMode.hardwareMap.get(Servo.class, "PollenOpener");
        IntakeRelease = myOpMode.hardwareMap.get(Servo.class, "IntakeRelease");
        IntakeRelease2 = myOpMode.hardwareMap.get(Servo.class, "IntakeRelease2");
        BallMover = myOpMode.hardwareMap.get(Servo.class, "BallMover");

        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
        // Pushing the left stick forward MUST make robot go forward. So adjust these two lines based on your first test drive.
        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
        LeftFrontMotor.setDirection(DcMotor.Direction.REVERSE);
        RightFrontMotor.setDirection(DcMotor.Direction.FORWARD);
        LeftRearMotor.setDirection(DcMotor.Direction.REVERSE);
        RightRearMotor.setDirection(DcMotor.Direction.FORWARD);
        IntakeMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        PollenMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        // If there are encoders connected, switch to RUN_USING_ENCODER mode for greater accuracy
        LeftFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        RightFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        LeftRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        RightRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        PollenMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        NectorMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Set a couple of servos
        IntakeRelease.setPosition(INTAKE_LOCK);
        IntakeRelease2.setPosition(INTAKE2_UP);
        PollenOpener.setPosition(POLLEN_CLOSED_VALUE);

        // Get a reference to the GoBilda odometery sensor and configure it
        pinpoint = myOpMode.hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");
        configurePinpoint();

        // Set the location of the robot
        pinpoint.setPosition(new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.DEGREES, 0));

        myOpMode.telemetry.addData(">", "Hardware Initialized");
        myOpMode.telemetry.update();
    }

    public void configurePinpoint(){
        /*
         *  Set the odometry pod positions relative to the point that you want the position to be measured from.
         *
         *  The X pod offset refers to how far sideways from the tracking point the X (forward) odometry pod is.
         *  Left of the center is a positive number, right of center is a negative number.
         *
         *  The Y pod offset refers to how far forwards from the tracking point the Y (strafe) odometry pod is.
         *  Forward of center is a positive number, backwards is a negative number.
         */
        //pinpoint.setOffsets(-84.0, -168.0, DistanceUnit.MM); //these are tuned for 3110-0002-0001 Product Insight #1
        pinpoint.setOffsets(-84.0, 55, DistanceUnit.MM); //these are tuned for 3110-0002-0001 Product Insight #1

        /*
         * Set the kind of pods used by your robot. If you're using goBILDA odometry pods, select either
         * the goBILDA_SWINGARM_POD, or the goBILDA_4_BAR_POD.
         * If you're using another kind of odometry pod, uncomment setEncoderResolution and input the
         * number of ticks per unit of your odometry pod.  For example:
         *     pinpoint.setEncoderResolution(13.26291192, DistanceUnit.MM);
         */
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        /*
         * Set the direction that each of the two odometry pods count. The X (forward) pod should
         * increase when you move the robot forward. And the Y (strafe) pod should increase when
         * you move the robot to the left.
         */
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD);

        /*
         * Before running the robot, recalibrate the IMU. This needs to happen when the robot is stationary
         * The IMU will automatically calibrate when first powered on, but recalibrating before running
         * the robot is a good idea to ensure that the calibration is "good".
         * resetPosAndIMU will reset the position to 0,0,0 and also recalibrate the IMU.
         * This is recommended before you run your autonomous, as a bad initial calibration can cause
         * an incorrect starting value for x, y, and heading.
         */
        pinpoint.resetPosAndIMU();
    }
}
