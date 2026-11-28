
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class QuizPlatform {

    static Scanner sc = new Scanner(System.in);

    // Question Class
    static class Question {
        String question;
        String[] options;
        int answer;

        Question(String question, String[] options, int answer) {
            this.question = question;
            this.options = options;
            this.answer = answer;
        }
    }

    // Main Method
    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("   QUIZ AND EXAMINATION SYSTEM");
        System.out.println("================================");

        while (true) {

            System.out.println("\n1. Start Quiz");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            int choice = readNumber(1, 2);

            if (choice == 2) {
                System.out.println("Thank you for using Quiz Platform!");
                break;
            }

            // Student Details
            System.out.print("\nEnter Student Name: ");
            String name = sc.nextLine().trim();

            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter again: ");
                name = sc.nextLine().trim();
            }

            System.out.println("\nWelcome, " + name + "!");

            // Subject Selection
            System.out.println("\nSelect Subject:");
            System.out.println("1. Java");
            System.out.println("2. C++");
            System.out.println("3. Python");

            System.out.print("Enter subject choice: ");
            int subjectChoice = readNumber(1, 3);

            String subject;
            Question[] questions;

            switch (subjectChoice) {

                case 1:
                    subject = "Java";
                    questions = getJavaQuestions();
                    break;

                case 2:
                    subject = "C++";
                    questions = getCppQuestions();
                    break;

                default:
                    subject = "Python";
                    questions = getPythonQuestions();
            }

            // Quiz Instructions
            System.out.println("\n========== QUIZ INSTRUCTIONS ==========");
            System.out.println("1. Total Questions: 5");
            System.out.println("2. Each question has 4 options.");
            System.out.println("3. Each correct answer carries 1 mark.");
            System.out.println("4. No negative marking.");
            System.out.println("5. Passing Percentage: 40%");
            System.out.println("6. Results will be displayed after the quiz.");
            System.out.println("7. Correct answers will be shown in review.");
            System.out.println("=======================================");
            System.out.println("\nBest of Luck, " + name + "!");

            // Quiz Starts
            int score = 0;
            int[] userAnswers = new int[questions.length];

            System.out.println("\n========== QUIZ STARTED ==========");

            for (int i = 0; i < questions.length; i++) {

                System.out.println("\nQ" + (i + 1) + ". "
                        + questions[i].question);

                for (int j = 0; j < 4; j++) {
                    System.out.println((j + 1) + ". "
                            + questions[i].options[j]);
                }

                System.out.print("Your Answer (1-4): ");

                userAnswers[i] = readNumber(1, 4);

                if (userAnswers[i] == questions[i].answer) {
                    score++;
                }
            }

            // Result Calculation
            double percentage = (score * 100.0) / questions.length;

            String result = percentage >= 40 ? "PASS" : "FAIL";

            // Display Result
            System.out.println("\n========== QUIZ RESULT ==========");
            System.out.println("Student Name: " + name);
            System.out.println("Subject: " + subject);
            System.out.println("Total Questions: " + questions.length);
            System.out.println("Correct Answers: " + score);
            System.out.println("Wrong Answers: "
                    + (questions.length - score));
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("Result: " + result);

            // Answer Review
            System.out.println("\n========== ANSWER REVIEW ==========");

            for (int i = 0; i < questions.length; i++) {

                System.out.println("\nQ" + (i + 1) + ". "
                        + questions[i].question);

                System.out.println("Your Answer: "
                        + questions[i].options[userAnswers[i] - 1]);

                System.out.println("Correct Answer: "
                        + questions[i].options[questions[i].answer - 1]);

                if (userAnswers[i] == questions[i].answer) {
                    System.out.println("Status: Correct");
                } else {
                    System.out.println("Status: Incorrect");
                }
            }

            // Save Result
            saveResult(name, subject, score, percentage, result);
        }

        sc.close();
    }

    // Input Validation Method
    static int readNumber(int min, int max) {

        while (true) {

            if (sc.hasNextInt()) {

                int num = sc.nextInt();
                sc.nextLine();

                if (num >= min && num <= max) {
                    return num;
                }
            } else {
                sc.nextLine();
            }

            System.out.print("Invalid input! Enter a number between "
                    + min + " and " + max + ": ");
        }
    }

    // Java Questions
    static Question[] getJavaQuestions() {

        return new Question[] {

            new Question("Java is a ______ language.",
                new String[]{"Programming", "Markup", "Query", "Design"},
                1),

            new Question("Which keyword is used to create a class?",
                new String[]{"define", "class", "create", "object"},
                2),

            new Question("Which method is the entry point of Java?",
                new String[]{"start()", "run()", "main()", "init()"},
                3),

            new Question("Which data type stores true or false?",
                new String[]{"int", "float", "char", "boolean"},
                4),

            new Question("Which keyword is used for inheritance?",
                new String[]{"extends", "implements", "this", "static"},
                1)
        };
    }

    // C++ Questions
    static Question[] getCppQuestions() {

        return new Question[] {

            new Question("Who developed C++?",
                new String[]{"Dennis Ritchie", "Bjarne Stroustrup",
                             "James Gosling", "Guido"},
                2),

            new Question("Which symbol ends a C++ statement?",
                new String[]{".", ":", ";", ","},
                3),

            new Question("Which header is used for input/output?",
                new String[]{"iostream", "stdio", "string", "math"},
                1),

            new Question("Which operator is used for scope resolution?",
                new String[]{".", "->", ":", "::"},
                4),

            new Question("Which concept supports multiple forms?",
                new String[]{"Inheritance", "Polymorphism",
                             "Encapsulation", "Abstraction"},
                2)
        };
    }

    // Python Questions
    static Question[] getPythonQuestions() {

        return new Question[] {

            new Question("Python was created by whom?",
                new String[]{"James Gosling", "Dennis Ritchie",
                             "Guido van Rossum", "Bjarne"},
                3),

            new Question("Which symbol is used for comments?",
                new String[]{"//", "#", "/*", "--"},
                2),

            new Question("Which function displays output?",
                new String[]{"show()", "display()", "print()", "write()"},
                3),

            new Question("Which data type stores multiple values?",
                new String[]{"int", "float", "list", "bool"},
                3),

            new Question("Which keyword defines a function?",
                new String[]{"function", "def", "fun", "define"},
                2)
        };
    }

    // File Handling Method
    static void saveResult(String name, String subject,
                           int score, double percentage,
                           String result) {

        try {

            FileWriter writer = new FileWriter("quiz_results.txt", true);

            writer.write("Student: " + name + "\n");
            writer.write("Subject: " + subject + "\n");
            writer.write("Score: " + score + "/5\n");
            writer.write("Percentage: "
                    + String.format("%.2f", percentage) + "%\n");
            writer.write("Result: " + result + "\n");
            writer.write("-----------------------------\n");

            writer.close();

            System.out.println("\nResult saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving result!");
        }
    }
}
