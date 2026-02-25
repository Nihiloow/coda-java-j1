package ex2;

public class Main {
    static void main(String[] args) {
        Car voiture = new Car("Porsche", 350000, "GT3 RS", 0);
        voiture.ToString();
        voiture.drive(100);
        voiture.ToString();
    }
}