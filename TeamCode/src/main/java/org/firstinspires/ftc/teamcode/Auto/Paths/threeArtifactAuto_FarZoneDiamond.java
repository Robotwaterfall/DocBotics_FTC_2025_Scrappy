package org.firstinspires.ftc.teamcode.Auto.Paths;

import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.farZoneShootingVelocity;
import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.timeOutShooting;
import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.timeOutbetweenShots;
import static org.firstinspires.ftc.teamcode.Constants.transferConstants.transferMotorPower;

import com.arcrobotics.ftclib.command.ParallelDeadlineGroup;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Auto.MoveRobotEncoderXY_CMD;
import org.firstinspires.ftc.teamcode.Auto.AutoRobotContainer;
import org.firstinspires.ftc.teamcode.Command.LimelightLockCMD;
import org.firstinspires.ftc.teamcode.Command.FlywheelCMD;
import org.firstinspires.ftc.teamcode.Command.TransferCMD;
import org.firstinspires.ftc.teamcode.Command.WaitCMD;

@Autonomous
public class threeArtifactAuto_FarZoneDiamond extends AutoRobotContainer {


    @Override
    public void path() {



        schedule(

                new SequentialCommandGroup(
                        new MoveRobotEncoderXY_CMD(3.91,3.91,4,0.35, driveSub),

                        new WaitCMD(2.5),

                        new ParallelDeadlineGroup(
                                new WaitCMD(1.5),
                                new LimelightLockCMD(llSub,driveSub)
                                ),

                        new FlywheelCMD(flywheelSub, llSub),
                        new TransferCMD(transferSub, llSub, transferMotorPower,
                                timeOutShooting),
                        new WaitCMD(timeOutbetweenShots),

                        new FlywheelCMD(flywheelSub, llSub),
                        new TransferCMD(transferSub, llSub, transferMotorPower,
                                timeOutShooting),
                        new WaitCMD(timeOutbetweenShots),

                        new FlywheelCMD(flywheelSub, llSub),
                        new TransferCMD(transferSub, llSub, transferMotorPower,
                                timeOutShooting),
                        new WaitCMD(timeOutbetweenShots)


                )
        );


    }
}
