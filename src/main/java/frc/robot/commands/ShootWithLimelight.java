// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import static frc.robot.Constants.VisionConstants.*;

import org.littletonrobotics.junction.Logger;

import static frc.robot.Constants.FieldConstants.*;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.*;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.vision.*;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class ShootWithLimelight extends Command {
  final Shooter shooter;
  final Vision vision;
  final Drive drive;
  double targetDistanceTY;
  Pose2d goalPoseBlue = new Pose2d(4.620, 4.030, Rotation2d.kZero);
  Pose2d goalPoseRed = new Pose2d(11.920, 4.030, Rotation2d.kZero);

  public ShootWithLimelight(Shooter s, Vision v, Drive d) {
    shooter = s;
    vision = v;
    drive = d;
    addRequirements(shooter);
    targetDistanceTY = (GOAL_HEIGHT - LIMELIGHT_HEIGHT)
        / Math.tan(Math.toRadians(vision.getTargetY(0).getDegrees() - LIMELIGHT_ANGLE));
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    var targetDistancePoses = drive.getPose()
        .getTranslation().getDistance(drive.getPose().getX() < 8
            ? BLUE_GOAL_POSE.getTranslation()
            : RED_GOAL_POSE.getTranslation());

    Logger.recordOutput(this.getName() + "/targetDistancePoses", targetDistancePoses);
    Logger.recordOutput(this.getName() + "/targetDistanceTY", targetDistanceTY);

    shooter.setVelocity(shooter.veloInterpolate(targetDistancePoses));
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return shooter.getRightShooterVelocity() > .95 * targetDistanceTY
        && targetDistanceTY * 1.05 > shooter.getRightShooterVelocity();
  }
}
