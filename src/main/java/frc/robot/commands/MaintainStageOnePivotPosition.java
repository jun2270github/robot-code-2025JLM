package frc.robot.commands;

import edu.wpi.first.math.controller.ArmFeedforward;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.AccordionSubsystem;

import static frc.robot.Constants.Accordion.*;
import static frc.robot.Constants.Accordion;

public class MaintainStageOnePivotPosition extends Command {
    private static final double MAX_INTAKE_PIVOT_VOLTS = 0;
        private final AccordionSubsystem accordionSubsystem;
        private final PIDController pidController;
        private final ArmFeedforward armFeedforward;
        private final Accordion.PivotControlType pivotControlType;
    
        public MaintainStageOnePivotPosition(Accordion.PivotControlType controlType, AccordionSubsystem accordionSubsystem) {
            this.accordionSubsystem = accordionSubsystem;
            this.pivotControlType = controlType;
            this.pidController = new PIDController(PIVOT_kP, PIVOT_kI, PIVOT_kD);
            this.armFeedforward = new ArmFeedforward(PIVOT_kS, PIVOT_kG, PIVOT_kV, PIVOT_kA);
            //addRequirements(accordionSubsystem);
        }
    
        @Override
        public void execute(){
            double targetPosition = accordionSubsystem.getFirstTargetPosition();
            double currentPosition = accordionSubsystem.getFirstPivotPosition();
    
            switch (pivotControlType) {
                case Proportional -> {
                    double errorWithPCoefficient =  PIVOT_P_COEFFICIENT * calculateProportionalError();
                    double clampedError = Math.max(Math.min(errorWithPCoefficient, MAX_PIVOT_SPEED), MIN_PIVOT_SPEED);
                    accordionSubsystem.setFirstPivotSpeed(clampedError);
                }
                
                case PID -> {
                    double clampedError = Math.max(
                            Math.min(-1 * pidController.calculate(currentPosition, targetPosition), MAX_PIVOT_VOLTS),
                            MIN_PIVOT_VOLTS
                    );
                    accordionSubsystem.setPivotVoltage(clampedError);
                }
                case PIDWithFeedForward -> {
                    double feedforward = armFeedforward.calculate(targetPosition, PIVOT_FEEDFORWARD_VELOCITY);
                    if (accordionSubsystem.getFirstPivotPosition() < 1) {
                        feedforward *= -1;
                    }
    
                    double error = -1 * pidController.calculate(currentPosition, targetPosition)
                            + feedforward;
                    double clampedError = Math.max(
                            Math.min(error, MAX_PIVOT_VOLTS),
                            MIN_PIVOT_VOLTS
                    );
    
                    if (accordionSubsystem.getFirstTargetPosition() == accordionSubsystem.getFirstPositionValue(Position.LEVEL_1)
                        && accordionSubsystem.getFirstPivotPosition() < Constants.Accordion.PIVOT_INTAKE_SLOW_THRESHOLD) {
                        clampedError = Math.max(
                            Math.min(clampedError, MAX_INTAKE_PIVOT_VOLTS), -1 * MAX_INTAKE_PIVOT_VOLTS
                    );
                }

                if (accordionSubsystem.getBeakTargetPosition() == accordionSubsystem.getFirstPositionValue(Position.LEVEL_1)
                    && accordionSubsystem.getFirstPivotPosition() < Constants.Accordion.PIVOT_INTAKE_STOP_THRESHOLD) {
                    clampedError = 0;
                }

                // pidErrorEntry.setDouble(-1 * pidController.calculate(currentPosition, targetPosition));
                // feedforwardErrorEntry.setDouble(feedforward);
                // pidWithFeedForwardErrorEntry.setDouble(error);
                // pidWithFeedForwardClampedErrorEntry.setDouble(clampedError);

                accordionSubsystem.setPivotVoltage(clampedError);
            }
        }
    }

      @Override
    public boolean isFinished(){
        return false;
    }

    private double calculateProportionalError() {
        return accordionSubsystem.getBeakTargetPosition() - accordionSubsystem.getFirstPivotPosition();
    }
}

