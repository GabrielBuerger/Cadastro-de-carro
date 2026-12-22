package introducaoPOO;
import introducaoPOO.entity.Car;
import java.util.Scanner;

public class cadCar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("-----------------------------------");
        System.out.print("Olá! Diga quantos carros cadastrar (Limite de 50): ");
        int n;
        while (true) {
            n = input.nextInt();
            if (n > 50){
                System.out.print("\nLimite de 50 ultrapassado! Por favor, insira um valor válido: ");
            } else {
                break;
            }
        }

        System.out.println("-----------------------------------");
        Car carros[] = new Car[n];
        for (int i = 0; i < n; i++) {
            input.nextLine();
            Car car = new Car();
            System.out.printf("Qual o nome do %dº modelo?: ", i+1);
            car.name = input.nextLine();
            System.out.print("Quanto custa (em reais)?: R$");
            car.price = input.nextFloat();
            carros[i] = car;
            System.out.println("-----------------------------------");
        }
        float allCarsPrices = 0;
        for (int i = 0; i < n; i++) {
            //System.out.println(carros[i].toString());
            Car.quantity++;
            allCarsPrices += carros[i].price;
        }
        System.out.println("Carros cadastrados: " + Car.quantity);
        System.out.printf("Valor total de todos os carros: R$%.2f", allCarsPrices);

        input.close();
    }
}
