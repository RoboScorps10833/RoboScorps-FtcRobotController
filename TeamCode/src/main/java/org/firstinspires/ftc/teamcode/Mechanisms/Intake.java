package org.firstinspires.ftc.teamcode.Mechanisms;

import androidx.annotation.NonNull;

import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.sql.Wrapper;
import java.util.List;

import dev.frozenmilk.dairy.core.Feature;
import dev.frozenmilk.dairy.core.dependency.Dependency;
import dev.frozenmilk.dairy.core.dependency.VoidDependency;
import dev.frozenmilk.dairy.core.dependency.annotation.SingleAnnotation;
import dev.frozenmilk.mercurial.commands.Lambda;
import dev.frozenmilk.mercurial.subsystems.Subsystem;
import kotlin.annotation.MustBeDocumented;

/**
 * Intake Subsystem created using Dairy that uses Mecruial commands.
 */
public class Intake implements Subsystem {

    /*
     * See https://docs.dairy.foundation/Core/features/writing_using_features and
     * https://github.com/Dairy-Foundation/Dairy/blob/master/TeamCode/src/main/java/org/firstinspires/ftc/teamcode/examples/mercurial/JavaSubsystem.java
     *  for rationele for boilerplate.
     *
     * Due to the nature of this library, everything must be static or forced to be in this
     * class...
     */

    private Intake() {}
    public static final Intake INSTANCE = new Intake();

    private Dependency<?> dependency = Subsystem.DEFAULT_DEPENDENCY
            .and(new SingleAnnotation<>(Attach.class))
            .and(ProgrammingBoard.INSTANCE.getDependency());

    // The annotation to attach this system
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @MustBeDocumented
    @Inherited
    public @interface Attach{}


    @NonNull
    @Override
    public Dependency<?> getDependency() {
        return dependency;
    }

    @Override
    public void setDependency(@NonNull Dependency<?> dependency) {
        this.dependency = dependency;
    }

    /* Hooks */

    public void preUserInitHook(@NonNull Wrapper opMode) {
        // default command should be set up here, not in the constructor
        init(ProgrammingBoard.INSTANCE);
        //setDefaultCommand(simpleCommand());
    }


    public void cleanup(@NonNull Wrapper opMode) {
        isOn = false;
        isForwards = true;
        intakeSpeed = 0;
        board = null;
    }


    boolean isOn;
    boolean isForwards;
    double intakeSpeed;

    ProgrammingBoard board;

    /**
     * Constructor for Intake. Requires the programming board.
     * @param programmingBoard Use global board created in system.
     */
    public void init(ProgrammingBoard programmingBoard) {
        isOn = false;
        isForwards = true;
        intakeSpeed = 0.5;
        board = programmingBoard;

        register();
    }

    /* Commands */

    /**
     * Turns the intake on
     * @return Command
     */
    @NonNull
    public static Lambda spinUp() {
        return new Lambda("spinUp")
                .setInit(() -> {
                });
    }

    /**
     * Turns the intake off
     * @return Command
     */
    @NonNull
    public static Lambda spinOff() {
        return new Lambda("spinOff").setInit(() -> {
        });
    }

    /**
     * Turns the intake on, but in reverse
     * @return Command
     */
    @NonNull
    public static Lambda spinReverse() {
        return new Lambda("spinReverse").setInit(() -> {
        });
    }

}
