import java.util.Scanner;
import java.util.Arrays;

public class FlightCatalog
{
    //flight instances have been put
    private Flight flightno1;
    private Flight flightno2;
    private Flight flightno3;
    
    public FlightCatalog()
    {

        flightno1 = new Flight();
        
        flightno2 = new Flight();
        
        flightno3 = new Flight();
    }
    
    //Setting up all the deatils for all flights
    public void setupAllFlightsDetails()
    {

        System.out.println("Please Provide Details For The First Flight: ");
        flightno1.setupAllDetails();
        
        System.out.println("Please Provide Details For The Second Flight: ");
        flightno2.setupAllDetails();
        
        System.out.println("Please Provide Details For the Third Flight: ");
        flightno3.setupAllDetails();   
    }
    
    
    //Displaying inputs from user that was entered for flights
    public void displayAllFlightsDetails()
    {
        System.out.println("The Details For The First Flight: ");
        flightno1.displayAllDetails();
        
        System.out.println("The Details For The Second Flight: ");
        flightno2.displayAllDetails();
        
        System.out.println("The Details For the Third Flight: ");
        flightno3.displayAllDetails();  
    }
    
    //Displaying the flights according the ascending order
    public void displayDurationsAscending() 
    {
        int[] ascendingOrderDurations = {flightno1.getDuration(), flightno2.getDuration(),flightno3.getDuration()};
        
        Arrays.sort(ascendingOrderDurations); //sort array for ascending order
        System.out.println("The Flights' durations sorted as ascending order: " + Arrays.toString(ascendingOrderDurations));
    }    
        
    //Searching for flight number and to see if it matches
    public void search(String flightNumber)
    {
        if (flightno1.getFlightNumber().equals(flightNumber))
        {
            System.out.println("The Flight Number Has Been Matched.");
            flightno1.displayAllDetails();
        }
        else if (flightno2.getFlightNumber().equals(flightNumber))
        {
            System.out.println("The Flight Number Has Been Matched.");
            flightno2.displayAllDetails();
        }
        else if (flightno3.getFlightNumber().equals(flightNumber))
        {
            System.out.println("The Flight Number Has Been Matched.");
            flightno3.displayAllDetails();
        }
        else
        {
            System.out.println("The Flight Number Has Not Been Matched.");
        }
    }
    
    //adding all costs of the flights
    public double allFlightsCost()
    {
        return flightno1.getCost() + flightno2.getCost() + flightno3.getCost();
    }
    
    
    //Displays four options to the user
    public void displayFlightSystemMenu(Scanner c)
    {

        while (true) 
        {
            System.out.println("Menu: ");
            System.out.println("1. Setting Flights");
            System.out.println("2. Display Flight Catalog");
            System.out.println("3. Search For Flight");
            System.out.println("4. Exit");

            System.out.print("select an option from 1 to 4: ");
            int option = c.nextInt();
            c.nextLine();
            
            switch (option) {
                case 1:
                    setupAllFlightsDetails();
                    break;
                case 2:
                    displayAllFlightsDetails();
                    break;
                case 3:
                    System.out.print("You have to enter flight number to search: ");
                    String flightNumber = c.nextLine();
                    search(flightNumber);
                    break;
                case 4:
                    System.out.println("Exit");
                    c.close();
                    return;
                default:
                    System.out.println("Please try again, you enter invalid value.");
            }
        }
    }
    
    
    public static void main(String[] args) 
    {
        Flight flight = new Flight();
        
        flight.setupAllDetails();       
        flight.displayAllDetails();

        Scanner scanner = new Scanner(System.in);
        FlightCatalog catalog = new FlightCatalog(); 
        

        
        catalog.setupAllFlightsDetails(); 
        catalog.displayAllFlightsDetails();
        
        catalog.search("KLM2012");
        
        double taxCost = flight.getFlightEnvironmentalTax();
        System.out.println("The Cost Of Tax On flight: £" + taxCost);
        
        double total = catalog.allFlightsCost();
        System.out.println("Total money from all flights: £" + total);
        
        catalog.displayDurationsAscending();
        catalog.displayFlightSystemMenu(scanner);
    }
}