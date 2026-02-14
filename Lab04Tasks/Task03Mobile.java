package Lab04Tasks;

public class Task03Mobile {
    String brand;
    int price;

    Task03Mobile(){
        this("Unknown",0);
    }
    Task03Mobile(String brand){
        this(brand,0);
    }
    Task03Mobile(int price){
        this("Unknown",price);
    }
    Task03Mobile(String brand,int price){
        this.brand = brand;
        this.price = price;
    }
}
