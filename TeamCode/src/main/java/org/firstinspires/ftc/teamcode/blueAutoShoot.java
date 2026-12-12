package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Autonomous(name="Robot: Auto blueAutoShoot", group="Robot")
public class blueAutoShoot extends LinearOpMode {
    RobotHardware robot       = new RobotHardware(this);
    TargetProfile Shooting = new TargetProfile(.55,.08,10,3, 5, 2);
    TargetProfile ShortDrive = new TargetProfile(.55,.08,10,3, 5, 3);
    TargetProfile LongDrive = new TargetProfile(.55,.08,10,3, 5, 7);
    Target FirstTarget = new Target( 0,  -27.41, 0,Shooting);
    Target SecondTarget = new Target( 61.7,  -27.18, 0,ShortDrive);
    Target ThirdTarget = new Target( 69.54, -207.2, 0,LongDrive);
    Target FourthTarget = new Target( 95.56, -207.1, 0,LongDrive);

    @Override
    public void runOpMode() throws InterruptedException {
        robot.init();   // Initialize the various hardware components
        DriveTrain driveTrain = new DriveTrain(robot, telemetry, this);
        // Wait for the game to start (driver presses START)
        waitForStart();
        robot.PollenMotor.setPower(robot.POLLEN_SPEED+.01);
        robot.BallPusher.setPower(1);

        sleep(2000);
        // do intake release
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(300);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(3000);
        robot.PollenMotor.setPower(robot.POLLEN_SPEED);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(300);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(3000);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(300);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(3000);
        robot.PollenOpener.setPosition(robot.POLLEN_OPEN_VALUE);
        sleep(500);
        robot.PollenOpener.setPosition(robot.POLLEN_CLOSED_VALUE);
        sleep(1000);

        driveTrain.moveTo(FirstTarget);
        driveTrain.moveTo(SecondTarget);
        driveTrain.moveTo(ThirdTarget);
        driveTrain.moveTo(FourthTarget);
    }
}

    //Go backward 4 Inches
    //Release the active intake
    //shoot all balls at speed 0.55
    //go backward 10 inches
    // go right 35 inches
    // go back 80 inches
    // go right 15 inches
    // Wheal speed 0.45
