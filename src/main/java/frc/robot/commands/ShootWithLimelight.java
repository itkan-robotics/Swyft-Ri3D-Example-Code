// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import static frc.robot.Constants.VisionConstants.*;
import static frc.robot.Constants.FieldConstants.*;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.*;
import frc.robot.subsystems.vision.*;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class ShootWithLimelight extends Command {
  final Shooter shooter;
  final Vision vision;
  double target;
  public ShootWithLimelight(Shooter s, Vision v) {
    shooter = s;
    vision = v;
    addRequirements(shooter);
    target = (GOAL_HEIGHT - LIMELIGHT_HEIGHT )/ Math.tan(Math.toRadians(vision.getTargetY(0).getDegrees() - LIMELIGHT_ANGLE));
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    shooter.setVelocity(shooter.veloInterpolate(target));
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {}

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
      return shooter.getRightShooterVelocity() > .95 * target && target * 1.05 > shooter.getRightShooterVelocity();
  }
}
