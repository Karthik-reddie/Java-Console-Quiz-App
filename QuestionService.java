import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];

    public QuestionService() {

        questions[0] = new Question(
                1,
                "Which language is strictly object oriented?",
                "C++",
                "Python",
                "Java",
                "C#",
                "Java"
        );

        questions[1] = new Question(
                2,
                "In which year was Java released?",
                "1990",
                "1995",
                "1920",
                "1885",
                "1995"
        );

        questions[2] = new Question(
                3,
                "What is the current version of Java?",
                "22",
                "21",
                "19",
                "25",
                "25"
        );

        questions[3] = new Question(
                4,
                "Who is the founder of Java?",
                "James Gosling",
                "John McCarthy",
                "Allen",
                "None of the above",
                "James Gosling"
        );

        questions[4] = new Question(
                5,
                "Why doesn't Java support multiple inheritance?",
                "Square Problem",
                "Rectangle Problem",
                "Circle Problem",
                "Diamond Problem",
                "Diamond Problem"
        );
    }

    public void playQuiz() {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        for (Question q : questions) {

            System.out.println("\nQuestion No " + q.getId());
            System.out.println(q.getQuestion());

            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());

            System.out.print("Your Answer: ");

            String user_select = sc.nextLine().trim();

            if (user_select.equalsIgnoreCase(q.getAnswer())) {
                score++;
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong!");
                System.out.println("Correct Answer: " + q.getAnswer());
            }

            System.out.println("Score: " + score);
        }

        sc.close();
    }
}