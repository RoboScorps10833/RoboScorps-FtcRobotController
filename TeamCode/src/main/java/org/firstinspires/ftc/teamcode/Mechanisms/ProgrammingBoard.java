package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

/**
 * Class that abstracts away the hardware implementation of motors, servos, etc.
 * Settings for hardware live here and expose the objects for usage
 */
public class ProgrammingBoard {

    // Drivetrain
    MotorEx FrontLeftMotor;
    MotorEx FrontRightMotor;
    MotorEx BackLeftMotor;
    MotorEx BackRightMotor;

    // Intake
    MotorEx IntakeMotor;
    ServoEx FlowerBarServo; // Not put on the robot yet.

    // Flywheel
    MotorEx SmallFlywheelMotor;
    MotorEx BigFlywheelMotor;

    /**
     * Public constructor for initalizing the hardware on programming board.
     * Must be called for any hardware to be used
     */
    public void init(HardwareMap hwMap) {
        FrontLeftMotor = new MotorEx(hwMap, "frontLeftMotor");
        FrontRightMotor = new MotorEx(hwMap, "frontRightMotor");
        BackLeftMotor = new MotorEx(hwMap, "backLeftMotor");
        BackRightMotor = new MotorEx(hwMap, "backRightMotor");

        IntakeMotor = new MotorEx(hwMap, "Intake");
        IntakeMotor.setInverted(false);
        IntakeMotor.setRunMode(Motor.RunMode.VelocityControl);
        SmallFlywheelMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);

        FlowerBarServo = new ServoEx(hwMap, "FlowerServo", 0, 90);
        FlowerBarServo.setInverted(false);

        SmallFlywheelMotor = new MotorEx(hwMap, "SmallFlywheelMotor");
        SmallFlywheelMotor.setRunMode(Motor.RunMode.VelocityControl);
        SmallFlywheelMotor.setInverted(false);
        SmallFlywheelMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        SmallFlywheelMotor.setVeloCoefficients(0, 0, 0);
        SmallFlywheelMotor.setFeedforwardCoefficients(0, 0, 0);

        BigFlywheelMotor = new MotorEx(hwMap, "BigFlywheelMotor");
        BigFlywheelMotor.setRunMode(Motor.RunMode.VelocityControl);
        BigFlywheelMotor.setInverted(false);
        BigFlywheelMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
        BigFlywheelMotor.setVeloCoefficients(0, 0, 0);
        BigFlywheelMotor.setFeedforwardCoefficients(0, 0, 0);
    }
}
