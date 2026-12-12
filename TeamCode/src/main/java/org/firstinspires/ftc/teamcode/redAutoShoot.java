package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name="Robot: Auto redAutoShoot", group="Robot")
public class redAutoShoot extends LinearOpMode {
    RobotHardware robot       = new RobotHardware(this);
    TargetProfile Shooting = new TargetProfile(.55,.08,10,3, 5, 2);
    TargetProfile ShortDrive = new TargetProfile(.55,.08,10,3, 5, 3);
    TargetProfile LongDrive = new TargetProfile(.55,.08,10,3, 5, 7);
    Target FirstTarget = new Target( 0,  -56, 0,Shooting);
    Target SecondTarget = new Target( 73.93,  -60.42, 0,ShortDrive);
    Target ThirdTarget = new Target( 79, -207.8, 0,LongDrive);
    Target FourthTarget = new Target( 98.2, -208.8, 0,LongDrive);

    // This is a list of Target Profiles that can be used to modify the way the robot
    // Approaches the target and determines how close it needs to be
    MoveCode moveCode = MoveCode.Done;

    @Override
    public void runOpMode() throws InterruptedException {
        robot.init();   // Initialize the various hardware components
        DriveTrain driveTrain = new DriveTrain(robot, telemetry, this);
        // Wait for the game to start (driver presses START)
        waitForStart();
        robot.PollenMotor.setPower(robot.POLLEN_SPEED+0.01);
        robot.BallPusher.setPower(1);

        sleep(2000);
        // do intake release
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        robot.PollenMotor.setPower(robot.POLLEN_SPEED);
        sleep(300);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(2000);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(300);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(2000);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(300);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(2000);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(500);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(1000);

        driveTrain.moveTo(FirstTarget);
        driveTrain.moveTo(SecondTarget);
        driveTrain.moveTo(ThirdTarget);
        driveTrain.moveTo(FourthTarget);
// backward 4 inch
// open drawbridge
//shoot all balls
//backward 26 inch
//go right 30inch
// backward 63 inch
//right 17 inch
    }
}
