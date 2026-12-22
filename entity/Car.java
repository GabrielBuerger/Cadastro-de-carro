package introducaoPOO.entity;

public class Car {
    
    public String name;
    public float price;
    public static int quantity = 0;

    public String toString(){
        return "Nome: " + name +
           "\nPreço: " + price;
    }
}
