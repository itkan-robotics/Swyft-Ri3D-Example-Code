// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.DriverStation.Alliance;

/**
 * This class defines the runtime mode used by AdvantageKit. The mode is always
 * "real" when running
 * on a roboRIO. Change the value of "simMode" to switch between "sim" (physics
 * sim) and "replay"
 * (log replay from a file).
 */
public final class Constants {
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;
  public static final boolean tuningMode = false;

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }

  public static class ShooterConstants {
    public static final int LEFT_SHOOTER_PORT = 3;
    public static final int RIGHT_SHOOTER_PORT = 4;
    public static final double SHOOTER_KP = 0.0001;
    public static final double SHOOTER_KI = 0;
    public static final double SHOOTER_KD = 0.005;
    public static final double SHOOTER_FF = 0.005;

    public static final double[] distance = new double[]{};
    public static final double[] velocity = new double[]{};
  }
  public static class FieldConstants {
        public static final double GOAL_HEIGHT = 0;
        public static final Pose2d BLUE_GOAL_POSE = new Pose2d(4.620, 4.030, Rotation2d.kZero);
        public static final Pose2d RED_GOAL_POSE = new Pose2d(11.920, 4.030, Rotation2d.kZero);

        /**If blue alliance, get blue goal pose; else, get red goal pose*/
        public static Pose2d getAllianceGoalPose() {
            return DriverStation.getAlliance().get().equals(Alliance.Blue) 
            ? BLUE_GOAL_POSE 
            : RED_GOAL_POSE;
        }
    }

  public class VisionConstants {
    // AprilTag layout
    public static AprilTagFieldLayout aprilTagLayout = AprilTagFieldLayout.loadField(AprilTagFields.kDefaultField);

    // Camera names, must match names configured on coprocessor
    public static String camera0Name = "limelight-blue";
    public static String camera1Name = "limelight";

    // Robot to camera transforms
    // (Not used by Limelight, configure in web UI instead)
    public static Transform3d robotToCamera0 = new Transform3d(0.2, 0.0, 0.2, new Rotation3d(0.0, -0.4, 0.0));
    public static Transform3d robotToCamera1 = new Transform3d(-0.2, 0.0, 0.2, new Rotation3d(0.0, -0.4, Math.PI));

    // Basic filtering thresholds
    public static double maxAmbiguity = 0.3;
    public static double maxZError = 0.75;

    // Standard deviation baselines, for 1 meter distance and 1 tag
    // (Adjusted automatically based on distance and # of tags)
    public static double linearStdDevBaseline = 0.02; // Meters
    public static double angularStdDevBaseline = 0.06; // Radians

    // Standard deviation multipliers for each camera
    // (Adjust to trust some cameras more than others)
    public static double[] cameraStdDevFactors = new double[] {
        1.0, // Camera 0
        1.0 // Camera 1
    };

    // Multipliers to apply for MegaTag 2 observations
    public static double linearStdDevMegatag2Factor = 0.5; // More stable than full 3D solve
    public static double angularStdDevMegatag2Factor = Double.POSITIVE_INFINITY; // No rotation data available
    public static final double LIMELIGHT_ANGLE = 0;
        public static final double LIMELIGHT_HEIGHT = 0;
  }

  public static class IntakeConstants {
    public static final int INTAKE_LEFT_MOTOR_PORT = 5;
    public static final int INTAKE_PIVOT_MOTOR_PORT = -1;
    public static final double INTAKE_PIVOT_KS = -1;
    public static final double INTAKE_PIVOT_KV = -1;
    public static final double INTAKE_PIVOT_KA = -1;
    public static final double INTAKE_PIVOT_KG = -1;
    public static final double INTAKE_PIVOT_KP = -1;
    public static final double INTAKE_PIVOT_KI = -1;
    public static final double INTAKE_PIVOT_KD = -1;
    public static final double INTAKE_PIVOT_VELOCITY = -1;
    public static final double INTAKE_PIVOT_ACCELERATION = -1;
    public static final double INTAKE_PIVOT_JERK = -1;
    public static final double INTAKE_PIVOT_FF = -1;
  }

  public static class ClimbConstants {
    public static final int STATIONARY_HOOK_SERVO_CHANNEL = -1;
    public static final int CARRIAGE_HOOK_SERVO_CHANNEL = -1;

    public static final double CLIMB_INTERMEDIATE_POS = 1.0;
    public static final double CLIMB_HIGH_POS = 1.0;
    public static final double CLIMB_LOW_POS = 0.0;

    public static final double TOLERANCE = 0.2;
    public static final double SERVO_DEPLOY_TIME = 1.0;

    public static final double SERVO_ACTIVE_POS = 1.0;
    public static final double SERVO_INACTIVE_POS = 0.0;

    // TODO: change to correct ports
    public static final int LEFT_CLIMB_MOTOR_PORT = 1;
    public static final int CLIMB_MOTOR_PORT = 2;

    public static final double CLIMB_RIGHT_KS = -1;
    public static final double CLIMB_RIGHT_KV = -1;
    public static final double CLIMB_RIGHT_KA = -1;
    public static final double CLIMB_RIGHT_KG = -1;
    public static final double CLIMB_RIGHT_KP = -1;
    public static final double CLIMB_RIGHT_KI = -1;
    public static final double CLIMB_RIGHT_KD = -1;
    public static final double CLIMB_RIGHT_VELOCITY = -1;
    public static final double CLIMB_RIGHT_ACCELERATION = -1;
    public static final double CLIMB_RIGHT_JERK = -1;
    public static final double CLIMB_RIGHT_FF = -1;

    // TODO: Fix the vals here find hardlimits
    public static final double MIN_CLIMBL_ROTATION_POS = 0.0;
    public static final double MAX_CLIMBL_ROTATION_POS = 0.0;
  }

  public static class FunnelConstants {
    public static final int LEFT_FUNNEL_MOTOR_PORT = 7;
    public static final int RIGHT_FUNNEL_MOTOR_PORT = 8;
  }

  public static class TransferConstants {
    public static final int TRANSFER_MOTOR_PORT = 6;
    public static final int BACK_TRANSFER_MOTOR_PORT = -1;
  }
}
