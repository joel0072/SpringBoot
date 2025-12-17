interface I{
    public void print();
}

interface I2{
    public void print(int x);
}

interface I3{
    public int print(int x);
}

class A implements I{
    public void print(){

    }
    
}

class B implements I2{ 
    public void print(int x){

    }
}

public class Main{
    public static void main(String args[]){
        //Below is the classis method on how to call a obj and its methods
        I obj = new A();
        obj.print();

        //Let's try the same with Anonymous class and Lambda Expression
        I obj2 = () -> {
            System.out.println("I'm in Anonymous Class");
        };
        obj2.print();
        I2 obj3 = x -> System.out.println("I'm in Anonymous Class " + x);
        obj3.print(5);

        I3 obj4 = x -> x;
    }
}
