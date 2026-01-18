// // Copyright (c) FIRST and other WPILib contributors.
// // Open Source Software; you can modify and/or share it under the terms of
// // the WPILib BSD license file in the root directory of this project.

// package frc.robot.subsystems;

// import com.revrobotics.PersistMode;
// import com.revrobotics.ResetMode;
// import com.revrobotics.spark.SparkFlex;
// import com.revrobotics.spark.SparkLowLevel.MotorType;
// import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.spark.config.SparkFlexConfig;

// import edu.wpi.first.wpilibj2.command.Command;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;

// import static frc.robot.Constants.TransferConstants.*;

// public class Transfer extends SubsystemBase {

//   SparkFlex transfer = new SparkFlex(TRANSFER_MOTOR_PORT, MotorType.kBrushless);
//   SparkFlexConfig transferConfig = new SparkFlexConfig();
//   /** Creates a new Transfer. */
//   public Transfer() {
//     transferConfig.idleMode(IdleMode.kCoast);
//     transferConfig.inverted(false);
//     //transferConfig.smartCurrentLimit(TRANSFER_CURRENT_LIMIT);
//     transfer.configure(transferConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
//   }

//   @Override
//   public void periodic() {
//     // This method will be called once per scheduler run
//   }
//   public double getTransferVelocity() {
//     return transfer.getEncoder().getVelocity();
//   }
//   public void set(double power) {
//     transfer.set(power);
//   }
//   public Command setTransferSpeed(double speed){
//     return run(() -> {
//         set(speed);
//     });
//   }
// }
