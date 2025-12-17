import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

class StreamApii{
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(1, 2, 3, 4); 

         //its like a clone, whatever done to nums will not effect ls
        Stream<Integer> nums = ls.stream();
        Stream<Integer> numx = ls.stream();
        Stream<Integer> nums1 = nums.filter(n -> n%2 ==  0 );
        //nums can only be used once
        nums1.forEach(n -> System.out.println(n));
        //used to change the values
        numx.map(n -> n*2);
        //gives a single value
        nums1.reduce(0, (c, e) -> c+e);

        //The above lines can also be written as this
        List<Integer> ls1 = Arrays.asList(1, 2, 3, 4);
        Stream<Integer> str = ls1.stream();
        int res = str.filter(n -> n%2 == 0)
                    .map(n -> n*2)
                    .reduce(0, (c, e) -> c+e);
        
    }

}

public class StreamApi{
    public static void main(String[] args) {
        List<Integer> ls = Arrays.asList(1, 2, 3, 4);

        ls.forEach(n -> System.out.println(n));

        Consumer<Integer> cs = new Consumer<>() {
            
            public void accept(Integer n){
                System.out.println(n);
            }
        };

        //Both the above code are the same

        //Can also be written as this
        Consumer<Integer> cs1 = (Integer n) -> {
                System.out.println(n);
        };

        //Can also be written as this
        Consumer<Integer> cs2 = (Integer n) -> System.out.println(n);

        //Can also be written as this
        Consumer<Integer> cs3 = n -> System.out.println(n);
        System.out.println(cs3);
    }
}