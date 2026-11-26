package org.firstinspires.ftc.teamcode.Mechanisms;

public class Robot {
    Flywheel outtake;
    Intake intake;
    ProgrammingBoard board;

    /** Implements the parts with the command system of SolversLib **/
    public Robot() {
        board = new ProgrammingBoard();

        outtake = new Flywheel();
        intake = new Intake();

        // something goes here
    }
}
