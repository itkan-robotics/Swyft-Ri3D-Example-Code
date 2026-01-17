// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.IntakeConstants.*;

public class Intake extends SubsystemBase {
  SparkFlex intake = new SparkFlex(INTAKE_MOTOR_PORT, MotorType.kBrushless);
  SparkFlexConfig config = new SparkFlexConfig();
  SparkClosedLoopController controller = intake.getClosedLoopController();

  /** Creates a new Intake. */
  public Intake() {
    config.idleMode(IdleMode.kCoast);
    config.inverted(false);
    config.smartCurrentLimit(INTAKE_CURRENT_LIMIT);
    intake.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  public double getIntakeVelocity() {
    return intake.getEncoder().getVelocity();
  }
  public void set(double power) {
    intake.set(power);
  }
  public Command setIntakeSpeed(double speed){
    return run(() -> {
        set(speed);
    });
  }
}
