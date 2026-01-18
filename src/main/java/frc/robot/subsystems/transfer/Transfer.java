// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.transfer;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import static frc.robot.Constants.TransferConstants.*;

import org.littletonrobotics.junction.AutoLogOutput;

public class Transfer extends SubsystemBase {
  SparkFlex transferMotor = new SparkFlex(FRONT_TRANSFER_MOTOR_PORT, MotorType.kBrushless);
  SparkFlexConfig config = new SparkFlexConfig();
  /** Creates a new Intake. */
  public Transfer() {
    config.idleMode(IdleMode.kCoast);
    config.openLoopRampRate(1);
    transferMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @AutoLogOutput(key = "transferVelocity")
  public double getTransferVelocity() {
    return transferMotor.getEncoder().getVelocity();
  }

  @AutoLogOutput(key = "transferTargetDutyCycle")
  public double setTransferDutyCycle(double dc) {
    transferMotor.set(dc);
    return dc;
  }

  public Command setTransfer(double speed){
    return run(() -> {
      setTransferDutyCycle(speed);
    });
  }
}
