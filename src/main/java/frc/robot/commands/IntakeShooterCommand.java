package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.AccordionSubsystem;

public class IntakeShooterCommand extends Command {
    private final AccordionSubsystem accordionSubsystem;

    public IntakeShooterCommand(AccordionSubsystem accordionSubsystem) {
        this.accordionSubsystem = accordionSubsystem;
    }

    @Override
    public void initialize() {
        accordionSubsystem.setIntakeSpeed(Constants.Beak.MAX_FEEDER_WHEELS_INTAKE_SPEED);
    }

    @Override
    public boolean isFinished() {
        accordionSubsystem.setIntakeSpeed(0); // Stop the intake when the command ends
        return false;
    }
}