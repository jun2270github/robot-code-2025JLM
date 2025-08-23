package frc.robot;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.PS5Controller;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.shuffleboard.ShuffleboardTab;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.ParallelCommandGroup;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.Constants.Accordion;
import frc.robot.autos.*;
import frc.robot.commands.*;
import frc.robot.subsystems.*;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
    /* Controllers */
    private final Joystick driver = new Joystick(1);
    private final Joystick operator = new Joystick(0);

    /* Drive Controls */
    private final int translationAxis = PS5Controller.Axis.kLeftY.value;
    private final int strafeAxis = PS5Controller.Axis.kLeftX.value;
    private final int rotationAxis = PS5Controller.Axis.kRightX.value;

    /* Driver Buttons */
    private final JoystickButton zeroGyro = new JoystickButton(driver, PS5Controller.Button.kTriangle.value);
    private final JoystickButton robotCentric = new JoystickButton(driver, PS5Controller.Button.kL1.value);
    private final JoystickButton setNewBaseTarget = new JoystickButton(driver, PS5Controller.Button.kCross.value);
    /*Operator Buttons */
    private final Trigger climbUp = new Trigger(() -> operator.getPOV() == 0);
    private final Trigger climbDown = new Trigger(() -> operator.getPOV() == 180);
    private final JoystickButton intake = new JoystickButton(operator, PS5Controller.Button.kR2.value);
    private final JoystickButton outtake = new JoystickButton(operator, PS5Controller.Button.kL2.value);
    private final JoystickButton secondLevel = new JoystickButton(operator, PS5Controller.Button.kL1.value);
    private final JoystickButton thirdLevel = new JoystickButton(operator, PS5Controller.Button.kCircle.value);
    private final JoystickButton station = new JoystickButton(operator, PS5Controller.Button.kSquare.value);


    /* Subsystems */
    private final Swerve s_Swerve = new Swerve();
    private final ClimberSubsystem s_Climber = new ClimberSubsystem();
    private final AccordionSubsystem s_Accordion = new AccordionSubsystem();



    /** The container for the robot. Contains subsystems, OI devices, and commands. */
    public RobotContainer() {

        s_Accordion.homeSetpoints();

        s_Swerve.setDefaultCommand(
            new TeleopSwerve(
                s_Swerve, 
                () -> MathUtil.applyDeadband(-driver.getRawAxis(translationAxis), 0.2), 
                () -> MathUtil.applyDeadband(-driver.getRawAxis(strafeAxis), 0.2),
                () -> MathUtil.applyDeadband(-driver.getRawAxis(rotationAxis), 0.2), 
                () -> robotCentric.getAsBoolean()
            )
        );

        // Configure the button bindings
        configureButtonBindings();
    }

    /**
     * Use this method to define your button->command mappings. Buttons can be created by
     * instantiating a {@link GenericHID} or one of its subclasses ({@link
     * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
     * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
     */
    private void configureButtonBindings() {
        setNewBaseTarget.onTrue(new InstantCommand(() -> s_Accordion.setNewTarget(0.65)));
        /* Driver Buttons */
        zeroGyro.onTrue(new InstantCommand(() -> s_Swerve.zeroHeading()));
        climbUp.whileTrue(new ClimberUpCommand(s_Climber));
        climbDown.whileTrue(new ClimberDownCommand(s_Climber));
        intake.whileTrue(new IntakeShooterCommand(s_Accordion));
        intake.onFalse(new InstantCommand(() -> s_Accordion.setIntakeSpeed(0)));
        outtake.whileTrue(new OuttakeShooterCommand(s_Accordion));
        outtake.onFalse(new InstantCommand(() -> s_Accordion.setOuttakeSpeed(0)));
        secondLevel.onTrue(
            new ParallelCommandGroup(
        new MaintainBeakPivotPosition(Accordion.PivotControlType.Proportional,s_Accordion),
        
        new MaintainStageOnePivotPosition(Accordion.PivotControlType.Proportional,s_Accordion),
        
        new MaintainStageTwoPivotPosition(Accordion.PivotControlType.Proportional,s_Accordion))
        );
        thirdLevel.onTrue(
            new ParallelCommandGroup(
            new MaintainBeakPivotPosition(Accordion.PivotControlType.Proportional,s_Accordion),
            new MaintainStageOnePivotPosition(Accordion.PivotControlType.Proportional,s_Accordion),
            new MaintainStageTwoPivotPosition(Accordion.PivotControlType.Proportional,s_Accordion))
        );
        station.onTrue(
            new ParallelCommandGroup(
            new MaintainBeakPivotPosition(Accordion.PivotControlType.Proportional,s_Accordion),
            new MaintainStageOnePivotPosition(Accordion.PivotControlType.Proportional,s_Accordion),
            new MaintainStageTwoPivotPosition(Accordion.PivotControlType.Proportional,s_Accordion))
        );
        



    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        // An ExampleCommand will run in autonomous
        return new exampleAuto(s_Swerve);
    }

    public void setupDashboard(ShuffleboardTab shuffleboardTab) {
        
  }
}
