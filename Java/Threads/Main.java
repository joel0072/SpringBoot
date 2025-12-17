class A extends Thread {
    public void run(){
        for(int i=0;i<1;i++){
            System.out.println("I'm A");
            try{
                Thread.sleep(10);
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}

class B extends Thread{
    public void run(){
        for(int i=0;i<1;i++){
            System.out.println("I'm B");
            try{
                Thread.sleep(10);
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}

class Counter extends Thread{
    int count = 0;
    
    public synchronized void incCounter(){
        count++;
    }

}

public class Main{
    public static void main(String[] args) throws InterruptedException {
        A a = new A();
        B b = new B();

        a.start();
        b.start();

        Counter c = new Counter();

        Runnable rn1 = () ->{
            for(int i=0;i<1000;i++) c.incCounter();
        };

        Runnable rn2 = () ->{
            for(int i=0;i<1000;i++) c.incCounter();
        };

        Thread t1 = new Thread(rn1);
        Thread t2 = new Thread(rn2);

        t1.start();   //start method makes a new thread and calls the run method asynchronously
        t2.start();

        Thread.sleep(10);

        System.out.println("This is the Count ->" + c.count);

    }
}