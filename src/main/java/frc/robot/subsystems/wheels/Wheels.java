package frc.robot.subsystems.wheels;

import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;
import frc.robot.Constants.WheelConstants;
import net.calicoctl.bulldoglib.control.BulldogSparkFlex;

public class Wheels extends SubsystemBase {
    
 private final BulldogSparkFlex wheelMotor;

  public Wheels() {

    wheelMotor = new BulldogSparkFlex(WheelConstants.wheelID, 
    "wheelMotor", 
    new SparkFlexConfig(), 
    MotorType.kBrushless, 
    false, 
    Constants.tuningMode);

  }

  public void stopWheelMotors() {
    wheelMotor.stop();
  }

  public void setWheelMotors(double speed) {
    wheelMotor.set(speed);
  }
    
}
