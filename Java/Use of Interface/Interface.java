public interface Interface {
    public void print();
}

class A implements Interface{
    public void print(){
        System.out.println("I'm in A");
    }
}

class B implements Interface{
    public void print(){
        System.out.println("I'm in B");
    }
}