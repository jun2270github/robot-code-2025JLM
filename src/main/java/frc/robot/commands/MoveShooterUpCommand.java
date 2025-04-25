package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.subsystems.AccordionSubsystem;

public class MoveShooterUpCommand extends Command{
    private final AccordionSubsystem accordionSubsystem;

    public MoveShooterUpCommand(AccordionSubsystem accordionSubsystem) {
        this.accordionSubsystem = accordionSubsystem;
    }

    @Override
    public void initialize() {
        accordionSubsystem.setBeakPivotSpeed(Constants.Beak.beakPivotSpeed);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}

