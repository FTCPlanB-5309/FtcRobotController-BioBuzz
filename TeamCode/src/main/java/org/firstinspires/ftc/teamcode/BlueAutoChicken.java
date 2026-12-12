package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
@Autonomous(name="Robot: Auto blueAutoChicken", group="Robot")
public class BlueAutoChicken extends LinearOpMode {
    RobotHardware robot       = new RobotHardware(this);
    TargetProfile Shooting = new TargetProfile(.55,.08,10,3, 5, 2);
    TargetProfile ShortDrive = new TargetProfile(.55,.08,10,3, 5, 3);
    TargetProfile LongDrive = new TargetProfile(.55,.08,10,3, 5, 7);
    Target FirstTarget = new Target( 0,  30, 0,Shooting);
    Target SecondTarget = new Target(-110, 0, 0, Shooting);
    @Override
    public void runOpMode() throws InterruptedException {
        robot.init();   // Initialize the various hardware components
        DriveTrain driveTrain = new DriveTrain(robot, telemetry, this);

// go right 30cm back 110
    }
}





