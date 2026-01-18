// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.ShooterConstants.*;

import org.littletonrobotics.junction.AutoLogOutput;

public class Shooter extends SubsystemBase {
  SparkFlex leftShooter = new SparkFlex(LEFT_SHOOTER_PORT, MotorType.kBrushless);
  SparkFlex rightMotor = new SparkFlex(RIGHT_SHOOTER_PORT, MotorType.kBrushless);
  private SparkClosedLoopController rightController = rightMotor.getClosedLoopController();
  SparkFlexConfig config = new SparkFlexConfig();
  
  /** Creates a new Shooter. */
  public Shooter() {
    config.idleMode(IdleMode.kCoast);
    config.inverted(true);

    config.closedLoop.p(SHOOTER_KP).i(SHOOTER_KI).d(SHOOTER_KD).feedForward.kV(0.00015);
  
    rightMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    config.follow(rightMotor, true);
    leftShooter.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @AutoLogOutput(key = "leftShooterVelocity")
  public double getLeftShooterVelocity() {
    return leftShooter.getEncoder().getVelocity();
  }
  
  @AutoLogOutput(key = "rightShooterVelocity")
  public double getRightShooterVelocity() {
    return rightMotor.getEncoder().getVelocity();
  }

  @AutoLogOutput(key = "shooterTarget")
  public double setVelocity(double target) {
        rightController.setSetpoint(target, ControlType.kVelocity, ClosedLoopSlot.kSlot0, 0);
        return target;
    }


  @AutoLogOutput(key = "shooterVoltage")
  public double setVoltage(double voltage) {
        rightMotor.setVoltage(voltage);
        return voltage;
    }

  public Command shooterVelocity(double velo){
    return run(() -> {
      setVelocity(velo);
    });
  }


  public double veloInterpolate(double d){
    if(d < distance[0]) return velocity[0];
    else if (d > distance[distance.length - 1]) return velocity[velocity.length - 1];
    else {
      for(int i = 1; i < distance.length; i++){
        if(distance[i] > d){
          return (d - distance[i - 1]) / (distance[i] - distance[i - 1]) * (velocity[i] - velocity[i - 1]) + velocity[i - 1];
        }
      }
    }
    return 0;
  }
}
