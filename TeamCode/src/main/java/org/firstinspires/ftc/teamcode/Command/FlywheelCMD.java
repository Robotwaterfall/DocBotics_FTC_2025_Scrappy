package org.firstinspires.ftc.teamcode.Command;

import static org.firstinspires.ftc.teamcode.Constants.shooterConstants.shooterTolerance;

import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Subsystem.FlywheelSub;
import org.firstinspires.ftc.teamcode.Subsystem.LimelightSub;
import org.firstinspires.ftc.teamcode.Util.ShooterLookup;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;

public class FlywheelCMD extends CommandBase {

    FlywheelSub flywheelSub;
    LimelightSub limelightSub;
    double flyWheelPower;
    private final boolean distanceBased;

    public FlywheelCMD(FlywheelSub flywheelSub, LimelightSub limelightSub, double flywheelPower){
        this.flywheelSub = flywheelSub;
        this.limelightSub = limelightSub;
        this.flyWheelPower = flywheelPower;
        this.distanceBased = false;
        addRequirements(flywheelSub);

    }

    public FlywheelCMD(FlywheelSub flywheelSub, LimelightSub limelightSub){
        this.flywheelSub = flywheelSub;
        this.limelightSub = limelightSub;
        this.distanceBased = true;
        addRequirements(flywheelSub);

    }

    @Override
    public void execute() {

        if(distanceBased){
            double distIn = limelightSub.getAprilTagDistanceInches();
            flyWheelPower = ShooterLookup.getInterpolatedVelocity(distIn);
        }
        flywheelSub.setVelocity(flyWheelPower);

    }

    @Override
    public boolean isFinished() {
        boolean isAtSetVelocity = (flywheelSub.getFlyWheelMotor().getVelocity(AngleUnit.RADIANS) > (flyWheelPower - shooterTolerance))
                && (flywheelSub.getFlyWheelMotor().getVelocity(AngleUnit.RADIANS) < (flyWheelPower + shooterTolerance));
        return isAtSetVelocity;
    }


}
