/*
 * Name    :
 * Email ID:
 */

import java.util.*;


class Stu {

   private String name;
   private Set<String> teams;
   private Map<String, Set<String>> mateTeamsMap;

   public Stu(String name) {
      this.name = name;
      teams = new HashSet<>();
      mateTeamsMap = new HashMap<>();
   }

   public String getName() {
      return name;
   }

   public void addTeam(Team team) {
      String tName = team.getName();
      teams.add(tName);

      for (Student mate : team.getMembers()) {
         String mName = mate.getName();

         Set<String> mateTeams = mateTeamsMap.get(mName);
         if (mateTeams == null) {
            mateTeams = new HashSet<>();
            mateTeamsMap.put(mName, mateTeams);
         }
         mateTeams.add(tName);
      }
   }

   public Set<String> getMateNames() {
      return mateTeamsMap.keySet();
   }

   public double percentCommon(String mate) {
      Set<String> mateTeams = mateTeamsMap.get(mate);
      double count = mateTeams == null ? 0.0 : mateTeams.size();
      return count / teams.size();
   }

   @Override
   public String toString() {
      return "Stu [name=" + name + ", teams=" + teams.size() + ", mateTeamsMap=" + mateTeamsMap + "]";
   }

}

public class Q3d {

    public static Map<String, Set<String>> getFriends(Set<Team> teams, double percent) {
      if (teams == null) {
         throw new IllegalArgumentException("No team");
      }
      if (percent < 0.5) {
         throw new IllegalArgumentException("At least 50%");
      }

      Map<String, Stu> nameStuMap = new HashMap<>();

      for (var team : teams) {
         for (var member : team.getMembers()) {
            String mName = member.getName();
            Stu stu = nameStuMap.get(mName);
            if (stu == null) {
               stu = new Stu(mName);
               nameStuMap.put(mName, stu);
            }

            stu.addTeam(team);
         }
      }

      Map<String, Set<String>> result = new TreeMap<>();

      for (Stu stu : nameStuMap.values()) {
         String sName = stu.getName();

         Set<String> frens = new TreeSet<>();
         for (var mName : stu.getMateNames()) {
            if (sName.equals(mName))
               continue;

            double stuPct = stu.percentCommon(mName);
            if (stuPct >= percent) {
               Stu mate = nameStuMap.get(mName);
               double matePct = mate.percentCommon(sName);

               if (matePct >= percent) {
                  frens.add(mName);
               }
            }
         }

         if (frens.size() > 0)
            result.put(sName, frens);
      }
      return result;
    }

}
