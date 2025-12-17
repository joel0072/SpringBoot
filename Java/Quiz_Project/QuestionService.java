import java.util.Scanner;

public class QuestionService {

    private Questions[] init(){

        String[] options1 = {"1", "2", "3", "4"};
        Questions q1 = new Questions("The Size of byte", options1, "4");
        
        String[] options2 = {"1", "2", "3", "16"};
        Questions q2 = new Questions("The Size of int", options2, "16");

        String[] options3 = {"1", "2", "3", "16"};
        Questions q3 = new Questions("The Size of char", options3, "16");

        String[] options4 = {"1", "2", "3", "64"};
        Questions q4 = new Questions("The Size of double", options4, "64");

        String[] options5 = {"1", "2", "3", "64"};
        Questions q5 = new Questions("The Size of long", options5, "64");

        Questions[] qq = {q1, q2, q3, q4, q5};

        return qq;
    }

    public void startQuizGame(){
        int score = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("The Quiz has Begun");

        for(Questions q : init()){
            int i = 1;
            System.out.println(i + ". " + q.question + "?");
            int j = 1;
            for(String opt : q.options){
                System.out.println(j + ". " + opt);
                j++;
            }
            System.out.println("->");
            String ans = sc.nextLine();
            if(ans.equals(q.answer)) score++;
            System.out.println();
            i++;
        }
        System.out.println("Your Score is: " + score);
    
    }

}
