//Method Overloading

class MathOperations{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    int add(int[] numbers){
        int sum=0;
        for(int i:numbers){             //numbers.length or numbers.size() uses but not in conditional loop
            sum+=i;
        }
        return sum;
    }
    double add(double a,double b){
        return a+b;
    }
    double add(double a, double b, double c){
        return a+b+c;
    }
}

public class CompileTimePolymorphism {
    public static void main(String[] args) {
        MathOperations math=new MathOperations();
        System.out.println(math.add(4,5,6));
        System.out.println(math.add(4,5));
        System.out.println(math.add(4.3,5.3,6.4));
        System.out.println(math.add(4.4,5.6));
        System.out.println(math.add(new int[]{1,2,3,4,5,6,7,8,9,10}));
    }
}
/*If code design in this way
int add(int[] numbers)
then it uses System.out.println(math.add(new int[]{1,2,3,4,5,6,7,8,9,10})); 
If code design in this way
int add(int... numbers)
then it uses System.out.println(math.add(1,2,3,4,5,6,7,8,9,10));*/