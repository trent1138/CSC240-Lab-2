import java.util.Scanner;

public class CommissionCalculator {

    private Auto autoPolicy;
    private Home homePolicy;
    private Life lifePolicy;
    private Scanner input;

    public CommissionCalculator()
    {
        autoPolicy = new Auto("", "", "", "", 0, 0);
        homePolicy = new Home();
        lifePolicy = new Life("", "", 0, 0);
        input = new Scanner(System.in);
    }


    public void Run()
    {
        int choice = 0;

        while (choice != 7){
            //prints menu
            System.out.println("-----------------------------"+ "\n");
            System.out.println("Welcome to Parkland Insurance" + "\n");
            System.out.println("-----------------------------"+ "\n");
            System.out.println("1) Enter auto insurance policy information" + "\n");
            System.out.println("2) Enter home insurance policy information" + "\n");
            System.out.println("3) Enter life insurance policy information" + "\n");
            System.out.println("4) Compute commission and print auto policy" + "\n");
            System.out.println("5) Compute commission and print home policy" + "\n");
            System.out.println("6) Compute commission and print life policy" + "\n");
            System.out.println("7) Quit" + "\n");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter first name of insured: ");
                    String afirst = input.nextLine();

                    System.out.println("Enter last name of insured: ");
                    String alast = input.nextLine();

                    System.out.println("Enter make of vehicle: ");
                    String make = input.nextLine();

                    System.out.println("Enter model of vehicle: ");
                    String model = input.nextLine();

                    System.out.println("Enter amount of liability: ");
                    double aliab = Double.parseDouble(input.nextLine());
                    //input.nextLine();

                    System.out.println("Enter amount of collision: ");
                    double acoll = Double.parseDouble(input.nextLine());
                    //input.nextLine();

                    autoPolicy = new Auto(afirst, alast, make, model, aliab, acoll);
                    break;


                case 2:
                    System.out.print("Enter first name of insured: ");
                    String hfirst = input.nextLine();

                    System.out.print("Enter last name of insured: ");
                    String hlast = input.nextLine();

                    System.out.print("Enter house square footage: ");
                    int footage = input.nextInt();

                    System.out.print("Enter amount of dwelling: ");
                    int dwelling = input.nextInt();

                    System.out.print("Enter amount of contents: ");
                    int contents = input.nextInt();

                    System.out.print("Enter amount of liability: ");
                    int hliab = input.nextInt();

                    input.nextLine();
                    homePolicy.setFirstName(hfirst);
                    homePolicy.setLastName(hlast);
                    homePolicy.setFootage(footage);
                    homePolicy.setDwelling(dwelling);
                    homePolicy.setContents(contents);
                    homePolicy.setLiability(hliab);
                    break;


                case 3:
                    System.out.print("Enter first name of insured: ");
                    String lfirst = input.nextLine();

                    System.out.print("Enter last name of insured: ");
                    String llast = input.nextLine();

                    System.out.print("Enter age of insured: ");
                    int age = input.nextInt();

                    System.out.print("Enter amount of term: ");
                    int term = input.nextInt();

                    input.nextLine();
                    lifePolicy = new Life(lfirst, llast, age, term);
                    break;


                case 4:
                    autoPolicy.computeCommission();
                    System.out.println(autoPolicy.toString());
                    break;


                case 5:
                    homePolicy.computeCommission();
                    System.out.println(homePolicy.toString());
                    break;


                case 6:
                    lifePolicy.computeCommission();
                    System.out.println(lifePolicy.toString());
                    break;


                case 7:
                    System.out.println("Exiting program.");
                    break;


                default:
                    System.out.println("Invalid choice. Try again.");
            }







        }



    }





}
