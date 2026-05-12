package org.firstinspires.ftc.teamcode.Auto;

import com.arcrobotics.ftclib.command.CommandOpMode;
import com.arcrobotics.ftclib.command.SequentialCommandGroup;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Command.FlywheelCMD;
import org.firstinspires.ftc.teamcode.Subsystem.FlywheelSub;
import org.firstinspires.ftc.teamcode.Subsystem.LimelightSub;
import org.firstinspires.ftc.teamcode.Subsystem.MecanumDriveSub;
import org.firstinspires.ftc.teamcode.Subsystem.TransferSub;

public class AutoRobotContainer extends CommandOpMode {
    public DcMotor frontLeft;
    public DcMotor frontRight;
    public DcMotor backLeft;
    public DcMotor backRight;
    public MecanumDriveSub driveSub;
    public LimelightSub llSub;

    public DcMotorEx shooterMotor;
    public FlywheelSub flywheelSub;
    public DcMotor transferMotor;
    public TransferSub transferSub;






    @Override
    public void initialize() {
        frontLeft = hardwareMap.get(DcMotor.class, "front_left");
        frontRight = hardwareMap.get(DcMotor.class, "front_right");
        backLeft = hardwareMap.get(DcMotor.class, "back_left");
        backRight = hardwareMap.get(DcMotor.class, "back_right");


        backLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.REVERSE);
        frontLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        frontRight.setDirection(DcMotorSimple.Direction.REVERSE);

        shooterMotor = hardwareMap.get(DcMotorEx.class,"shooterMotor");
        shooterMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        transferMotor = hardwareMap.get(DcMotor.class, "transferMotor");
        transferMotor.setDirection(DcMotorSimple.Direction.REVERSE);




        initSubsystems();
        path();


    }


    private void initSubsystems(){
        driveSub = new MecanumDriveSub(frontLeft, frontRight, backLeft, backRight, hardwareMap);

        flywheelSub = new FlywheelSub(shooterMotor);

        transferSub = new TransferSub(transferMotor);

        llSub = new LimelightSub(hardwareMap);


    }

    public void stopShooter(){
        schedule(
                new SequentialCommandGroup(
                        new FlywheelCMD(flywheelSub, llSub, 0)
                )
        );
    }

    public void path(){

    }
}
