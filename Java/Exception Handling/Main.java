class ExceptionExampleForThrow{
    public static int age = 1;

    int getName() throws Exceptions{
        if(age>18){
            return age;
        }
        else{
            throw new Exceptions("The age is less than 18");
        }
    }
}

public class Main{
    public static void main(String args[]){
        int i = 1;
        ExceptionExampleForThrow eg = new ExceptionExampleForThrow();

        try{
            if(i<18) throw new Exceptions("The num is less than 18!!");
        }
        catch(Exceptions e){
            System.out.println(e.getMessage());
        }

        System.out.println("Done!!");

        try{
            eg.getName();
        }
        catch(Exceptions e){
            System.out.println(e.getMessage());
        }
        System.out.println("Done");
        
    }
}