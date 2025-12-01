import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);


        System.out.println(" ");
        System.out.println(" ");
        System.out.println("YO FOR THOSE WHO ARE NEW HERE");
        System.out.println("--------ITS CALLED A CALC--------");
        System.out.println(" ");
        System.out.println(" ");

        System.out.print("Length of the array of numbers you gonna use to perform: ");
        int length = sc.nextInt();
        int [] numbers = new int[length];
        System.out.println(" ");
        
        System.out.println(" ");
        System.out.print("Enter the numbers you wunt to perform opperations on: ");
        for (int i =0 ;i<numbers.length;i++){
        numbers[i] = sc.nextInt();
        
       }

       
       while(true)
        {
            System.out.println(" ");
            System.out.println("--------------------------------------------------------");
            System.out.println("CHOOSE YOUR OPPERATIONS: 1.+ ,2. - , 3.* , 4./, 5.EXIT");
            System.out.println(" ");
            System.out.print("GO ON DONT BE SHYYY IT CAN HANDLE IT: ");
            System.out.print(" ");
            int opperations = sc.nextInt();
            System.out.println("--------------------------------------------------------");
            System.out.println(" ");

            Opperations opp = new Opperations(numbers);
            
        
            switch (opperations){

                case 1:
                    System.out.println("The sum is: " + opp.add());
                    break;
                
                case 2:
                    System.out.println("The difference is: " + opp.subtract());
                    break;
                
                case 3:
                    System.out.println("The product is: " + opp.multiply());
                    break;
                
                case 4:
                    System.out.println("The quotient is: " + opp.divide());
                    break;

                case 5:
                    System.out.println("Exiting the calculator. Goodbye!");
                    System.out.println("--------------------------------------------------------");
                    break;
                
                default:
                    System.out.println("Invalid input! Please select a valid opperation.");
                    break;

            }
            if (opperations == 5) 
            {
                break;
            }           
        }
    }
}
