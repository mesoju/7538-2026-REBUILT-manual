// // Copyright (c) FIRST and other WPILib contributors.
// // Open Source Software; you can modify and/or share it under the terms of
// // the WPILib BSD license file in the root directory of this project.

// package frc.robot.subsystems.TurretSubsystems;

// import com.ctre.phoenix6.configs.MotorOutputConfigs;
// import com.ctre.phoenix6.configs.Slot0Configs;
// import com.ctre.phoenix6.configs.TalonFXConfiguration;
// import com.ctre.phoenix6.controls.DynamicMotionMagicVoltage;
// import com.ctre.phoenix6.controls.Follower;
// import com.ctre.phoenix6.controls.MotionMagicVoltage;
// import com.ctre.phoenix6.controls.PositionVoltage;
// import com.ctre.phoenix6.hardware.TalonFX;
// import com.ctre.phoenix6.signals.MotorAlignmentValue;
// import com.ctre.phoenix6.signals.NeutralModeValue;

// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import frc.robot.Constants.MotorConstants;
// import frc.robot.Constants.TurretRotationSubsystemV2Constants;

// public class TurretRotationSubsystemV2 extends SubsystemBase {
//   /** Creates a new turretRotationMotor. */
//   TalonFX turretRotationMotor = new TalonFX(MotorConstants.TURRET_ROTATION_MOTOR_ID);
//   Double kG, kS, kV, kA, kP, kI, kD;
//   public TurretRotationSubsystemV2() {
//     var slot0Configs = new Slot0Configs();
//     var talonFXConfigs = new TalonFXConfiguration();
    
//     slot0Configs.kG = TurretRotationSubsystemV2Constants.kG;
//     slot0Configs.kS = TurretRotationSubsystemV2Constants.kS;
//     slot0Configs.kV = TurretRotationSubsystemV2Constants.kV;
//     slot0Configs.kA = TurretRotationSubsystemV2Constants.kA;
//     slot0Configs.kP = TurretRotationSubsystemV2Constants.kP;
//     slot0Configs.kI = TurretRotationSubsystemV2Constants.kI;
//     slot0Configs.kD = TurretRotationSubsystemV2Constants.kD;

//     // Set Motion Magic settings
//     var motionMagicConfigs = talonFXConfigs.MotionMagic;
//     motionMagicConfigs.MotionMagicCruiseVelocity = TurretRotationSubsystemV2Constants.CRUISEVELOCITY;
//     motionMagicConfigs.MotionMagicAcceleration = TurretRotationSubsystemV2Constants.ACCELERATION;
//     motionMagicConfigs.MotionMagicJerk = TurretRotationSubsystemV2Constants.JERK;

//     turretRotationMotor.getConfigurator().apply(talonFXConfigs);
//     turretRotationMotor.getConfigurator().apply(motionMagicConfigs);
//     turretRotationMotor.getConfigurator().apply(slot0Configs);
    
//   }

//   public void turretRotationPosition(double rotations) {
  
//     final MotionMagicVoltage m_request = new MotionMagicVoltage(0);
//     // set target position to # rotations
//     turretRotationMotor.setControl(m_request.withPosition(rotations));

//   }

//   /* 
//   public void dynamicTurretRotationPosition (double rotations) {
  
//   final DynamicMotionMagicVoltage m_request =
//     new DynamicMotionMagicVoltage(0, 80, 400).withJerk(4000);

//   if (m_joy.getAButton()) {
//     // while the joystick A button is held, use a slower profile
//     m_request.Velocity = 40; // rps
//     m_request.Acceleration = 80; // rot/s^2
//     m_request.Jerk = 400; // rot/s^3
//   } else {
//     // otherwise use a faster profile
//     m_request.Velocity = 80; // rps
//     m_request.Acceleration = 400; // rot/s^2
//     m_request.Jerk = 4000; // rot/s^3
//   }

//   // set target position to 100 rotations
//   turretRotationMotor.setControl(m_request.withPosition(100));
//   }
//  */
  
  
// }
