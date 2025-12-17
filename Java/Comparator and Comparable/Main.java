import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{
    String name;
    int marks;

    public Student(String name, int marks){
        this.name = name;
        this.marks = marks;
    }

    // public int compareTo(Student that){
    //     if(this.marks > that.marks) return 1;    //one means Swapping Happens
    //     else return -1;      //Zero means no swapping happens
    // }

    @Override
    public int compareTo(Student that){
        return this.marks - that.marks;   //If Pos then make the change 0 then no
    }

}

public class Main{
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>();

        l.add(04);
        l.add(13);
        l.add(22);
        l.add(31);
        l.add(40);
        
        List<String> ls = new ArrayList<>();

        ls.add("joel");
        ls.add("Shah Rukh");
        ls.add("Salman");
        ls.add("Amitabh");
        ls.add("Hritik");

        Comparator com1 = new Comparator<Integer>() {
            public int compare(Integer i, Integer j){
                if(i%10 > j%10) return 1;
                else return -1;
            }
        };

        Comparator com2 = new Comparator<String>() {
            public int compare(String a, String b){
                if(a.length()>b.length()) return 1;
                else return -1;
            }
        };

        Collections.sort(l, com1);
        System.out.println(l);

        Collections.sort(ls, com2);
        System.out.println(ls);

        List<Student> ls2 = new ArrayList<>();
        ls2.add(new Student("Joel", 5));
        ls2.add(new Student("JK", 4));
        ls2.add(new Student("JL", 10));
        ls2.add(new Student("JC", 2));
        ls2.add(new Student("JQ", 1));

        Collections.sort(ls2);

        for(Student st : ls2)
            System.out.println(st.name + ": " + st.marks);
    }
}