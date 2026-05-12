package org.firstinspires.ftc.teamcode.Command;

import static org.firstinspires.ftc.teamcode.Constants.limelightConstants.tyOffSet;
import static org.firstinspires.ftc.teamcode.Constants.lockOnDeadband;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.command.CommandBase;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Subsystem.LimelightSub;
import org.firstinspires.ftc.teamcode.Subsystem.TransferSub;

public class TransferCMD extends CommandBase {

    TransferSub TransferSub;
    DcMotor transferMotor;
    double transferSpeed;
    boolean isAuto = false;

    private final double m_timeIndexing;
    private ElapsedTime runtime = new ElapsedTime();

    private final FtcDashboard dashboard = FtcDashboard.getInstance();

    public TransferCMD(TransferSub TransferSub,
                       double transferSpeed,
                       double timeIndexing){
        this.TransferSub = TransferSub;
        this.transferMotor = TransferSub.getTransferMotor();
        this.transferSpeed = transferSpeed;
        this.m_timeIndexing = timeIndexing;
        addRequirements(TransferSub);

    }

    @Override
    public void initialize() {
        transferMotor.setPower(0);
        runtime.reset();

    }

    @Override
    public void execute() {


        transferMotor.setPower(transferSpeed);


        TelemetryPacket TransferPacket = new TelemetryPacket();
        TransferPacket.put("TransferSpeed", transferSpeed);
        dashboard.sendTelemetryPacket(TransferPacket);

    }

    @Override
    public boolean isFinished() {
        return runtime.seconds() >= m_timeIndexing;
    }

    @Override
    public void end(boolean interrupted) {
        transferMotor.setPower(0);

    }

}