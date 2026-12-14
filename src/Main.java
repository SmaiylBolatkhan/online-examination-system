import java.util.List;

public class Main {
    public static void main(String[] args) {
        Question firstQuestion = new Question(
                "Which keyword creates an object in Java?",
                List.of("class", "new", "return"), 2);
        Question secondQuestion = new Question(
                "Which access modifier restricts a field to its class?",
                List.of("private", "public", "protected"), 1);
        Question thirdQuestion = new Question(
                "Which type stores true or false?",
                List.of("int", "String", "boolean"), 3);

        Exam exam = new Exam("Java Basics", List.of(firstQuestion, secondQuestion, thirdQuestion));
        Candidate firstCandidate = new Candidate(101, "Amina");
        Candidate secondCandidate = new Candidate(102, "Daniyar");

        System.out.println(exam);
        System.out.println();
        for (int index = 0; index < exam.getQuestions().size(); index++) {
            System.out.println((index + 1) + ") " + exam.getQuestions().get(index));
        }

        List<Integer> firstAnswers = List.of(2, 1, 3);
        List<Integer> secondAnswers = List.of(2, 3, 3);
        int firstScore = exam.grade(firstAnswers);
        int secondScore = exam.grade(secondAnswers);

        int questionCount = exam.getQuestions().size();
        System.out.println();
        System.out.printf("%s scored %d/%d%n", firstCandidate, firstScore, questionCount);
        System.out.printf("%s scored %d/%d%n", secondCandidate, secondScore, questionCount);
        System.out.println("Same candidate ID: " + firstCandidate.hasSameId(secondCandidate));

        if (firstScore == secondScore) {
            System.out.println("Both candidates earned the same score.");
        } else {
            Candidate winner = firstScore > secondScore ? firstCandidate : secondCandidate;
            System.out.println("Higher score: " + winner.getName());
        }
    }
}
