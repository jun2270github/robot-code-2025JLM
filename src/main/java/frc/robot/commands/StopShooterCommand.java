package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.AccordionSubsystem;

public class StopShooterCommand extends Command {
    private AccordionSubsystem accordionSubsystem;
    
        public void stopShooterCommand(AccordionSubsystem accordionSubsystem) {
            this.accordionSubsystem = accordionSubsystem;
    }

    @Override
    public void initialize() {
        accordionSubsystem.setIntakeSpeed(0);
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
