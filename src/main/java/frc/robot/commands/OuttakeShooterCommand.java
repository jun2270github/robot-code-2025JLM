package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.AccordionSubsystem;

public class OuttakeShooterCommand extends Command {
    private final AccordionSubsystem accordionSubsystem;

    public OuttakeShooterCommand(AccordionSubsystem accordionSubsystem) {
        this.accordionSubsystem = accordionSubsystem;
        addRequirements(accordionSubsystem);
    }

    @Override
    public void initialize() {
        accordionSubsystem.setIntakeSpeed(Constants.Beak.MAX_FEEDER_WHEELS_INTAKE_SPEED);
    }

    @Override
    public boolean isFinished() { // Stop the outtake when the command ends
        return false;
    }
}
