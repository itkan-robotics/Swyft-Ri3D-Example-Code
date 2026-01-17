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
import com.revrobotics.spark.config.SoftLimitConfig;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.ClimbConstants.*;

public class ClimbPower extends SubsystemBase {
  SparkFlex leftClimb = new SparkFlex(LEFT_CLIMB_PORT, MotorType.kBrushless);
  SparkFlex rightClimb = new SparkFlex(RIGHT_CLIMB_PORT, MotorType.kBrushless);
  SparkFlexConfig rightClimbConfig = new SparkFlexConfig();
  SparkFlexConfig leftClimbConfig = new SparkFlexConfig();

  /** Creates a new Climb. */
  public ClimbPower() {
    rightClimbConfig.idleMode(IdleMode.kBrake);
    rightClimbConfig.inverted(false);
    rightClimbConfig.smartCurrentLimit(CLIMB_CURRENT_LIMIT);
    SoftLimitConfig softLimit = new SoftLimitConfig();
    softLimit.forwardSoftLimit(0);
    softLimit.reverseSoftLimit(-62);
    rightClimbConfig.softLimit.apply(softLimit);
    rightClimb.configure(rightClimbConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    leftClimbConfig.idleMode(IdleMode.kBrake);
    leftClimbConfig.inverted(true);
    leftClimbConfig.smartCurrentLimit(CLIMB_CURRENT_LIMIT);
    leftClimbConfig.softLimit.apply(softLimit);
    leftClimb.configure(leftClimbConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  public double getClimbVelocity() {
    return rightClimb.getEncoder().getVelocity();
  }
  public void setRight(double power) {
    rightClimb.set(power);
  }
  public void setLeft(double power) {
    leftClimb.set(power);
  }
  public void set(double power){
    setRight(power);
    setLeft(power);
  }
  public Command setClimbSpeed(double speed){
    return run(() -> {
        set(speed);
    });
  }
  public Command setLeftClimbSpeed(double speed){
    return run(() -> {
        setLeft(speed);
    });
  }
  public Command setRightClimbSpeed(double speed){
    return run(() -> {
        setRight(speed);
    });
  }
}
