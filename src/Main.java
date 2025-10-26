
public class Main {
    public static void main(String[] args) {

        //case №1

        for (int i = 1; i <= 10; i++ ){
            System.out.println(i);
        }
        System.out.println();

        //case №2

        for (int i = 10; i >= 1; i--){
            System.out.println(i);
        }
        System.out.println();

        //case №3

        for (int i = 0; i < 17; i = i + 2){
            System.out.println(i);
        }
        System.out.println();

        //case №4

        for (int i = 10; i >= -10; i--){
            System.out.println(i);
        }
        System.out.println();

        //case №5

        for (int i = 1904; i <= 2096 ; i = i + 4){
            System.out.println(i + " год является високосным");
        }
        System.out.println();

        //case №6

        for (int i = 0; i <= 98 ; i = i + 7){
            System.out.print(i + " ");
        }
        System.out.println("\n");

        //case №7

        for (int i = 1; i <= 512 ; i = i * 2){
            System.out.print(i + " ");
        }
        System.out.println("\n");

        //case №8

        int salary = 29000;
        int total = 0;
        for (int month = 1; month <= 12 ; month++){
            total = total + salary;
            System.out.println("Месяц " + month + " , сумма накоплений равна " + total + " рублей");
        }
        System.out.println();

        //case №9

        int newSalary = 29000;
        float newTotal = 0;
        for (int month = 1; month <= 12 ; month++){
            newTotal = newTotal + newTotal/100;
            newTotal = newTotal + newSalary;
            System.out.println("Месяц " + month + " , сумма накоплений равна " + newTotal + " рублей");
        }
        System.out.println();

        //case №8

        for (int i = 1; i <= 10 ; i++){
            int result = i * 2;
            System.out.println("2*" + i + "=" + result);
        }
    }
}
