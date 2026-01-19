import java.util.Scanner;
public class storetest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        store kopiko = new store("kopiko", 8);
        store bread = new store("bread", 15);
        store egg = new store("egg", 11);
        double sum = 0;

    while(true){
        System.out.println("1. kopiko - 8");
        System.out.println("2. bread - 15");
        System.out.println("3. egg - 11");
        System.out.println("4. exit");
        System.out.print("Enter the number of the item you want to purchase: ");
        int choice = input.nextInt();

        if(choice == 1){
            System.out.println("You selected: " + kopiko.getName() + " - " + kopiko.getPrice());
        } else if(choice == 2){
            System.out.println("You selected: " + bread.getName() + " - " + bread.getPrice());
        } else if(choice == 3){
            System.out.println("You selected: " + egg.getName() + " - " + egg.getPrice());
        } else if(choice == 4){
            System.out.println("Exit the store. Thank you!");
            break;
        } else {
            System.out.println("Invalid choice. Please try again.");
        }
        System.out.print("How many do you want to buy? ");
        int qty = input.nextInt();
        for(int i = 1; i <= qty; i++){
            if(choice == 1){
                sum += kopiko.getPrice();
            } else if(choice == 2){
                sum += bread.getPrice();
            } else if(choice == 3){
                sum += egg.getPrice();
        }

        
    }
    System.out.println("");
    System.out.println("Total amount to pay: " + sum);
}
 input.close();
}
}

