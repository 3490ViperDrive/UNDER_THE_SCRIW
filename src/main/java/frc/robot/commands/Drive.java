package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;

public class Drive extends Command{
    
    //TODO which subsystem(s) are used in this command? 


    public Drive(){
        //TODO comment this line out for an initial build
        driveTrain = Drivetrain.getInstance(); //This line is correct. 
    }

}
