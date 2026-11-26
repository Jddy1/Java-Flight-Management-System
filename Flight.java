import java.util.Scanner;

/**
 * Represents a Flight System
 *
 * @author K. Mustafa
 * @Date 13th Oct 2024
 */
public class Flight
{
    //Fields for the class
    private String flightNumber;  // number of flight
    private String destination;   // place of arrival
    private int duration;         // duration of flight in minutes
    private double cost;          // cost of flight

    
    /**
     * Default constructor. Its purpose is to Initialise fields to default values.
     */
    public Flight()
    {
        flightNumber = "";
        destination = "";
        duration = 0;
        cost = 75.99;
    }
    
    /** 
    * (Second Constructor)
    * @param  newFlightNumber The number to give to the flight.
    * @param  newDestination  The name to give to the landing place of the plane.
    * @param  newduration The total number of minutes to give to the flight.
    */
    public Flight(String newFlightNumber, String newDestination, int newDuration, double cost)
    {
        flightNumber = newFlightNumber;
        destination = newDestination;
        duration = newDuration;
        cost = 75.99;
    }

    /* ## GET/SET METHODS(S) ### */
    /**
     * Get the flight's number
     * 
     * @return The flight's number
     */
    public String getFlightNumber()
    {
        return flightNumber; 
    }

    /** 
     * Set the flight's number 
     * 
     * @param newflightNum The new number for the flight
     */
    public void setFlightNumber(String newFlightNumber)
    {
        flightNumber = newFlightNumber;
    }

    /**
     *  Get the destination of the flight
     * 
     * @return The destination of the flight
     */
    public String getDestination()
    {
        return destination;
    }
    
    /**## Set the destination of the flght 
     * 
     * @param newDestination The new destination for the flight
     * 
     */
    public void setDestination(String newDestination) 
    {
        destination = newDestination;
    }

    /**
     * Get the duration of the flight
     * 
     * @return The duration of the flight
     * 
     */
    public int getDuration()
    {
        return duration;
    }
    
    /**## Set the duration of the flight 
     * 
     * @param newDuration The new duration for the flight
     * 
     */
    public void setDuration(int newDuration) 
    {
        duration = newDuration;
    }
    
        /**
     * Get the cost of the flight
     * 
     * @return The cost of the flight
     * 
     */
    public double getCost()
    {
        return cost;
    }
    
    /**## Set the cost of the flight 
     * 
     * @param newCost The new duration for the flight
     * 
     */
    public void setCost(double newCost) 
    {
        cost = newCost;
    }
    
    
    //Based on the input of user, the details will be set.
    public void setupAllDetails()
    {
        Scanner s = new Scanner(System.in);
        
        System.out.println("Please Enter Your Flight Number: "); //asks user for flight number
        flightNumber = s.nextLine();//store input
        
        System.out.println("Please Enter The Place Of your Destination: ");
        destination = s.nextLine();
        
        while (true) //loop used to make sure user enters a number between the specified range
        {
            System.out.print("Please Enter The Duration Of The Flight In Minutes: ");
            duration = s.nextInt();
            
            if (duration > 0 && duration <= 4320) 
            {
                break; //if input of user is valid, no need to continue the loop
            } else 
            {
                System.out.println("Please Try Again. The Duration Time (0 and 4320) mins.");
            }
        }
        
        System.out.println("Please Enter The Cost Of The Flight: ");
        cost = s.nextDouble();
    }
    
    //Displaying all the inputs from user for each question of the flight
    public void displayAllDetails()
    {
        System.out.println("The Details You Have Provided!!");
        System.out.println("The Required Number For The Flight: " + flightNumber);
        System.out.println("The Destination Of The Flight: " + destination);
        System.out.println("The Duration Of The Fligth: " + duration + " mins");
        System.out.println("The Cost Of The Flight: £" + cost );
    }
    
    /**
     * Calculating the flight environmental tax based on the duration of flight
     * 
     * @return Environmental tax cost
     */
    public double getFlightEnvironmentalTax()
    {
        if (duration < 60)
        {
            return 500;
        }
        else if (duration >= 60 && duration < 180)
        {
            return 400;
        }
        else if (duration >= 180 && duration < 390)
        {
            return 175;
        }
        else if (duration >= 390 && duration < 600)
        {
            return 275;
        }
        else
        {
            return 475;
        }
    }
}



