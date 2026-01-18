// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.climb;

import com.ctre.phoenix6.configs.MotionMagicConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import static frc.robot.Constants.ClimbConstants.*;

import org.littletonrobotics.junction.AutoLogOutput;

public class Climb extends SubsystemBase {
  Servo carriageHookServo = new Servo(CARRIAGE_HOOK_SERVO_CHANNEL);
  Servo stationaryHookServo = new Servo(STATIONARY_HOOK_SERVO_CHANNEL);
  TalonFX climbMotor = new TalonFX(CLIMB_MOTOR_PORT);
  TalonFXConfiguration config = new TalonFXConfiguration();
  MotionMagicVoltage request = new MotionMagicVoltage(0);

  /** Creates a new Climb. */
  public Climb() {
    config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    climbMotor.getConfigurator().apply(config);
    Slot0Configs rightSlot = config.Slot0;
    rightSlot.kS = CLIMB_RIGHT_KS;
    rightSlot.kV = CLIMB_RIGHT_KV;
    rightSlot.kA = CLIMB_RIGHT_KA;
    rightSlot.kG = CLIMB_RIGHT_KG;
    rightSlot.kP = CLIMB_RIGHT_KP;
    rightSlot.kI = CLIMB_RIGHT_KI;
    rightSlot.kD = CLIMB_RIGHT_KD;
    MotionMagicConfigs rightMotionMagicConfig = config.MotionMagic;
    rightMotionMagicConfig.MotionMagicCruiseVelocity = CLIMB_RIGHT_VELOCITY;
    rightMotionMagicConfig.MotionMagicAcceleration = CLIMB_RIGHT_ACCELERATION;
    rightMotionMagicConfig.MotionMagicJerk = CLIMB_RIGHT_JERK;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @AutoLogOutput(key = "carriagePos")
  public double getRightClimbPos() {
    return climbMotor.getPosition().getValueAsDouble();
  }

  @AutoLogOutput(key = "carriageTarget")
  public double setCarriagePos(double target) {
    climbMotor.setControl(request.withPosition(target));
    return target;
  }

  public double setStationaryServoPos(double target) {
    stationaryHookServo.set(target);
    return target;
  }

  public double setCarriageServoPos(double target) {
    carriageHookServo.set(target);
    return target;
  }

  public boolean isCarriageAtTargetPos() {
    return climbMotor.getClosedLoopError().isNear(
      climbMotor.getClosedLoopReference().getValueAsDouble(), 
      TOLERANCE);
  }

  public Command setCarriagePosCommand(double position) {
    return run(
        () -> {
          setCarriagePos(position);
        }).until(() -> 
        climbMotor.getClosedLoopReference().getValueAsDouble() == position 
        && isCarriageAtTargetPos());
  }

  public Command setStationaryHookPosCommand(double position) {
    return run(
        () -> {
          setStationaryServoPos(position);
        }).withTimeout(SERVO_DEPLOY_TIME);
  }

  public Command setCarriageHookPosCommand(double position) {
    return run(
        () -> {
          setCarriagePos(position);
        }).withTimeout(SERVO_DEPLOY_TIME);
  }
}
