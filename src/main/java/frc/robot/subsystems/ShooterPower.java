// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.ShooterConstants.*;

public class ShooterPower extends SubsystemBase {
  SparkFlex leftShooter = new SparkFlex(LEFT_SHOOTER_PORT, MotorType.kBrushless);
  SparkFlex rightMotor = new SparkFlex(RIGHT_SHOOTER_PORT, MotorType.kBrushless);
  SparkFlexConfig config = new SparkFlexConfig();
  /** Creates a new Shooter. */
  public ShooterPower() {
    config.idleMode(IdleMode.kCoast);
    config.inverted(false);
    //config.smartCurrentLimit(SHOOTER_CURRENT_LIMIT);
    rightMotor.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
    config.follow(rightMotor, true);
    leftShooter.configure(config, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  public void set(double speed) {
        rightMotor.setVoltage(speed);
    }
  public Command setShooterSpeed(double speed){
    return run(() -> {
      set(speed);
    });
  }
}
