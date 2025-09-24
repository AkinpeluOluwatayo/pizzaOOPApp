import java.util.Scanner;
public class PizzaMain {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    
    System.out.println("""
            Welcome to Tayo Pizza returant
            
            1. Small size       1 box(4 Slices)      2,500
            2. Medium size      1 box(6 Slices)      2,900
            3. Large size       1 box(8 Slices)      3,900
            4. Extra Large      1 box(12 Slices)     5,200
            """);
            int homePage = input.nextInt();
    
    switch (homePage) {
        case 1:
            System.out.println("How many guest do you have?");
            int guest = input.nextInt();

            Pizza.pizzaCalculationForCaseOne(guest);
            System.out.println(Pizza.pizzaCalculationForCaseOne(guest));
            break;
    
        case 2:
            System.out.println("How many guest do you have?");
            int guest2 = input.nextInt();

            Pizza.pizzaCalculationForCaseTwo(guest2);
            System.out.println(Pizza.pizzaCalculationForCaseOne(guest2));
            break;

        case 3:
            System.out.println("How many guest do you have?");
            int guest3 = input.nextInt();

            Pizza.pizzaCalculationForCaseThree(guest3);
            System.out.println(Pizza.pizzaCalculationForCaseThree(guest3));
            break;
        
        case 4: 
            System.out.println("How many guest do you have?");
            int guest4 = input.nextInt();

            Pizza.pizzaCalculationForCaseFour(guest4);
            System.out.println(Pizza.pizzaCalculationForCaseFour(guest4));
            break;

        default:
            System.out.println("Invalid Input!!!!");
            break;
    }

  }
    
}