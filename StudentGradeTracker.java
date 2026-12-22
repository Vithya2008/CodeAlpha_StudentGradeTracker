import java.util.Scanner;
public class StudentGradeTracker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("STUDENT GRADE TRACKER");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] names = new String[n];
        double[] averages = new double[n];
        for(int i=0;i<n;i++){
        System.out.print("Enter Student name: ");
        names[i] = sc.nextLine();
        System.out.print("Enter Tamil mark: ");
        int tamil = sc.nextInt();
        System.out.print("Enter English mark: ");
        int english = sc.nextInt();
        System.out.print("Enter Maths mark: ");
        int maths = sc.nextInt();
        int total = tamil+english+maths;
        averages[i] = total/3.0;
        sc.nextLine();
        }
        System.out.println("\n--- STUDENT SUMMARY ---");
        int highest = 0;
        int lowest = 0;
        for(int i=0;i<n;i++){
            String grade;
            if(averages[i] >= 90){
                grade = "A";
            } else if(averages[i] >= 80){
                grade = "B";
            } else if(averages[i] >= 70){
                grade = "C";
            } else if(averages[i] >= 60){
                grade = "D";
            } else{
                grade = "F";
            }
            System.out.println(names[i]+" - "+averages[i]+" - Grade: "+ grade);
            if(averages[i]>averages[highest]) {
                highest = i;
            }
            if(averages[i] < averages[lowest]){
                lowest = i;
            }
        }
        System.out.println("Highest Averages: "+names[highest]+" - "+averages[highest]);
        System.out.println("Lowest Averages: "+names[lowest]+" - "+averages[lowest]);
        sc.close();
    }
}