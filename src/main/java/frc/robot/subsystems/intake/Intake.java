// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;

import static frc.robot.Constants.IntakeConstants.*;

import org.littletonrobotics.junction.AutoLogOutput;

public class Intake extends SubsystemBase {
  SparkFlex intakeMotor = new SparkFlex(INTAKE_RIGHT_MOTOR_PORT, MotorType.kBrushless);
  SparkFlexConfig intakeConfig = new SparkFlexConfig();

  /** Creates a new Intake. */
  public Intake() {
    intakeConfig.idleMode(IdleMode.kCoast);
    intakeConfig.openLoopRampRate(1);
    intakeMotor.configure(intakeConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @AutoLogOutput(key = "intakeVelocity")
  public double getIntakeVelocity() {
    return intakeMotor.getEncoder().getVelocity();
  }

  @AutoLogOutput(key = "targetIntakeDutyCycle")
  public double setIntakeDutyCycle(double dc) {
    intakeMotor.set(dc);
    return dc;
  }

  public Command setIntake(double speed){
    return run(() -> {
      setIntakeDutyCycle(speed);
    });
  }
  public Command setIntakePos(double pos){
    return run(() -> {
      setIntakePos(pos);
    });
  }
}
