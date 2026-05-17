import java.util.Scanner;

class InvalidInputException extends Exception{
    public String getMessage(){
        return "Enter a Valid Input";
    }
}

class MaxInputException extends Exception{
    public String getMessage(){
        return "You Entered Maximum Input";
    }
}

class MaxMultiplier extends Exception{
    public String getMessage() {
        return "You Entered Maximum Multiplier";
    }
}

class DivededByZero extends Exception{
    public String getMessage(){
        return "Can Not Divided By Zero";
    }
}

class Calculator
{

    double addition(int num1, int num2) throws MaxInputException{
        if(num1 > 100000 && num2 > 10000) {
            throw new MaxInputException();
        }
        return num1 + num2;
    }
    double subtraction(int num1, int num2) throws MaxInputException{
        if(num1 > 100000 && num2 > 10000) {
            throw new MaxInputException();
        }
        return num1 - num2;
    }
    double multi(int num1, int num2) throws MaxInputException, MaxMultiplier{
        if(num1 > 100000 && num2 > 10000) throw new MaxInputException();
        if(num1 > 7000 && num2 > 7000) throw new MaxMultiplier();
        return num1 * num2;
    }
    double divided(int num1, int num2) throws MaxInputException, DivededByZero{
        if(num1 > 100000 && num2 > 10000) throw new MaxInputException();
        if(num1 <= 0 || num2 <= 0) throw new DivededByZero();
        return num1 / num2;
    }
}

public class Main{
    public static void main(String[] args){
        Calculator c = new Calculator();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a First Number:- ");
        int num1 = sc.nextInt();
        System.out.print("Enter a Operator (+, -, *, /):- ");
        char ope = sc.next().charAt(0);
        System.out.print("Enter a Second Number:- ");
        int num2 = sc.nextInt();
        double result = 0;

        try {
            switch (ope){
                case '+' : result = c.addition(num1,num2);
                    break;
                case '-' : result = c.subtraction(num1,num2);
                    break;
                case '*' : result = c.multi(num1,num2);
                    break;
                case '/' : result = c.divided(num1,num2);
                    break;
                default:
                    throw new InvalidInputException();
            }
            System.out.println("Result is:- " + result);
        }
        catch(InvalidInputException | MaxMultiplier | MaxInputException | DivededByZero e){
            System.out.println("Error:- " + e);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
