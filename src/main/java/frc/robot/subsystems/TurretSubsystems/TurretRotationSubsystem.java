// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.TurretSubsystems;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.units.Unit;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

import frc.robot.Constants.MotorConstants;
import frc.robot.Constants.TurretConstants;
import frc.robot.Constants.EncoderConstants;
import frc.robot.Constants.IntakeConstants;

import static edu.wpi.first.units.Units.Rotation;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;


public class TurretRotationSubsystem extends SubsystemBase {

  TalonFX turretRotationMotor = new TalonFX(MotorConstants.TURRET_ROTATION_MOTOR_ID, CANBus.roboRIO());
  CANcoder turretRotationCANCoder = new CANcoder(EncoderConstants.ROTATION_ENCODER_ID, CANBus.roboRIO());
  DigitalInput turretRotationLimitSwitch = new DigitalInput(0);

  private Double turretRotationLowerBound = null; // 0.0
  private Double turretRotationUpperBound = null; // 4.3

  private boolean isTurretBusy = false;

  /** Creates a new TurretRotationSubsystem. */
  public TurretRotationSubsystem() {
    var slot0Configs = new Slot0Configs();
    var talonFXConfigs = new TalonFXConfiguration();

    talonFXConfigs.Feedback.FeedbackRemoteSensorID = turretRotationCANCoder.getDeviceID();
    talonFXConfigs.Feedback.FeedbackSensorSource = FeedbackSensorSourceValue.FusedCANcoder;
    talonFXConfigs.Feedback.SensorToMechanismRatio = TurretConstants.SensorToMechanismRatio;
    talonFXConfigs.Feedback.RotorToSensorRatio = TurretConstants.RotorToSensorRatio;

    slot0Configs.kG = TurretConstants.kG;
    slot0Configs.kS = TurretConstants.kS;
    slot0Configs.kV = TurretConstants.kV;
    slot0Configs.kA = TurretConstants.kA;
    slot0Configs.kP = TurretConstants.kP;
    slot0Configs.kI = TurretConstants.kI;
    slot0Configs.kD = TurretConstants.kD;

    // Set Motion Magic settings
    var motionMagicConfigs = talonFXConfigs.MotionMagic;
    motionMagicConfigs.MotionMagicCruiseVelocity = TurretConstants.CRUISEVELOCITY;
    motionMagicConfigs.MotionMagicAcceleration = TurretConstants.ACCELERATION;
    motionMagicConfigs.MotionMagicJerk = TurretConstants.JERK;

    turretRotationMotor.getConfigurator().apply(talonFXConfigs);
    turretRotationMotor.getConfigurator().apply(motionMagicConfigs);
    turretRotationMotor.getConfigurator().apply(slot0Configs);
  }

  public void forceRotationMotorSpeed(double speed) {
    turretRotationMotor.set(speed);
    
    //System.out.println(turretRotationCANCoder.getPosition());
  }

  public void setRotationMotorSpeed(double speed) {
    if (!isTurretBusy) {
      if (turretRotationLowerBound != null && turretRotationUpperBound != null) {
          if ((turretRotationCANCoder.getPosition().getValueAsDouble() < turretRotationUpperBound && (turretRotationCANCoder.getPosition().getValueAsDouble() > turretRotationLowerBound))) {
            turretRotationMotor.set(speed);
          } else {
            turretRotationMotor.set(0);
          }
        } else {
          turretRotationMotor.set(speed);
        }
    }
  }

  public void setTurretAngle(double degrees) {
    final MotionMagicVoltage m_request = new MotionMagicVoltage(0);
    double rotation = Units.degreesToRotations(degrees);
    // set target position to # rotations
    turretRotationMotor.setControl(m_request.withPosition(rotation));
  }

  public void zeroEncoderFromInit() {
    isTurretBusy = true;

    while (isTurretBusy && !turretRotationLimitSwitch.get()) {
      forceRotationMotorSpeed(0.1);
    }

    isTurretBusy = false;
    forceRotationMotorSpeed(0);

    turretRotationCANCoder.setPosition(0);
    turretRotationLowerBound = -4.3;
    turretRotationUpperBound = 4.3;
  }
  
}
