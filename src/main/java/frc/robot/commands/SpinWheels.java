package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.wheels.Wheels;

public class SpinWheels extends Command {

  private final Wheels m_wheels;
  private final double m_speed;

  public SpinWheels(Wheels wheels, double speed) {

    m_wheels = wheels;
    addRequirements(m_wheels);

    m_speed = speed;
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    m_wheels.setWheelMotors(m_speed);
  }

  @Override
  public boolean isFinished() {
    return false;
  }

  @Override
  public void end(boolean interrupted) {
    m_wheels.stopWheelMotors();
  }
}