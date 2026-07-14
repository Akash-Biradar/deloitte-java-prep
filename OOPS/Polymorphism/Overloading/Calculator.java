
public class Calculator {
    int add(int a , int b){
        return a+b;
    }

    double add(double a , double b){
        return a+b;
    }

    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        int x = c1.add(5 , 8);
        double y = c1.add(2.3 ,5.8);
        System.out.println(x);
        System.out.println(y);

    }
}
