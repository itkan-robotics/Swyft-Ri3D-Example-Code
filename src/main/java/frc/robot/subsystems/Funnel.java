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

import static frc.robot.Constants.FunnelConstants.*;

public class Funnel extends SubsystemBase {
  SparkFlex leftFunnel = new SparkFlex(LEFT_FUNNEL_PORT, MotorType.kBrushless);
  SparkFlex rightFunnel = new SparkFlex(RIGHT_FUNNEL_PORT, MotorType.kBrushless);
  SparkFlexConfig funnelConfig = new SparkFlexConfig();
  /** Creates a new Transfer. */
  public Funnel() {
    funnelConfig.idleMode(IdleMode.kCoast);
    funnelConfig.inverted(false);
    funnelConfig.smartCurrentLimit(LEFT_FUNNEL_CURRENT_LIMIT);
    rightFunnel.configure(funnelConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    funnelConfig.follow(rightFunnel, true);
    leftFunnel.configure(funnelConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  public double getFunnelVelocity() {
    return rightFunnel.getEncoder().getVelocity();
  }
  public void set(double power) {
    rightFunnel.set(power);
  }
  public Command setFunnelSpeed(double speed){
    return run(() -> {
        set(speed);
    });
  }
}
