public class store {
    private String name;
    private double price;
 
   public store(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public double getPrice(){
      return price;
    }
    public String getName(){
        return name;
    }

}

