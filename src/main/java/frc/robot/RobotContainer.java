// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.StartEndCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.BumpSystem;
import frc.robot.subsystems.CubeSystem;

public class RobotContainer {

  private CommandXboxController controller = new CommandXboxController(0);

  private CubeSystem cubeSystem = new CubeSystem();
  private BumpSystem bumpSystem = new BumpSystem();

  public RobotContainer() {
    configureBindings();
  }

  Command intakeCommand = new StartEndCommand(() -> cubeSystem.setSpeed(1), () -> cubeSystem.stop(), cubeSystem);
  Command outtakeCommand = new StartEndCommand(() -> cubeSystem.setSpeed(-1), () -> cubeSystem.stop(), cubeSystem);
  

  private void configureBindings() {
    controller.rightTrigger().whileTrue(intakeCommand);
    controller.leftTrigger().whileTrue(outtakeCommand);
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }
}
