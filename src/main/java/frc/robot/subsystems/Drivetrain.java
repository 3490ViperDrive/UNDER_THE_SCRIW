package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

//Extend SubsystemBase for all subsystems!
public class Drivetrain extends SubsystemBase{

    private static Drivetrain instance;
    
    
    //TODO 4 motor controllers (1 for each wheel)
    //TODO 1 MecanumDrive object (constructed using the 4 motors)

    public Drivetrain(){
        instance = this;
        //TODO instantiate the class fields
        //TODO configure motors, if needed
    }



    public void moveDrivetrain(double xMoveSpeed, double yMoveSpeed, double zTurnSpeed){
        //TODO call "driveCartesian(x, y, z) on the mecanumdrive object.
    }

    public Drivetrain getInstance(){
        return this;
    }

}
