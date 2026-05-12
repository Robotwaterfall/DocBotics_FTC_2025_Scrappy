package org.firstinspires.ftc.teamcode;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.button.Trigger;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.Command.FlywheelCMD;
import org.firstinspires.ftc.teamcode.Command.LimelightLockCMD;
import org.firstinspires.ftc.teamcode.Command.MecanumDriveCMD;
import org.firstinspires.ftc.teamcode.Command.CommandGroups.ShooterRoutine;
import org.firstinspires.ftc.teamcode.Subsystem.FlywheelSub;
import org.firstinspires.ftc.teamcode.Subsystem.LimelightSub;
import org.firstinspires.ftc.teamcode.Subsystem.MecanumDriveSub;
import org.firstinspires.ftc.teamcode.Subsystem.TransferSub;

@TeleOp(name = "TeleOpMode")
public class RobotContainer extends CommandOpMode {
    private MecanumDriveSub driveSub;
    private FlywheelSub flywheelSub;
    private TransferSub transferSub;
    private LimelightSub limelightSub;
    private LimelightSub llSub;
    private GamepadEx driverJoystick;

    @Override
    public void initialize() {
        driveSub = new MecanumDriveSub(
                hardwareMap.get(DcMotor.class,"front_left"),
                hardwareMap.get(DcMotor.class, "front_right"),
                hardwareMap.get(DcMotor.class, "back_left"),
                hardwareMap.get(DcMotor.class, "back_right"),
                hardwareMap
        );

        flywheelSub = new FlywheelSub(
                hardwareMap.get(DcMotorEx.class,"shooterMotor")
        );

        transferSub = new TransferSub(
                hardwareMap.get(DcMotor.class,"transferMotor")
        );

        llSub = new LimelightSub(
                hardwareMap
        );

        driverJoystick = new GamepadEx(gamepad1);

        setDefaultCommands();
        runCommands();


    }

    /**
     * Apply a joystick deadband so tiny inputs don’t move the motors.
     *
     * @param value     joystick value
     * @param threshold minimum absolute value to count as input
     * @return filtered value
     */
    private double applyDeadband(double value, double threshold) {
        return (Math.abs(value) > threshold) ? value : 0.0;
    }

    public void setDefaultCommands() {

        driveSub.setDefaultCommand(
                new MecanumDriveCMD(
                        driveSub,
                        llSub,
                        () -> applyDeadband(driverJoystick.getLeftY(), 0.05),  // Forward/back
                        () -> applyDeadband(driverJoystick.getLeftX(), 0.05),  // Strafe
                        () -> applyDeadband(driverJoystick.getRightX(), 0.05), // Rotate
                        () -> driverJoystick.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER),
                        () -> driverJoystick.getButton(GamepadKeys.Button.START)        // Reset
                )
        );


        Trigger aimTrigger = new Trigger(() -> {
            return driverJoystick.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.6;
        } );
        aimTrigger.whileActiveContinuous(new LimelightLockCMD(llSub, driveSub));

        Trigger shootTrigger = new Trigger(() -> {
            return driverJoystick.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) > 0.6;
        } );
        shootTrigger.whileActiveContinuous(new ShooterRoutine(flywheelSub, llSub, transferSub));

        driverJoystick.getGamepadButton(GamepadKeys.Button.DPAD_DOWN)
                .whileActiveContinuous(
                        new FlywheelCMD(flywheelSub, limelightSub, 0)
                );

    }

    private void runCommands() {
        // Add other commands here if needed


    }
}
