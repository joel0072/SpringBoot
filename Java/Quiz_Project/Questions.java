public class Questions {
    String question;
    String[] options = new String[4];
    String answer;

    public Questions(String question, String[] options, String answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }
}
