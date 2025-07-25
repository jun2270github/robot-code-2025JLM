package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.controller.PIDController;
//import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import frc.robot.Constants.Accordion;
import frc.robot.Constants.Beak;
import frc.robot.Constants.Dashboard;
import frc.robot.commands.*;

public class AccordionSubsystem extends SubsystemBase {
    private static double baseSetpoint = 0;

    private final SparkMax beakMotorController;
    private final SparkMax beakPivotMotorController;
    private final SparkMax stageOnePivotMotorController;
    private final SparkMax stageOneSecondPivotMotorController;
    private final SparkMax stageTwoPivotMotorController;
    //private final DigitalInput intakeFrontBeamBreakSensor;
    //private final DigitalInput intakeBackBeamBreakSensor;
    private final DutyCycleEncoder beakPivotEncoder;
    private final DutyCycleEncoder firstPivotEncoder;
    private final DutyCycleEncoder secondPivotEncoder;
    private final ShuffleboardTab testingTab = Dashboard.TESTING_TAB;
    private double firstTargetPosition = getFirstPositionValue(Accordion.Position.LEVEL_1);
    private double secondTargetPosition = getSecondPositionValue(Accordion.Position.LEVEL_1);
    private double beakTargetPosition;

    private final PIDController newFeedback = new PIDController(0.6, 0, 0);

    private final SparkAbsoluteEncoder absoluteEncoder;
    
        public AccordionSubsystem() {

            beakMotorController = new SparkMax(
                Beak.BEAK_SPARK_MAX_CAN_ID,
                MotorType.kBrushless
            );
            beakPivotEncoder = new DutyCycleEncoder(Beak.BEAK_PIVOT_ENCODER_PORT);
            firstPivotEncoder = new DutyCycleEncoder(Accordion.FIRST_PIVOT_ENCODER_PORT);
            secondPivotEncoder = new DutyCycleEncoder(Accordion.SECOND_PIVOT_ENCODER_PORT);
            beakPivotMotorController = new SparkMax(
                Beak.BEAK_PIVOT_SPARK_MAX_CAN_ID,
                MotorType.kBrushless
            );


            beakTargetPosition = getBeakPivotPosition();
            //elevatorRightMotorController = new CANSparkMax(
                //Accordion.ELEVATOR_RIGHT_SPARK_MAX_ID,
                //MotorType.kBrushless
            
            //elevatorLeftMotorController = new CANSparkMax(
                //Accordion.ELEVATOR_LEFT_SPARK_MAX_ID,
                //MotorType.kBrushless
            
            stageOnePivotMotorController = new SparkMax(
                Accordion.STAGE_ONE_PIVOT_SPARK_MAX_CAN_ID,
                MotorType.kBrushless
            );
            stageOneSecondPivotMotorController = new SparkMax(
                Accordion.STAGE_ONE_SECOND_PIVOT_SPARK_MAX_CAN_ID,
                MotorType.kBrushless
            );
            stageTwoPivotMotorController = new SparkMax(
                Accordion.STAGE_TWO_PIVOT_SPARK_MAX_CAN_ID,
                MotorType.kBrushless
            );
            //stageThreePivotMotorController = new CANSparkMax(
                //Accordion.STAGE_THREE_PIVOT_SPARK_MAX_CAN_ID,
                //MotorType.kBrushless
            
            //elevatorRightMotorController.follow(elevatorLeftMotorController, true);
            //pivotEncoder = new DutyCycleEncoder(Shooter.PIVOT_ENCODER_IO_PORT);
            //pivotEncoder.setDistancePerRotation(Shooter.PIVOT_DISTANCE_PER_ENCODER_ROTATION);
    
            absoluteEncoder = stageOnePivotMotorController.getAbsoluteEncoder();
            //absoluteEncoder = stageTwoPivotMotorController. getAbsoluteEncoder();
            //absoluteEncoder = beakPivotMotorController. getAbsoluteEncoder();

            testingTab.addDouble("Shooter getDistance Value", this::getBeakPivotPositionValue)
                    .withPosition(0, 1)
                    .withSize(2, 2);
            DutyCycleEncoder pivotEncoder;
            testingTab.addDouble("Beak Pivot Abs Enc Value", () -> beakPivotEncoder.get())
                    .withPosition(1, 2)
                    .withSize(2, 2);
            testingTab.addDouble("Pivot 1 Abs Enc Value", () -> firstPivotEncoder.get())
                    .withPosition(2, 2)
                    .withSize(2, 2);
            testingTab.addDouble("Pivot 2Abs Enc Value", () -> secondPivotEncoder.get())
                    .withPosition(3, 2)
                    .withSize(2, 2);
            testingTab.addDouble("Pivot Value", this::getBeakPivotPosition)
                    .withPosition(2, 3)
                    .withSize(2, 2);
            testingTab.addDouble("Pivot Motor Voltage", beakPivotMotorController::get)
                    .withPosition(6, 3)
                    .withSize(2, 2);
            testingTab.addBoolean("Pivot Is Down", this::isDown)
                    .withPosition(4, 0)
                    .withSize(1, 1);
            testingTab.addDouble("Pivot Target Position", this::getBeakTargetPosition)
                    .withPosition(4, 1)
                    .withSize(1, 1);
            testingTab.addDouble("Pivot Target Position Value", this::getBeakTargetPositionValue)
                    .withPosition(4, 2)
                    .withSize(1, 1);
        }
        
        public double getBeakTargetPositionValue() {
            return getBeakTargetPosition();
        }
        private DutyCycleEncoder get() {
            // TODO Auto-generated method stub
            throw new UnsupportedOperationException("Unimplemented method 'getAbsolutePosition'");
        }
        public void setIntakeSpeed(double beakMotorSpeed){
            beakMotorController.set(beakMotorSpeed);
        }
    
        public void setOuttakeSpeed(double beakMotorSpeed){
            beakMotorController.set(-1 * beakMotorSpeed);
        }
        
        public void setBeakPivotSpeed(double beakPivotSpeed){
            beakPivotMotorController.set(beakPivotSpeed);
        }
        public void setSecondPivotSpeed(double secondPivotSpeed){
            stageTwoPivotMotorController.set(secondPivotSpeed);
        }
        public void setFirstPivotSpeed(double firstPivotSpeed){
            stageOnePivotMotorController.set(firstPivotSpeed);
        }
    
    
        /*public void setElevatorSpeed(double leftElevatorMotorSpeed){
            elevatorLeftMotorController.set(leftElevatorMotorSpeed);
        }
        public void setElevatorSpeed(double rightElevatorMotorSpeed){
            elevatorRightMotorController.set(righttElevatorMotorSpeed);
        }*/
    
        public double getBeakPivotPosition() {
            return -1 * (beakPivotEncoder.get() + Beak.BEAK_PIVOT_DISTANCE_OFFSET)
                    * Accordion.PIVOT_DISTANCE_PER_ENCODER_ROTATION;
        }
    
        public double getBeakPivotPositionValue() {
            return getBeakPivotPosition();
        }
        public double getFirstPivotPosition() {
            return -1 * (firstPivotEncoder.get() + Accordion.STAGE_ONE_PIVOT_DISTANCE_OFFSET)
                    * Accordion.PIVOT_DISTANCE_PER_ENCODER_ROTATION;
        }
        public double getSecondPivotPosition() {
            return -1 * (secondPivotEncoder.get() + Accordion.STAGE_TWO_PIVOT_DISTANCE_OFFSET)
                    * Accordion.PIVOT_DISTANCE_PER_ENCODER_ROTATION;
        }
        /*public double getPivotPosition() {
            return -1 * (pivotEncoder.getAbsolutePosition() + Accordion.STAGE_THREE_PIVOT_DISTANCE_OFFSET)
                    * Accordion.PIVOT_DISTANCE_PER_ENCODER_ROTATION;*/
        
    
        public double getBeakPositionValue(Accordion.Position beakPosition) {
            switch (beakPosition) {
                case LEVEL_1 -> {
                    return Accordion.BEAK_PIVOT_ONE_POSITION;
                }
                case LEVEL_2 -> {
                    return Accordion.BEAK_PIVOT_TWO_POSITION;
                }
                case LEVEL_3 -> {
                    return Accordion.BEAK_PIVOT_THREE_POSITION;
                }
                //case LEVEL_4 -> {
                    //return Accordion.BEAK_PIVOT_FOUR_POSITION;
                //}
                case STATION_INTAKE -> {
                    return Accordion.BEAK_PIVOT_STATION_POSITION;
                }
                case GROUND_INTAKE -> {
                    return Accordion.BEAK_PIVOT_GROUND_POSITION;
                }
            }
    
            return 0;
        }
    
        public double getFirstPositionValue(Accordion.Position firstPosition) {
            switch (firstPosition) {
                case LEVEL_1 -> {
                    return Accordion.FIRST_PIVOT_ONE_POSITION;
                }
                case LEVEL_2 -> {
                    return Accordion.FIRST_PIVOT_TWO_POSITION;
                }
                case LEVEL_3 -> {
                    return Accordion.FIRST_PIVOT_THREE_POSITION;
                }
                //case LEVEL_4 -> {
                    //return Accordion.FIRST_PIVOT_FOUR_POSITION;
               // }
                case STATION_INTAKE -> {
                    return Accordion.FIRST_PIVOT_STATION_POSITION;
                }
                case GROUND_INTAKE -> {
                    return Accordion.FIRST_PIVOT_GROUND_POSITION;
                }
            }
    
            return 0;
        }
    
        public double getSecondPositionValue(Accordion.Position secondPosition) {
            switch (secondPosition) {
                case LEVEL_1 -> {
                    return Accordion.SECOND_PIVOT_ONE_POSITION;
                }
                case LEVEL_2 -> {
                    return Accordion.SECOND_PIVOT_TWO_POSITION;
                }
                case LEVEL_3 -> {
                    return Accordion.SECOND_PIVOT_THREE_POSITION;
                }
                //case LEVEL_4 -> {
                    //return Accordion.SECOND_PIVOT_FOUR_POSITION;
                //}
                case STATION_INTAKE -> {
                    return Accordion.SECOND_PIVOT_STATION_POSITION;
                }
                case GROUND_INTAKE -> {
                    return Accordion.SECOND_PIVOT_GROUND_POSITION;
                }
            }
    
            return 0;
        }
    
        /*public double getThirdPositionValue(Accordion.Position thirdPosition) {
            switch (thirdPosition) {
                case LEVEL_1 -> {
                    return Accordion.THIRD_PIVOT_ONE_POSITION;
                }
                case LEVEL_2 -> {
                    return Accordion.THIRD_PIVOT_TWO_POSITION;
                }
                case LEVEL_3 -> {
                    return Accordion.THIRD_PIVOT_THREE_POSITION;
                }
                case LEVEL_4 -> {
                    return Accordion.THIRD_PIVOT_FOUR_POSITION;
                }
                case STATION_INTAKE -> {
                    return Accordion.THIRD_PIVOT_STATION_POSITION;
                }
                case GROUND_INTAKE -> {
                    return Accordion.THIRD_PIVOT_GROUND_POSITION;
                }
            }
    
            return 0;
        }*/
    
        public void setBeakTargetPosition(double beakPosition) {
            double beakTargetPosition = beakPosition;
        }
    
        public void setBeakTargetPosition(Accordion.Position beakPosition) {
            setBeakTargetPosition(getBeakPositionValue(beakPosition));
        }
        public double getBeakTargetPosition() {
            return beakTargetPosition;
    }

    public double newEncoder() {
        return absoluteEncoder.getPosition();
    }

    public void setNewTarget(double setpoint) {
        baseSetpoint = setpoint;
    }

    public void homeSetpoints() {
        baseSetpoint = newEncoder();
    }

    public void newControlMotor() {
        double pidOutput = newFeedback.calculate(newEncoder(), baseSetpoint);

        stageOnePivotMotorController.set(-pidOutput);
        stageOneSecondPivotMotorController.set(pidOutput);
    }

    public void setFirstTargetPosition(double firstPosition) {
        firstTargetPosition = firstPosition;
    }

    public void setTargetPosition(Accordion.Position firstPosition) {
        setFirstTargetPosition(getFirstPositionValue(firstPosition));
    }

    public double getFirstTargetPosition() {
        return firstTargetPosition;
    }

   
   
    public void setSecondTargetPosition(double secondPosition) {
        secondTargetPosition = secondPosition;
    }

    public void setSecondTargetPosition(Accordion.Position secondPosition) {
        setSecondTargetPosition(getSecondPositionValue(secondPosition));
    }

    public double getSecondTargetPosition() {
        return Accordion.SECOND_PIVOT_TWO_POSITION;
    }

    
    
    /*public void setThirdTargetPosition(double thirdPosition) {
        thirdTargetPosition = thirdPosition;
    }

    public void setThirdTargetPosition(Accordion.Position thirdPosition) {
        setThirdTargetPosition(getThirdPositionValue(thirdPosition));
    }

    public double getThirdTargetPosition() {
        return thirdTargetPosition;
    }*/

    public boolean isDown() {
        return Math.abs(getBeakPivotPosition() - Accordion.BEAK_PIVOT_GROUND_POSITION) < 0.2;
    }

    public Command MoveShooterUpCommand(Accordion.Direction direction) {
        return new MoveShooterUpCommand(this);
    }

    public Command MoveShooterDownCommand(Accordion.Direction direction) {
        return new MoveShooterDownCommand(this);
    }

    /*public Command moveToIntakePositionCommand() {
        return new SetPivotPositionCommand(Accordion.Position.GROUND_INTAKE, this);*/
    //}



    public void setPivotVoltage(double volts) {
        double clampedVolts = Math.max(Math.min(volts, Accordion.MAX_PIVOT_VOLTS), Accordion.MIN_PIVOT_SPEED);
        beakMotorController.setVoltage(clampedVolts);
    }


    /*public Command moveToLevelFourPositionCommand() {
        return new SetPivotPositionCommand(Accordion.Position.FOUR, this)
                .alongWith();
    }*/

    public Command intakeShooterCommand() {
        return new IntakeShooterCommand(this);
    }

    public Command outtakeShooterCommand() {
        return new OuttakeShooterCommand(this);
    }

    public Command stopShooterPivotCommand() {
        return new StopShooterPivotCommand(this);
    }

    public Command stopShooterCommand() {
        return new StopShooterCommand();
    }

    public Command maintainPivotPositionCommand() {
        return new MaintainBeakPivotPosition(Accordion.PivotControlType.PIDWithFeedForward, this);
    }

    //public Command maintainPivotPositionTestCommand() {
        //return new MaintainPivotPositionTestCommand(Accordion.PivotControlType.PIDWithFeedForward, this);
    //}
    @Override
    public void periodic() {
        newControlMotor();

        SmartDashboard.putNumber("New Encoder: ", newEncoder());
        SmartDashboard.putNumber("Base Setpoint: ", baseSetpoint);
        SmartDashboard.putNumber("Encoder Value: ", getBeakPivotPositionValue());
        SmartDashboard.putNumber("Target Value: ", getBeakTargetPositionValue());
    }
}
