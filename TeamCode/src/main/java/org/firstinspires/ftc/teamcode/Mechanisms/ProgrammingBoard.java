package org.firstinspires.ftc.teamcode.Mechanisms;

import androidx.annotation.NonNull;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.seattlesolvers.solverslib.hardware.motors.CRServoEx;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import dev.frozenmilk.dairy.core.Feature;
import dev.frozenmilk.dairy.core.FeatureRegistrar;
import dev.frozenmilk.dairy.core.dependency.Dependency;
import dev.frozenmilk.dairy.core.dependency.annotation.SingleAnnotation;
import dev.frozenmilk.dairy.core.util.OpModeLazyCell;
import dev.frozenmilk.dairy.core.wrapper.Wrapper;
import dev.frozenmilk.mercurial.Mercurial;
import dev.frozenmilk.mercurial.subsystems.Subsystem;

/**
 * Class that abstracts away the hardware implementation of motors, servos, etc.
 * Settings for hardware live here and expose the objects for usage
 */
public class ProgrammingBoard implements Feature {
    // Needs to be a feature because we're using Dairy
    // Subsystems are features but with Mercuial hooks

    /*
     * Boilerplate for Dairy features
     * See [Dairy Foundation Docs](https://docs.dairy.foundation/Core/features/writing_using_features)
     * for setup
     */

    private Dependency<?> dependency = new SingleAnnotation<>(Mercurial.Attach.class);
    @NonNull
    @Override
    public Dependency<?> getDependency() {
        return dependency;
    }

    @Override
    public void setDependency(@NonNull Dependency<?> dependency) {
        this.dependency = dependency;
    }

    // Since this is a singleton, the constructuor should be private
    private ProgrammingBoard() {}
    public static final ProgrammingBoard INSTANCE = new ProgrammingBoard();

    @Override
    public void preUserInitHook(@NonNull Wrapper opMode) {
        init(opMode.getOpMode().hardwareMap);

        // TODO: Add Bulk Caching
    }

    // Annotation to be able to use the Programming Board.
    // The @ProgrammingBoard.Attach annotation
    @Target(ElementType.TYPE)
    @Retention(RetentionPolicy.RUNTIME)
    public @interface Attach {}

    /*
     * Programming Board code (As seen in Learn Java for FTC)
     */

    // Drivetrain
    public final OpModeLazyCell<MotorEx> FrontLeftMotor =
            new OpModeLazyCell<>(() -> new MotorEx(FeatureRegistrar.getActiveOpMode().hardwareMap, "frontLeftMotor"));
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
     *  Initalizer for the hardware on programming board.
     * Must be called for any hardware to be used
     */
    private void init(HardwareMap hwMap) {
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
