package org.firstinspires.ftc.teamcode.Auto.Paths;

import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.shooterVelocity;
import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.timeOutShooting;
import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.timeOutbetweenShots;
import static org.firstinspires.ftc.teamcode.Constants.transferConstants.transferMotorPower;

import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.Auto.MoveRobotEncoderXY_CMD;
import org.firstinspires.ftc.teamcode.Auto.AutoRobotContainer;
import org.firstinspires.ftc.teamcode.Command.LimelightLockCMD;
import org.firstinspires.ftc.teamcode.Command.FlywheelCMD;
import org.firstinspires.ftc.teamcode.Command.TransferCMD;
import org.firstinspires.ftc.teamcode.Command.WaitCMD;
import org.firstinspires.ftc.teamcode.Constants;

@Autonomous
public class threeArtifactAuto_DriveAway extends AutoRobotContainer {

    @Override
    public void path() {


        schedule(
                new SequentialCommandGroup(
                        new MoveRobotEncoderXY_CMD(-22, -22, 3, 0.4, driveSub),

                        new LimelightLockCMD(llSub, driveSub),

                        new FlywheelCMD(flywheelSub, llSub, shooterVelocity),
                        new TransferCMD(transferSub, llSub, transferMotorPower,
                                timeOutShooting),
                        new WaitCMD(timeOutbetweenShots),

                        new FlywheelCMD(flywheelSub, llSub, shooterVelocity),
                        new TransferCMD(transferSub, llSub, transferMotorPower,
                                timeOutShooting),
                        new WaitCMD(timeOutbetweenShots),

                        new FlywheelCMD(flywheelSub, llSub, shooterVelocity),
                        new TransferCMD(transferSub, llSub, transferMotorPower,
                                timeOutShooting),
                        new WaitCMD(timeOutbetweenShots)
                )
        );
    }
}
