// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.*;

import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandPS5Controller;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.RobotModeTriggers;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine.Direction;
import frc.robot.commands.DriveCommands;
import frc.robot.generated.TunerConstants;
import frc.robot.subsystems.drive.*;
import frc.robot.subsystems.*;

public class RobotContainer {
    private double MaxSpeed = 1.0 * TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts desired top speed
    private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation per second max angular velocity

    /* Setting up bindings for necessary control of the swerve drive platform */
    private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
            .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // Add a 10% deadband
            .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors
    private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();
    private final SwerveRequest.PointWheelsAt point = new SwerveRequest.PointWheelsAt();
 
    private final Telemetry logger = new Telemetry(MaxSpeed);

    private final CommandPS5Controller joystick = new CommandPS5Controller(0);

    public final Drive drivetrain = new Drive(
                new GyroIOPigeon2(),
                new ModuleIOTalonFX(TunerConstants.FrontLeft),
                new ModuleIOTalonFX(TunerConstants.FrontRight),
                new ModuleIOTalonFX(TunerConstants.BackLeft),
                new ModuleIOTalonFX(TunerConstants.BackRight));
    //private final Intake intake = new Intake();
    //private final ShooterPower shooter = new ShooterPower();
    //private final ClimbPower climb = new ClimbPower();
    //private final Transfer transfer = new Transfer();
    //private final Funnel funnel = new Funnel();
    public RobotContainer() {
        configureBindings();
    }

    private void configureBindings() {
        // Note that X is defined as forward according to WPILib convention,
        // and Y is defined as to the left according to WPILib convention.
         drivetrain.setDefaultCommand(
        DriveCommands.joystickMDrive(
            drivetrain,
            () -> -joystick.getLeftY(),
            () -> -joystick.getLeftX(),
            () -> -joystick.getRightY(),
            () -> joystick.getRightX(),
            () -> 1));
        joystick
        .options()
        .onTrue(
            Commands.runOnce(
                    () ->
                        drivetrain.setPose(
                            new Pose2d(drivetrain.getPose().getTranslation(), Rotation2d.kZero)),
                    drivetrain)
                .ignoringDisable(true));



        // joystick.square().whileTrue(drivetrain.applyRequest(() -> brake));
        // joystick.triangle().whileTrue(drivetrain.applyRequest(() ->
        //     point.withModuleDirection(new Rotation2d(-joystick.getLeftY(), -joystick.getLeftX()))
        // ));
        // Run SysId routines when holding back/start and X/Y.
        // Note that each routine should be run exactly once in a single log.
        // joystick.back().and(joystick.y()).whileTrue(drivetrain.sysIdDynamic(Direction.kForward));
        // joystick.back().and(joystick.x()).whileTrue(drivetrain.sysIdDynamic(Direction.kReverse));
        // joystick.start().and(joystick.y()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kForward));
        // joystick.start().and(joystick.x()).whileTrue(drivetrain.sysIdQuasistatic(Direction.kReverse));

        // Reset the field-centric heading on left bumper press.
        //joystick.R2().onTrue(intake.setIntakeSpeed(1)).onFalse(intake.setIntakeSpeed(0));
        //joystick.L2().onTrue(intake.setIntakeSpeed(-1)).onFalse(intake.setIntakeSpeed(0));
        //joystick.povUp().onTrue(climb.setRightClimbSpeed(1)).onFalse(climb.setRightClimbSpeed(0));
        //joystick.povDown().onTrue(climb.setRightClimbSpeed(-1)).onFalse(climb.setRightClimbSpeed(0));
        //joystick.povLeft().onTrue(climb.setLeftClimbSpeed(1)).onFalse(climb.setLeftClimbSpeed(0));
        //joystick.povRight().onTrue(climb.setLeftClimbSpeed(-1)).onFalse(climb.setLeftClimbSpeed(0));
        //joystick.cross().onTrue(shooter.setShooterSpeed(12)).onFalse(shooter.setShooterSpeed(0));
        //joystick.square().onTrue(transfer.setTransferSpeed(1)).onTrue(funnel.setFunnelSpeed(1)).onFalse(transfer.setTransferSpeed(0)).onFalse(funnel.setFunnelSpeed(0));
        //joystick.square().onTrue(transfer.setTransferSpeed(1)).onFalse(transfer.setTransferSpeed(0));

    
    }

    public Command getAutonomousCommand() {
        // Simple drive forward auton}
        return new InstantCommand();
    }
}
