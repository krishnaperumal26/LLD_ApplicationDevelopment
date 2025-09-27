package org.drive.LiftManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class LiftManagement {
    private List<Lift> lifts;
    public LiftManagement(){
        lifts = new ArrayList<Lift>();
        lifts.add(new Lift("L1", 0 ,5, 4));
        lifts.add(new Lift("L2", 0 ,5, 6));
        lifts.add(new Lift("L3", 6 ,10, 8));
        lifts.add(new Lift("L4", 6 ,10, 10));
        lifts.add(new Lift("L5", 6 ,10, 12));
    }

    public void displayLiftPosition()
    {
        System.out.print("Lifts :");
        for(Lift lift : lifts)
        {
            System.out.print(lift+" ");
        }
        System.out.println();
        System.out.print("Floor :");
        for(Lift lift : lifts)
        {
            System.out.print(lift.getCurrentFloor()+"  ");
        }
        System.out.println();
    }

    public void assignLift(int sourceFloor, int destinationFloor, int numPeople)
    {

    }

    public static void main(String[] args) {
        new LiftManagement().displayLiftPosition();
    }


}
