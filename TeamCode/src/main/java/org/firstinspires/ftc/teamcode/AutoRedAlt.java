package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name="Robot: AutoRedAlt", group="Robot")
public class AutoRedAlt extends LinearOpMode {
    RobotHardware robot       = new RobotHardware(this);
    TargetProfile Shooting = new TargetProfile(.55,.08,10,3, 5, 2);
    TargetProfile ShortDrive = new TargetProfile(.55,.08,10,3, 5, 3);
    TargetProfile LongDrive = new TargetProfile(.55,.08,10,3, 5, 7);
    Target FirstTarget = new Target( 0,  41, 0,Shooting);
    Target SecondTarget = new Target( -130,  41 , 0,ShortDrive);


    // This is a list of Target Profiles that can be used to modify the way the robot
    // Approaches the target and determines how close it needs to be
    MoveCode moveCode = MoveCode.Done;

    @Override
    public void runOpMode() throws InterruptedException {
        robot.init();   // Initialize the various hardware components
        DriveTrain driveTrain = new DriveTrain(robot, telemetry, this);
        // Wait for the game to start (driver presses START)
        waitForStart();
        robot.PollenMotor.setPower(robot.POLLEN_SPEED);
        sleep(20000);

        // do intake release
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(500);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(100);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(500);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(100);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(500);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(100);
        driveTrain.moveTo(FirstTarget);

        driveTrain.moveTo(SecondTarget);

    }
}
