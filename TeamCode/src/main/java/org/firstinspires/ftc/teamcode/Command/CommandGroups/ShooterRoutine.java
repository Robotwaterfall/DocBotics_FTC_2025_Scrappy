package org.firstinspires.ftc.teamcode.Command.CommandGroups;

import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.timeOutShooting;
import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.timeOutbetweenShots;
import static org.firstinspires.ftc.teamcode.Constants.transferConstants.transferMotorPower;

import com.arcrobotics.ftclib.command.ParallelCommandGroup;
import com.arcrobotics.ftclib.command.RepeatCommand;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Command.FlywheelCMD;
import org.firstinspires.ftc.teamcode.Command.TransferCMD;
import org.firstinspires.ftc.teamcode.Command.WaitCMD;
import org.firstinspires.ftc.teamcode.Subsystem.FlywheelSub;
import org.firstinspires.ftc.teamcode.Subsystem.LimelightSub;
import org.firstinspires.ftc.teamcode.Subsystem.TransferSub;

public class ShooterRoutine extends SequentialCommandGroup {

    public ShooterRoutine(FlywheelSub flywheelSub, LimelightSub limelightSub, TransferSub transferSub){

        addCommands(
                new FlywheelCMD(flywheelSub, limelightSub),
                new RepeatCommand(
                    new SequentialCommandGroup(
                            new WaitCMD(timeOutbetweenShots),
                            new TransferCMD(transferSub, transferMotorPower, timeOutShooting),
                            new WaitCMD(timeOutbetweenShots)
                    )
                )

        );

    }
}
