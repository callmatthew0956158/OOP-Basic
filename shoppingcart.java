public class shoppingcart {
    int items;
    double price;
    String item;
    //private String studFname;
    //private int studAge;

   public void setStudNum(int n){
        items = n;
    }
    public String getitem(){
      return item;
    }
    public double getPrice(){
      return price; 
    }

    public void items(){
        System.out.print("1, kopiko");
        System.out.print("2. Bread");
        System.out.print("3. egg");
        System.out.print("4 exit");
    while(true){
        if(items == 1){
        System.out.print("kopiko");
        if(items ==2){
        System.out.print("Bread");
        if(items == 3){
        System.out.print("egg");
        if(items == 4){
            System.out.print("bye");
            break;
        }
        }

        }
     
    }
}
    }
}


