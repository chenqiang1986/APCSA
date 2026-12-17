public class QuizScores {

    private int[] scores;

    public QuizScores(int[] scores) {
        this.scores = scores;
    }

    public int getScore(int index) {
        return scores[index];
    }

    public int getHighest() {
        int highest = scores[0];
        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
        }
        return highest;
    }

    public double getAverage() {
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        return (double) sum / scores.length;
    }

    public int countAtLeast(int cutoff) {
        int count = 0;
        for (int score : scores) {
            if (score >= cutoff) {
                count++;
            }
        }
        return count;
    }

    public void addBonus(int points) {
        // An index loop is needed here: a for-each loop can't change the array.
        for (int i = 0; i < scores.length; i++) {
            scores[i] = Math.min(100, scores[i] + points);
        }
    }

    public static void main(String[] args) {
        int[] data = {70, 95, 82, 90};
        QuizScores quiz = new QuizScores(data);
        System.out.println("Highest: " + quiz.getHighest());
        System.out.println("Average: " + quiz.getAverage());
        quiz.addBonus(8);
        System.out.println("Average after bonus: " + quiz.getAverage());
    }
}
