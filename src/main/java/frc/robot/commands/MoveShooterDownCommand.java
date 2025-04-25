package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.AccordionSubsystem;

public class MoveShooterDownCommand extends Command{
    private final AccordionSubsystem accordionSubsystem;

    public MoveShooterDownCommand(AccordionSubsystem accordionSubsystem) {
        this.accordionSubsystem = accordionSubsystem;
    }

    @Override
    public void initialize() {
        accordionSubsystem.setBeakPivotSpeed(-1 * Constants.Beak.beakPivotSpeed);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}