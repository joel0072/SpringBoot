public class Main{
    
    public static void tellMeWhereAreYou(Interface zz){
        zz.print();
    }

    public static void main(String args[]){
        A a = new A();
        B b = new B();

        //Since A and B implements the same interface, Therefore they can sent into type Interface
        tellMeWhereAreYou(a);
        tellMeWhereAreYou(b);
    }
}