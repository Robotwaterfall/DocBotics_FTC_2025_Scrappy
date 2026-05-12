package org.firstinspires.ftc.teamcode.Auto.Paths;

import com.arcrobotics.ftclib.command.SequentialCommandGroup;

import org.firstinspires.ftc.teamcode.Auto.MoveRobotEncoderXY_CMD;
import org.firstinspires.ftc.teamcode.Auto.AutoRobotContainer;

public class moveForward extends AutoRobotContainer {

    @Override
    public void path() {
        schedule(
                new SequentialCommandGroup(
                        new MoveRobotEncoderXY_CMD(10,10, 4, 0.35, driveSub)
                )
        );
    }
}
