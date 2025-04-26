
public class CheckScoreCtrl {
    private QuizDAO quizDAO;

    public CheckScoreCtrl() {
        quizDAO = new QuizDAO();
    }

    public double calculateDifferenceFromAverage(String studentName, String quizName) {
        Quiz quiz = quizDAO.retrieve(quizName);

        double averageScore = quiz.getAverageScore();

        Student student = quiz.getStudent(studentName);

        int score = student.getScore();

        if (student == null) {
           throw new IllegalArgumentException("no such student");
        }
        
        return score - averageScore;
    }
}
