import java.util.List;

public final class Exam {
    private String title;
    private List<Question> questions;

    public Exam(String title, List<Question> questions) {
        setTitle(title);
        setQuestions(questions);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Exam title is required.");
        }
        this.title = title;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        List<Question> copy = List.copyOf(questions);
        if (copy.isEmpty()) {
            throw new IllegalArgumentException("An exam must contain at least one question.");
        }
        this.questions = copy;
    }

    public int grade(List<Integer> answers) {
        if (answers.size() != questions.size()) {
            throw new IllegalArgumentException("Provide one answer for each question.");
        }

        int score = 0;
        for (int index = 0; index < questions.size(); index++) {
            if (questions.get(index).isCorrect(answers.get(index))) {
                score++;
            }
        }
        return score;
    }

    @Override
    public String toString() {
        return title + " (" + questions.size() + " questions)";
    }
}
