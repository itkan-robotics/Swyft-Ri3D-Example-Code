package frc.robot;

import edu.wpi.first.apriltag.AprilTagFieldLayout;
import edu.wpi.first.apriltag.AprilTagFields;
import edu.wpi.first.math.geometry.Rotation3d;
import edu.wpi.first.math.geometry.Transform3d;
import edu.wpi.first.wpilibj.RobotBase;

public final class Constants {
    public class VisionConstants {
    // AprilTag layout
    public static AprilTagFieldLayout aprilTagLayout = AprilTagFieldLayout.loadField(AprilTagFields.kDefaultField);

    // Camera names, must match names configured on coprocessor
    public static String camera0Name = "camera_0";
    public static String camera1Name = "camera_1";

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
        public static final double LIMELIGHT_ANGLE = 0;
        public static final double LIMELIGHT_HEIGHT = 0;

    // Multipliers to apply for MegaTag 2 observations
    public static double linearStdDevMegatag2Factor = 0.5; // More stable than full 3D solve
    public static double angularStdDevMegatag2Factor = Double.POSITIVE_INFINITY; // No rotation data available
  }

    public static final boolean tuningMode = false;

  // Simulation stuff we aren't using this season
  public static final Mode simMode = Mode.SIM;
  public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

  public static enum Mode {
    /** Running on a real robot. */
    REAL,

    /** Running a physics simulator. */
    SIM,

    /** Replaying from a log file. */
    REPLAY
  }

    public static class ShooterConstants {
        public static final int LEFT_SHOOTER_PORT = 4;
        public static final int RIGHT_SHOOTER_PORT = 3;
        public static final int SHOOTER_CURRENT_LIMIT = 20;
        public static final double SHOOTER_KP = 0.006;
        public static final double SHOOTER_KI = 0;
        public static final double SHOOTER_KD = 0.0001;
    }
    public static class TransferConstants {
        public static final int TRANSFER_MOTOR_PORT = 5;
        public static final int TRANSFER_CURRENT_LIMIT = 20;
    }
    public static class IntakeConstants {
        public static final int INTAKE_MOTOR_PORT = 6;
        public static final int INTAKE_CURRENT_LIMIT = 80;
    }
    public static class ClimbConstants {
        public static final int LEFT_CLIMB_PORT = 2;
        public static final int RIGHT_CLIMB_PORT = 1;
        public static final int CLIMB_CURRENT_LIMIT = 120;
    }
    public static class FunnelConstants {
        public static final int LEFT_FUNNEL_PORT = 7;
        public static final int RIGHT_FUNNEL_PORT = 7;
        public static final int LEFT_FUNNEL_CURRENT_LIMIT = 20;
        public static final int RIGHT_FUNNEL_CURRENT_LIMIT = 20;
    }
    public static class FieldConstants {
        public static double GOAL_HEIGHT = 0;
    }
}