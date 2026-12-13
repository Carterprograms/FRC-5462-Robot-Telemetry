// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj.DataLogManager;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.RobotController;

import frc.robot.telemetry.TelemetryManager;
import frc.robot.telemetry.TelemetryConfig;
import frc.robot.telemetry.sim.SimulatedDrivetrain;

public class Robot extends TimedRobot {
  private Command m_autonomousCommand;
  private TelemetryManager telemetry;
  private TelemetryConfig telemetryConfig;

  private final RobotContainer m_robotContainer;

  public Robot() {
    m_robotContainer = new RobotContainer();
  }

  @Override
  public void robotInit() {
    DataLogManager.start();

    telemetryConfig = new TelemetryConfig();
    telemetry = new TelemetryManager(telemetryConfig);
    
    telemetry.registerSubsystem(new SimulatedDrivetrain());
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();

    telemetry.logDouble("/Robot/BatteryVoltage",
      RobotController.getBatteryVoltage());

    telemetry.logBoolean("/Robot/Enabled",
      DriverStation.isEnabled());

    telemetry.logString("/Robot/Mode",
      DriverStation.isTeleop() ? "TeleOp" :
      DriverStation.isAutonomous() ? "Autonomous" : "Disabled");

    telemetry.publishAll();
  }

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void disabledExit() {}

  @Override
  public void autonomousInit() {
    m_autonomousCommand = m_robotContainer.getAutonomousCommand();

    if (m_autonomousCommand != null) {
      CommandScheduler.getInstance().schedule(m_autonomousCommand);
    }
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void autonomousExit() {}

  @Override
  public void teleopInit() {
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopPeriodic() {}

  @Override
  public void teleopExit() {}

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {}

  @Override
  public void testExit() {}
}
