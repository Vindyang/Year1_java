
public class CheckMembershipCtrl {
    private TeamDAO teamDAO;

    public CheckMembershipCtrl() {
        teamDAO = new TeamDAO();
    }

    // complete the checkMembershipDuration method here
    public int checkMembershipDuration(String name, String teamName) {
        Team team = teamDAO.retrieve(teamName);

        if (team == null) {
            return -1;
        }

        TMSDate dateFormed = team.getDateFormed();

        Student Student = team.retrieve(name);

        TMSDate dateJoined = Student.getDateJoined();

        return dateJoined.calculateDifference(dateFormed);
    }
}
