import java.util.List;

public final class Question {
    private String text;
    private List<String> options;
    private int correctOption;

    public Question(String text, List<String> options, int correctOption) {
        setText(text);
        setOptions(options);
        setCorrectOption(correctOption);
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Question text is required.");
        }
        this.text = text;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        List<String> copy = List.copyOf(options);
        if (copy.size() < 2 || copy.stream().anyMatch(String::isBlank)) {
            throw new IllegalArgumentException("Provide at least two non-blank options.");
        }
        if (correctOption > copy.size()) {
            throw new IllegalArgumentException("The current correct option must still exist.");
        }
        this.options = copy;
    }

    public int getCorrectOption() {
        return correctOption;
    }

    public void setCorrectOption(int correctOption) {
        if (correctOption < 1 || correctOption > options.size()) {
            throw new IllegalArgumentException("The correct option is out of range.");
        }
        this.correctOption = correctOption;
    }

    public boolean isCorrect(int selectedOption) {
        if (selectedOption < 1 || selectedOption > options.size()) {
            throw new IllegalArgumentException("The selected option is out of range.");
        }
        return selectedOption == correctOption;
    }

    @Override
    public String toString() {
        StringBuilder description = new StringBuilder(text);
        for (int index = 0; index < options.size(); index++) {
            description.append(System.lineSeparator())
                    .append("   ").append(index + 1).append(". ").append(options.get(index));
        }
        return description.toString();
    }
}
