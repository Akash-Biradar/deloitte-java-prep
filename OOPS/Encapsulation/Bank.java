package Encapsulation;
// encapsulation means Binding data and methods together in single class and restricting direct acess to data 

// encapsulation ex -- ATM machine 

public class Bank{

    private double Balance;

    public void deposit(double amount){
        Balance +=amount;
    }

    public double getBalance(){
        return Balance;
    }
    
    public static void main(String[] args) {
        Bank b1 = new Bank();
        b1.deposit(100);
        b1.getBalance();
        System.out.println(b1.getBalance());
    }
}   