package frc.robot;

import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.signals.SensorDirectionValue;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveDriveKinematics;
import edu.wpi.first.math.trajectory.TrapezoidProfile;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.shuffleboard.Shuffleboard;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import frc.lib.util.COTSTalonFXSwerveConstants;
import frc.lib.util.SwerveModuleConstants;

public final class Constants {
    public static final class Dashboard {
    public static final ShuffleboardTab TESTING_TAB = Shuffleboard.getTab("Testing");
    }
    public static final double stickDeadband = 0.1;

    public static final class Swerve {
        public static final int pigeonID = 1;

        public static final COTSTalonFXSwerveConstants chosenModule =  //TODO: This must be tuned to specific robot
        COTSTalonFXSwerveConstants.SDS.MK4i.KrakenX60(COTSTalonFXSwerveConstants.SDS.MK4i.driveRatios.L2);

        /* Drivetrain Constants */
        public static final double trackWidth = Units.inchesToMeters(24.0); //TODO: This must be tuned to specific robot
        public static final double wheelBase = Units.inchesToMeters(24.0); //TODO: This must be tuned to specific robot
        public static final double wheelCircumference = chosenModule.wheelCircumference;

        /* Swerve Kinematics 
         * No need to ever change this unless you are not doing a traditional rectangular/square 4 module swerve */
         public static final SwerveDriveKinematics swerveKinematics = new SwerveDriveKinematics(
            new Translation2d(wheelBase / 2.0, trackWidth / 2.0),
            new Translation2d(wheelBase / 2.0, -trackWidth / 2.0),
            new Translation2d(-wheelBase / 2.0, trackWidth / 2.0),
            new Translation2d(-wheelBase / 2.0, -trackWidth / 2.0));

        /* Module Gear Ratios */
        public static final double driveGearRatio = chosenModule.driveGearRatio;
        public static final double angleGearRatio = chosenModule.angleGearRatio;

        /* Motor Inverts */
        public static final InvertedValue angleMotorInvert = chosenModule.angleMotorInvert;
        public static final InvertedValue driveMotorInvert = chosenModule.driveMotorInvert;
        // public static final InvertedValue driveMotorRightInvert = chosenModule.driveMotorInvert == InvertedValue.Clockwise_Positive ? InvertedValue.CounterClockwise_Positive : InvertedValue.Clockwise_Positive;

        /* Angle Encoder Invert */
        public static final SensorDirectionValue cancoderInvert = chosenModule.cancoderInvert;

        /* Swerve Current Limiting */
        public static final int angleCurrentLimit = 25;
        public static final int angleCurrentThreshold = 40;
        public static final double angleCurrentThresholdTime = 0.1;
        public static final boolean angleEnableCurrentLimit = true;

        public static final int driveCurrentLimit = 35;
        public static final int driveCurrentThreshold = 60;
        public static final double driveCurrentThresholdTime = 0.1;
        public static final boolean driveEnableCurrentLimit = true;

        /* These values are used by the drive falcon to ramp in open loop and closed loop driving.
         * We found a small open loop ramp (0.25) helps with tread wear, tipping, etc */
        public static final double openLoopRamp = 0.25;
        public static final double closedLoopRamp = 0.0;

        /* Angle Motor PID Values */
        public static final double angleKP = 50;
        public static final double angleKI = chosenModule.angleKI;
        public static final double angleKD = chosenModule.angleKD;

        /* Drive Motor PID Values */
        public static final double driveKP = 0.7; //TODO: This must be tuned to specific robot
        public static final double driveKI = 0.0;
        public static final double driveKD = 0.0;
        public static final double driveKF = 0.0;

        /* Drive Motor Characterization Values From SYSID */
        public static final double driveKS = 0.22; //TODO: This must be tuned to specific robot
        public static final double driveKV = 2.6;
        public static final double driveKA = 0.1;

        /* Swerve Profiling Values */
        /** Meters per Second */
        public static final double maxSpeed = -4.5; //TODO: This must be tuned to specific robot
        /** Radians per Second */
        public static final double maxAngularVelocity = 10.0; //TODO: This must be tuned to specific robot

        /* Neutral Modes */
        public static final NeutralModeValue angleNeutralMode = NeutralModeValue.Coast;
        public static final NeutralModeValue driveNeutralMode = NeutralModeValue.Brake;

        /* Module Specific Constants */
        /* Front Left Module - Module 0 */
        public static final class Mod0 { //TODO: This must be tuned to specific robot
            public static final int driveMotorID = 5;
            public static final int angleMotorID = 6;
            public static final int canCoderID = 1;
            public static final Rotation2d angleOffset = Rotation2d.fromDegrees(0.03051);
            public static final SwerveModuleConstants constants = 
                new SwerveModuleConstants(driveMotorID, angleMotorID, canCoderID, angleOffset,true);
            public static boolean inverted = true;
        }

        /* Front Right Module - Module 1 */
        public static final class Mod1 { //TODO: This must be tuned to specific robot
            public static final int driveMotorID = 7;
            public static final int angleMotorID = 8;
            public static final int canCoderID = 2;
            public static final Rotation2d angleOffset = Rotation2d.fromDegrees(-0.03955);
            public static final SwerveModuleConstants constants = 
                new SwerveModuleConstants(driveMotorID, angleMotorID, canCoderID, angleOffset,false);
            public static boolean inverted = false;    
        }
        
        /* Back Left Module - Module 2 */
        public static final class Mod2 { //TODO: This must be tuned to specific robot
            public static final int driveMotorID = 1;
            public static final int angleMotorID = 2;
            public static final int canCoderID = 3;
            public static final Rotation2d angleOffset = Rotation2d.fromDegrees(0.24584);
            public static final SwerveModuleConstants constants = 
                new SwerveModuleConstants(driveMotorID, angleMotorID, canCoderID, angleOffset,true);
            public static boolean inverted = true;
        }

        /* Back Right Module - Module 3 */
        public static final class Mod3 { //TODO: This must be tuned to specific robot
            public static final int driveMotorID = 3;
            public static final int angleMotorID = 4;
            public static final int canCoderID = 4;
            public static final Rotation2d angleOffset = Rotation2d.fromDegrees(-0.02563);
            public static final SwerveModuleConstants constants = 
                new SwerveModuleConstants(driveMotorID, angleMotorID, canCoderID, angleOffset,false);
            public static boolean inverted = false;
        }
    }

    public static final class AutoConstants { //TODO: The below constants are used in the example auto, and must be tuned to specific robot
        public static final double kMaxSpeedMetersPerSecond = 3;
        public static final double kMaxAccelerationMetersPerSecondSquared = 3;
        public static final double kMaxAngularSpeedRadiansPerSecond = Math.PI;
        public static final double kMaxAngularSpeedRadiansPerSecondSquared = Math.PI;
    
        public static final double kPXController = 1;
        public static final double kPYController = 1;
        public static final double kPThetaController = 1;
    
        /* Constraint for the motion profilied robot angle controller */
        public static final TrapezoidProfile.Constraints kThetaControllerConstraints =
            new TrapezoidProfile.Constraints(
                kMaxAngularSpeedRadiansPerSecond, kMaxAngularSpeedRadiansPerSecondSquared);
    }

    public static final class ClimberConstants {
        public static final int CLIMBER_MOTOR_ID = 7;
        public static final int CLIMBER_MOTOR_CURRENT_LIMIT = 60;
        public static final double CLIMBER_MOTOR_VOLTAGE_COMP = 12;
        public static final double CLIMBER_SPEED_DOWN = -0.5;
        public static final double CLIMBER_SPEED_UP = 0.5;
      }

      public static final class Beak{
        public static final int BEAK_PIVOT_SPARK_MAX_CAN_ID = 4;
        public static final int BEAK_SPARK_MAX_CAN_ID = 3;
        public static final int BEAK_PIVOT_ENCODER_PORT = 1;
        public static final double beakMotorSpeed = 0.5;
        public static final double beakPivotSpeed = 0.8;
        public static final double BEAK_PIVOT_DISTANCE_OFFSET = 0.172;
        public static final double MAX_FEEDER_WHEELS_INTAKE_SPEED = 0.8;
        public static final double MAX_SHOOTER_WHEELS_INTAKE_SPEED = 0.8;

    
    
    }
    
    public static final class Accordion{
        public static final int STAGE_ONE_PIVOT_SPARK_MAX_CAN_ID = 5;
        public static final int STAGE_ONE_SECOND_PIVOT_SPARK_MAX_CAN_ID = 1;
        public static final int STAGE_TWO_PIVOT_SPARK_MAX_CAN_ID = 2;
        //public static final int STAGE_THREE_PIVOT_SPARK_MAX_CAN_ID = 4
        //public static final int ELEVATOR_LEFT_PIVOT_SPARK_MAX_CAN_ID = 5;
        //public static final int ELEVATOR_RIGHT_PIVOT_SPARK_MAX_CAN_ID_ = 6;
        public static final double PIVOT_DISTANCE_PER_ENCODER_ROTATION = Math.PI * 2;
        public static final int FIRST_PIVOT_ENCODER_PORT = 3;
        public static final int SECOND_PIVOT_ENCODER_PORT = 4;
        public static final double STAGE_ONE_PIVOT_DISTANCE_OFFSET = .0845;
        public static final double STAGE_TWO_PIVOT_DISTANCE_OFFSET = .0845;
        //public static final double STAGE_THREE_PIVOT_DISTANCE_OFFSET = .0845
        //public static final double leftElevatorMotorSpeed = 0.1
        //public static final double rightElevatorMotorSpeed = 0.1
        public static final double BEAK_PIVOT_ONE_POSITION = 0.2;
        public static final double BEAK_PIVOT_TWO_POSITION = 0.492;
        public static final double BEAK_PIVOT_THREE_POSITION = 0.22;
        //public static final double BEAK_PIVOT_FOUR_POSITION = 1.0
        public static final double BEAK_PIVOT_STATION_POSITION = 0.02;
        public static final double BEAK_PIVOT_GROUND_POSITION = 0.1;
        public static final double PIVOT_P_COEFFICIENT = 0.548;
        public static final double PIVOT_kP = 8.4;
        public static final double PIVOT_kI = 0.0;
        public static final double PIVOT_kD = 0.9;
        public static final double PIVOT_kS = 0.1;
        public static final double PIVOT_kG = 0.56;
        public static final double PIVOT_kV = 0.82;
        public static final double PIVOT_kA = 0.02;
        public static final double PIVOT_FEEDFORWARD_VELOCITY = 0.5;
    
        public static final double MAX_PIVOT_VOLTS = 5;
        public static final double MIN_PIVOT_VOLTS = -5;
        public static final double PIVOT_TARGET_POSITION_ACCEPTABLE_ERROR = 0.01;
        public static final double MAX_PIVOT_SPEED = 0.15;
        public static final double MIN_PIVOT_SPEED = -0.15;
        public static final double PIVOT_SPEED = 0.5;
        //public static final double FEEDER_WHEELS_KEEP_NOTE_IN_SPEED = 0.1;
        public static final double MAX_FEEDER_WHEELS_INTAKE_SPEED = 0.2;
        public static final double MAX_SHOOTER_WHEELS_INTAKE_SPEED = 0.2;
        
        public static final double FIRST_PIVOT_ONE_POSITION = 0.726;
        public static final double FIRST_PIVOT_TWO_POSITION = 0.538;
        public static final double FIRST_PIVOT_THREE_POSITION = 0.67;
        //public static final double FIRST_PIVOT_FOUR_POSITION = 1.0
        public static final double FIRST_PIVOT_STATION_POSITION = 0.54;
        public static final double FIRST_PIVOT_GROUND_POSITION = 0.1;
        public static final double firstPivotSpeed = 0.8;
        
        public static final double SECOND_PIVOT_ONE_POSITION = 0.2;
        public static final double SECOND_PIVOT_TWO_POSITION = 0.119;
        public static final double SECOND_PIVOT_THREE_POSITION = 0.067;
        //public static final double SECOND_PIVOT_FOUR_POSITION = 1.0
        public static final double SECOND_PIVOT_STATION_POSITION = 0.16;
        public static final double SECOND_PIVOT_GROUND_POSITION = 0.1;
        public static final double secondPivotSpeed = 0.8;
        public static final double PIVOT_INTAKE_SLOW_THRESHOLD = 0;
        public static final double PIVOT_INTAKE_STOP_THRESHOLD = 0;
        
        /*public static final double THIRD_PIVOT_ONE_POSITION = 0.2
        public static final double THIRD_PIVOT_TWO_POSITION = 0.4
        public static final double THIRD_PIVOT_THREE_POSITION = 0.6
        public static final double THIRD_PIVOT_FOUR_POSITION = 1.0
        public static final double THIRD_PIVOT_STATION_POSITION = 0.5
        public static final double THIRD_PIVOT_GROUND_POSITION = 0.1
        public static final double thirdPivotSpeed = 0.1*/
    
        public enum Position {
            LEVEL_1,
            LEVEL_2,
            LEVEL_3,
            GROUND_INTAKE,
            STATION_INTAKE
        }
    
        public enum Direction {
            UP,
            DOWN
        }
    
        public enum PivotControlType {
            Proportional,
            PID,
            PIDWithFeedForward
        }

        public static void setFirstPivotSpeed(double clampedError) {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'setFirstPivotSpeed'");
        }
    }

    public static void setFirstPivotSpeed(double clampedError) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setFirstPivotSpeed'");
    }
}
