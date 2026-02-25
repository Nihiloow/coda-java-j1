package ex2;

public class Car {

    public String brand;
    public int price;
    public String model;
    public float distance;

    public Car(String brand, int price, String model, float distance) {
        this.brand = brand;
        this.price = price;
        this.model = model;
        this.distance = distance;
    }

    public void drive(float kilometers) {
         this.distance += kilometers;
    }

    public void ToString() {
        String property = this.brand + " - " + this.model + " - " + this.price + "€ - " + this.distance + "km";
        System.out.println(property);
    }
}
