import java.util.HashMap;

public class Grades{
    public static void main(String[] args){
        // HashMap and Students - a, b
        HashMap<String, Double> grade = new HashMap<String, Double>();

        grade.put("Uzeyir", 3.2);
        grade.put("Ulvi", 2.5);
        grade.put("Kamal", 3.3);
        grade.put("Elvin", 3.0);
        grade.put("Oner", 3.7);

        //Highest grade - c
        double max = 0.0;
        for (Double i : grade.values()){
            if (i>max) max = i;
        }
        System.out.println(max);


        //Average GPA - d
        double sum = 0;
        for (Double j : grade.values()){
            sum += j;
        }
        double average = sum / grade.size();
        System.out.println(average);

        //Less than average GPA - e
        int cnt = 0;
        for (Double k : grade.values()){
            if (k<average) cnt++;
        }
        System.out.println(cnt);
    }
}