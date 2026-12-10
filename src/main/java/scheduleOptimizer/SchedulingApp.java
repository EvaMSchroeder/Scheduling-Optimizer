package scheduleOptimizer;
import java.util.ArrayList;
import java.util.Scanner;

public class SchedulingApp {
    public static void main(String[]args){
        /*get input from user*/
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter weekly hour limit: ");
        int weeklyHourLimit= scanner.nextInt();
        System.out.println("Enter daily energy limit: ");
        int dailyEnergyLimit= scanner.nextInt();
        System.out.println("Enter number of activities: ");
        int activitiesNum= scanner.nextInt();

        ArrayList<Activity> inputActivities= new ArrayList<>();
        /*create activities*/
        for(int i=0;i<activitiesNum;i++){
            scanner.nextLine();
            System.out.println("Enter activity " + (i+1) +" name: ");
            String activityName= scanner.nextLine();
            System.out.println("Enter activity value: ");
            int activityValue= scanner.nextInt();
            System.out.println("Enter energy requirement: ");
            int energyRequired= scanner.nextInt();
            System.out.println("Enter minium number of hours: ");
            int minimumHours= scanner.nextInt();
            Activity activity = new Activity(activityName,activityValue,energyRequired,minimumHours);
            inputActivities.add(activity);
        }

        /*create schedule optimizer*/
        SchedulingProblem inputProblem= new SchedulingProblem(inputActivities, weeklyHourLimit, dailyEnergyLimit);
        ScheduleOptimizer inputOptimizer= new ScheduleOptimizer();
        inputOptimizer.setProblem(inputProblem);

        /*run optimization*/
        ScheduleResult inputResult= inputOptimizer.solve();

        /*print optimal value and selected activities*/
        System.out.println(inputResult);

        scanner.close();
    }
}
