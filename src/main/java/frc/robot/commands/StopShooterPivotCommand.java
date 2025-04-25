package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.AccordionSubsystem;

public class StopShooterPivotCommand extends Command {
    public final AccordionSubsystem accordionSubsystem;

    public StopShooterPivotCommand(AccordionSubsystem accordionSubsystem) {
        this.accordionSubsystem = accordionSubsystem;
    }

    @Override
    public void initialize() {
        accordionSubsystem.setBeakPivotSpeed(0);
        accordionSubsystem.setFirstPivotSpeed(0);
        accordionSubsystem.setSecondPivotSpeed(0);
        //accordionSubsystem.setThirdPivotSpeed(0);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
