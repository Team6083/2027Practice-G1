// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.DoubleSolenoid;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.PneumaticsModuleType;
import edu.wpi.first.wpilibj.Solenoid;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.studica.frc.AHRS;
import com.studica.frc.AHRS.NavXComType;
/**
 * The methods in this class are called automatically corresponding to each
 * mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the
 * package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {
  private VictorSPX leftfront = new VictorSPX(34);
  private TalonSRX leftback=new TalonSRX(21);
  private VictorSPX rightfront=new VictorSPX(35);
  private TalonSRX rightback=new TalonSRX(22);
  private final XboxController m_stick = new XboxController(0);
  private AHRS navx = new AHRS(NavXComType.kMXP_SPI);
  Encoder encoder=new Encoder(1, 0);
 private final DoubleSolenoid m_doubleSolenoid =
      new DoubleSolenoid(PneumaticsModuleType.REVPH, 1, 2);
DoubleSolenoid exampleDouble = new DoubleSolenoid(PneumaticsModuleType.CTREPCM, 1, 2);



  /**
   * This function is run when the robot is first started up and should be used
   * for any
   * initialization code.
   */
  public Robot() {
  




  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items
   * like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>
   * This runs after the mode specific periodic functions, but before LiveWindow
   * and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
    
  }

  /**
   * This autonomous (along with the chooser code above) shows how to select
   * between different
   * autonomous modes using the dashboard. The sendable chooser code works with
   * the Java
   * SmartDashboard. If you prefer the LabVIEW Dashboard, remove all of the
   * chooser code and
   * uncomment the getString line to get the auto name from the text box below the
   * Gyro
   *
   * <p>
   * You can add additional auto modes by adding additional comparisons to the
   * switch structure
   * below with additional strings. If using the SendableChooser make sure to add
   * them to the
   * chooser code above as well.
   */
  @Override
  public void autonomousInit() {
    
    // m_autoSelected = SmartDashboard.getString("Auto Selector", kDefaultAuto);
  }

  /** This function is called periodically during autonomous. */
  @Override
  public void autonomousPeriodic() {

  }

  /** This function is called once when teleop is enabled. */
  @Override
  public void teleopInit() {
  encoder.reset();
  navx.reset();

  }

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {
      rightfront.setInverted(true);
      rightback.setInverted(true);
      leftfront.setInverted(false);
      leftback.setInverted(false);
    double rawTicks = leftback.getSensorCollection().getQuadraturePosition();
    double encoderAngle = (rawTicks / 4096.0) * 360.0;
    SmartDashboard.putNumber("Encoder Angle", encoderAngle);
    double GyroAngle = navx.getAngle();
    SmartDashboard.putNumber("Gyro Angle",GyroAngle);
    double rightSpeed = m_stick.getLeftY();
    double leftSpeed = m_stick.getRightY();
    rightfront.set(VictorSPXControlMode.PercentOutput, rightSpeed * 0.5);
    rightback.set(TalonSRXControlMode.PercentOutput, rightSpeed * 0.5);
    leftfront.set(VictorSPXControlMode.PercentOutput, leftSpeed * 0.5);
    leftback.set(TalonSRXControlMode.PercentOutput, leftSpeed * 0.5);
    m_doubleSolenoid.set(DoubleSolenoid.Value.kForward);
    m_doubleSolenoid.set(DoubleSolenoid.Value.kReverse);

  }

  /** This function is called once when the robot is disabled. */
  @Override
  public void disabledInit() {
  }

  /** This function is called periodically when disabled. */
  @Override
  public void disabledPeriodic() {
  }

  /** This function is called once when test mode is enabled. */
  @Override
  public void testInit() {
  }

  /** This function is called periodically during test mode. */
  @Override
  public void testPeriodic() {
  }

  /** This function is called once when the robot is first started up. */
  @Override
  public void simulationInit() {
  }

  /** This function is called periodically whilst in simulation. */
  @Override
  public void simulationPeriodic() {
  }
}
